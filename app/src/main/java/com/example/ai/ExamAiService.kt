package com.example.ai

import android.util.Log
import com.example.model.ExamQuestion
import com.example.model.ExamTrack
import com.example.model.Subject
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withTimeout
import org.json.JSONObject
import java.util.UUID

private const val TAG = "ExamAiService"
private const val PRIMARY_MODEL = "gemini-4-hydrogen"
private const val FALLBACK_MODEL = "gemini-3.5-flash-lite"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded",
)

sealed interface VoiceActionIntent {
    data class SwitchTrackAndStartTest(
        val track: ExamTrack?,
        val subject: Subject?,
        val topicHint: String?
    ) : VoiceActionIntent

    data class StartWeeklyExam(val track: ExamTrack?) : VoiceActionIntent
    data class SwitchTrackOnly(val track: ExamTrack) : VoiceActionIntent
    data class AskRobot(val query: String) : VoiceActionIntent
}

class ExamAiService {

    private val examPaperSchema = Schema.obj(
        properties = mapOf(
            "questions" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "questionText" to Schema.string("Clear, exam-grade multiple-choice question from previous exam syllabus."),
                        "options" to Schema.array(
                            items = Schema.string("Distinct answer option"),
                            description = "Exactly 4 answer choices"
                        ),
                        "correctIndex" to Schema.integer("Zero-based index (0 to 3) of the single verified correct option"),
                        "explanation" to Schema.string("Complete step-by-step solution: state the exact NCERT concept or formula, show every calculation step with units, and clearly conclude why the correct option is right."),
                        "pyqTag" to Schema.string("Previous exam syllabus reference e.g. 'NEET PYQ Pattern' or 'JEE Main Syllabus'"),
                        "conceptHint" to Schema.string("Short 2-5 word topic label")
                    )
                ),
                description = "List of generated exam questions"
            )
        )
    )

    private fun examGenerationConfig(level: ThinkingLevel) = generationConfig {
        responseMimeType = "application/json"
        responseSchema = examPaperSchema
        maxOutputTokens = 8192
        thinkingConfig = thinkingConfig {
            thinkingLevel = level
        }
    }

    private val examSystemInstruction = content {
        text(
            "You are an expert Indian Class 11, Class 12, 12th Board, NEET, JEE Main, and CET exam question setter. " +
                "Generate 100% mathematically and scientifically verified MCQs strictly aligned with official NCERT " +
                "and previous-year exam syllabi. Provide all required physical constants and units in every question. " +
                "Double-check all calculations before setting correctIndex (0..3) so there is zero ambiguity. " +
                "In explanation, always give: (1) Concept/Formula, (2) Step-by-step working, and (3) Final verified answer."
        )
    }

    private val primaryExamModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = PRIMARY_MODEL,
            generationConfig = examGenerationConfig(ThinkingLevel.LOW),
            systemInstruction = examSystemInstruction
        )
    }

    private val fallbackExamModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = FALLBACK_MODEL,
            generationConfig = examGenerationConfig(ThinkingLevel.MINIMAL),
            systemInstruction = examSystemInstruction
        )
    }

    private val tutorSystemInstruction = content {
        text(
            "You are RoboPulse, an accurate, encouraging AI Robot Tutor inside RankSpark for students preparing for " +
                "Class 11, Class 12, 12th Board Exams, NEET, JEE, and State CET. " +
                "Always give complete, well-structured, properly verified information in this clear order: " +
                "(1) Direct Answer, (2) Core Formula or NCERT Rule, (3) Step-by-Step Explanation, and (4) Exam Tip or Memory Trick. " +
                "Verify every calculation before replying and keep formatting clean for mobile reading and voice read-aloud."
        )
    }

    private fun tutorConfig(level: ThinkingLevel) = generationConfig {
        maxOutputTokens = 2048
        thinkingConfig = thinkingConfig {
            thinkingLevel = level
        }
    }

    private val primaryTutorModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = PRIMARY_MODEL,
            generationConfig = tutorConfig(ThinkingLevel.LOW),
            systemInstruction = tutorSystemInstruction
        )
    }

    private val fallbackTutorModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = FALLBACK_MODEL,
            generationConfig = tutorConfig(ThinkingLevel.MINIMAL),
            systemInstruction = tutorSystemInstruction
        )
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) {
            return true
        }
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        primary: GenerativeModel,
        fallback: GenerativeModel,
        block: suspend (GenerativeModel) -> T
    ): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primary) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; falling back", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) {
                throw e
            }
            Log.w(TAG, "Primary model hit transient error; falling back", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallback) }
    }

    suspend fun generateExamPaper(
        track: ExamTrack,
        subject: Subject,
        chapterTitle: String,
        isFullSyllabus: Boolean,
        questionCount: Int = 6
    ): Result<List<ExamQuestion>> {
        return try {
            val scopeText = if (isFullSyllabus) {
                "Full Previous-Exam Syllabus Mixed Test covering the highest-weightage chapters of ${subject.label} for ${track.displayName}."
            } else {
                "Chapter-wise Test on '$chapterTitle' (${subject.label}) tailored specifically to ${track.displayName} (${track.syllabusScope})."
            }

            val prompt = """
                Generate $questionCount high-yield multiple-choice questions.
                Target Exam: ${track.displayName} (${track.tagline})
                Subject: ${subject.label}
                Scope: $scopeText
                Include realistic previous-exam pattern questions (conceptual, numerical, and assertion/application where suitable),
                exact formulas in explanations, and accurate pyqTag labels.
            """.trimIndent()

            val jsonString = runWithFallback(
                primary = primaryExamModel,
                fallback = fallbackExamModel
            ) { model ->
                val buffer = StringBuilder()
                model.generateContentStream(prompt).collect { chunk ->
                    buffer.append(chunk.text.orEmpty())
                }
                buffer.toString()
            }

            if (jsonString.isBlank()) {
                return Result.failure(IllegalStateException("AI returned an empty exam paper."))
            }

            val root = JSONObject(jsonString)
            val arr = root.getJSONArray("questions")
            val parsed = mutableListOf<ExamQuestion>()
            for (i in 0 until arr.length()) {
                val obj = arr.getJSONObject(i)
                val optionsArr = obj.getJSONArray("options")
                val options = (0 until optionsArr.length()).map { optionsArr.getString(it) }
                if (options.size < 2) continue
                val correctIdx = obj.optInt("correctIndex", 0).coerceIn(0, options.lastIndex)
                parsed.add(
                    ExamQuestion(
                        id = "ai_${UUID.randomUUID().toString().take(8)}_$i",
                        subject = subject,
                        chapterName = if (isFullSyllabus) "${track.shortLabel} ${subject.label} Full Syllabus" else chapterTitle,
                        questionText = obj.getString("questionText"),
                        options = options.take(4),
                        correctIndex = correctIdx,
                        explanation = obj.getString("explanation"),
                        pyqTag = obj.optString("pyqTag").takeIf { it.isNotBlank() } ?: "${track.shortLabel} AI PYQ",
                        conceptHint = obj.optString("conceptHint")
                    )
                )
            }

            if (parsed.isEmpty()) {
                Result.failure(IllegalStateException("Could not parse generated exam questions."))
            } else {
                Result.success(parsed)
            }
        } catch (e: TimeoutCancellationException) {
            Log.e(TAG, "Exam generation timed out after fallback", e)
            Result.failure(IllegalStateException("AI exam preparation timed out. Please try again."))
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Exam generation failed", e)
            Result.failure(e)
        }
    }

    fun streamRobotTutorReply(
        userMessage: String,
        track: ExamTrack,
        contextInfo: String?,
        history: List<Content>
    ): Flow<String> = flow {
        val enrichedPrompt = buildString {
            append("[Student Track: ${track.displayName}] ")
            if (!contextInfo.isNullOrBlank()) {
                append("[Context: $contextInfo] ")
            }
            append(userMessage)
        }

        val fullReply = runWithFallback(
            primary = primaryTutorModel,
            fallback = fallbackTutorModel
        ) { model ->
            val chat = model.startChat(history = history)
            val buffer = StringBuilder()
            chat.sendMessageStream(enrichedPrompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    buffer.append(delta)
                    emit(buffer.toString())
                }
            }
            buffer.toString()
        }

        if (fullReply.isBlank()) {
            throw IllegalStateException("RoboPulse returned an empty response.")
        }
    }

    fun parseVoiceCommand(transcript: String): VoiceActionIntent {
        val lower = transcript.trim().lowercase()

        val detectedTrack = when {
            "neet" in lower -> ExamTrack.NEET
            "jee" in lower -> ExamTrack.JEE
            "cet" in lower -> ExamTrack.CET
            "board" in lower -> ExamTrack.BOARD_12
            "11th" in lower || "eleventh" in lower || Regex("\\b11\\b").containsMatchIn(lower) -> ExamTrack.CLASS_11
            "12th" in lower || "twelfth" in lower || Regex("\\b12\\b").containsMatchIn(lower) -> ExamTrack.CLASS_12
            else -> null
        }

        val detectedSubject = when {
            "physics" in lower -> Subject.PHYSICS
            "chem" in lower -> Subject.CHEMISTRY
            "math" in lower || "calculus" in lower || "matrix" in lower || "vector" in lower -> Subject.MATHEMATICS
            "bio" in lower || "genetics" in lower || "cell" in lower || "reproduction" in lower -> Subject.BIOLOGY
            else -> null
        }

        if ("weekly" in lower) {
            return VoiceActionIntent.StartWeeklyExam(track = detectedTrack)
        }

        val isStartTest = listOf("start", "test", "quiz", "exam", "prepare", "generate", "mock")
            .any { it in lower }

        return when {
            isStartTest && (detectedTrack != null || detectedSubject != null) -> {
                VoiceActionIntent.SwitchTrackAndStartTest(
                    track = detectedTrack,
                    subject = detectedSubject,
                    topicHint = transcript
                )
            }
            detectedTrack != null && ("switch" in lower || "open" in lower || "mode" in lower || "select" in lower) -> {
                VoiceActionIntent.SwitchTrackOnly(detectedTrack)
            }
            else -> VoiceActionIntent.AskRobot(transcript)
        }
    }
}
