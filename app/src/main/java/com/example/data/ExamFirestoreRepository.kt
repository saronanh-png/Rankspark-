package com.example.data

import android.content.Context
import com.example.R
import com.example.model.AttemptQuestionReview
import com.example.model.BookmarkItem
import com.example.model.ExamQuestion
import com.example.model.ExamTrack
import com.example.model.TestAttempt
import com.example.model.UserProfile
import com.example.model.WeekDayOption
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import java.util.UUID

class ExamFirestoreRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private fun requireUserId(): String {
        return auth.currentUser?.uid
            ?: throw IllegalStateException("User must be signed in with Google before accessing Firestore.")
    }

    fun observeUserProfile(userId: String): Flow<UserProfile?> = flow {
        val path = "users/$userId"
        emitAll(
            db.collection("users").document(userId)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObject(
                        UserProfile::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exToLog = firestoreError ?: (error as? Exception)
                    if (exToLog != null && auth.currentUser?.uid == userId) {
                        handleFirestoreError(exToLog, OperationType.GET, path)
                    }
                    throw error
                }
        )
    }

    fun observeTestAttempts(userId: String): Flow<List<TestAttempt>> = flow {
        val path = "users/$userId/attempts"
        emitAll(
            db.collection("users").document(userId).collection("attempts")
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        TestAttempt::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exToLog = firestoreError ?: (error as? Exception)
                    if (exToLog != null && auth.currentUser?.uid == userId) {
                        handleFirestoreError(exToLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    fun observeBookmarks(userId: String): Flow<List<BookmarkItem>> = flow {
        val path = "users/$userId/bookmarks"
        emitAll(
            db.collection("users").document(userId).collection("bookmarks")
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        BookmarkItem::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exToLog = firestoreError ?: (error as? Exception)
                    if (exToLog != null && auth.currentUser?.uid == userId) {
                        handleFirestoreError(exToLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    suspend fun ensureUserProfile(userId: String, displayName: String): Result<Unit> {
        val path = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "Signed-in user mismatch." }
            val docRef = db.collection("users").document(uid)
            val snap = docRef.get().await()
            if (!snap.exists()) {
                val safeName = displayName.trim().ifBlank { "Student" }.take(80)
                val payload = mapOf(
                    "userId" to uid,
                    "displayName" to safeName,
                    "selectedExamTrack" to ExamTrack.BOARD_12.name,
                    "dailyTestLimitEnabled" to true,
                    "totalTestsCompleted" to 0,
                    "bestPercentage" to 0,
                    "reminderEnabled" to true,
                    "reminderHour" to 19,
                    "reminderMinute" to 0,
                    "weeklyExamDay" to WeekDayOption.SUNDAY.name,
                    "lastWeeklyExamKey" to "",
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                docRef.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    suspend fun updateSelectedTrack(userId: String, track: ExamTrack): Result<Unit> {
        val path = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            db.collection("users").document(uid).update(
                mapOf(
                    "selectedExamTrack" to track.name,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun updateExamDisciplineMode(userId: String, enabled: Boolean): Result<Unit> {
        val path = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            db.collection("users").document(uid).update(
                mapOf(
                    "dailyTestLimitEnabled" to enabled,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun updateReminderSettings(
        userId: String,
        enabled: Boolean,
        hour: Int,
        minute: Int,
        weeklyExamDay: String
    ): Result<Unit> {
        val path = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val safeDay = WeekDayOption.fromRaw(weeklyExamDay).name
            db.collection("users").document(uid).update(
                mapOf(
                    "reminderEnabled" to enabled,
                    "reminderHour" to hour.coerceIn(0, 23),
                    "reminderMinute" to minute.coerceIn(0, 59),
                    "weeklyExamDay" to safeDay,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun markWeeklyExamCompleted(userId: String, weekKey: String): Result<Unit> {
        val path = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            db.collection("users").document(uid).update(
                mapOf(
                    "lastWeeklyExamKey" to weekKey.trim().take(40),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun saveTestAttempt(
        userId: String,
        track: ExamTrack,
        subject: String,
        chapterName: String,
        aiGenerated: Boolean,
        questions: List<ExamQuestion>,
        selectedAnswers: Map<Int, Int>,
        durationSeconds: Int,
        previousBestPercentage: Int
    ): Result<TestAttempt> {
        val attemptId = "att_${UUID.randomUUID().toString().replace("-", "").take(16)}"
        val path = "users/$userId/attempts/$attemptId"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            require(questions.isNotEmpty()) { "Cannot save an empty test attempt" }

            val boundedQuestions = questions.take(30)
            var correctCount = 0
            var wrongCount = 0
            var skippedCount = 0

            val reviewMaps = boundedQuestions.mapIndexed { idx, q ->
                val chosen = selectedAnswers[idx] ?: -1
                when {
                    chosen < 0 -> skippedCount++
                    chosen == q.correctIndex -> correctCount++
                    else -> wrongCount++
                }
                mapOf(
                    "questionText" to q.questionText.take(900),
                    "options" to q.options.take(6),
                    "selectedIndex" to chosen,
                    "correctIndex" to q.correctIndex,
                    "explanation" to q.explanation.take(1800),
                    "pyqTag" to (q.pyqTag ?: "").take(80)
                )
            }

            val score = (correctCount * track.positiveMarks) - (wrongCount * track.negativeMarks)
            val maxScore = (boundedQuestions.size * track.positiveMarks).coerceAtLeast(1)
            val accuracyPercent = ((correctCount * 100f) / boundedQuestions.size).toInt().coerceIn(0, 100)
            val safeDuration = durationSeconds.coerceIn(0, 10800)

            val payload = mapOf(
                "userId" to uid,
                "examTrack" to track.name,
                "subject" to subject.trim().take(50).ifBlank { "General" },
                "chapterName" to chapterName.trim().take(120).ifBlank { "Practice Test" },
                "aiGenerated" to aiGenerated,
                "totalQuestions" to boundedQuestions.size,
                "correctCount" to correctCount,
                "wrongCount" to wrongCount,
                "skippedCount" to skippedCount,
                "score" to score,
                "maxScore" to maxScore,
                "accuracyPercent" to accuracyPercent,
                "durationSeconds" to safeDuration,
                "questions" to reviewMaps,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )

            db.collection("users").document(uid)
                .collection("attempts").document(attemptId)
                .set(payload)
                .await()

            // Update aggregate profile metrics safely
            val newBest = maxOf(previousBestPercentage, accuracyPercent).coerceIn(0, 100)
            db.collection("users").document(uid)
                .update(
                    mapOf(
                        "totalTestsCompleted" to FieldValue.increment(1L),
                        "bestPercentage" to newBest,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()

            val reviewModels = boundedQuestions.mapIndexed { idx, q ->
                AttemptQuestionReview(
                    questionText = q.questionText,
                    options = q.options,
                    selectedIndex = (selectedAnswers[idx] ?: -1).toLong(),
                    correctIndex = q.correctIndex.toLong(),
                    explanation = q.explanation,
                    pyqTag = q.pyqTag.orEmpty()
                )
            }

            Result.success(
                TestAttempt(
                    id = attemptId,
                    userId = uid,
                    examTrack = track.name,
                    subject = subject,
                    chapterName = chapterName,
                    aiGenerated = aiGenerated,
                    totalQuestions = boundedQuestions.size.toLong(),
                    correctCount = correctCount.toLong(),
                    wrongCount = wrongCount.toLong(),
                    skippedCount = skippedCount.toLong(),
                    score = score.toLong(),
                    maxScore = maxScore.toLong(),
                    accuracyPercent = accuracyPercent.toLong(),
                    durationSeconds = safeDuration.toLong(),
                    questions = reviewModels
                )
            )
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    suspend fun saveBookmark(
        userId: String,
        track: ExamTrack,
        subject: String,
        chapterName: String,
        questionText: String,
        options: List<String>,
        correctIndex: Int,
        explanation: String,
        pyqTag: String?
    ): Result<Unit> {
        val bookmarkId = "bm_${UUID.randomUUID().toString().replace("-", "").take(16)}"
        val path = "users/$userId/bookmarks/$bookmarkId"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val safeTag = pyqTag?.trim()?.take(80)?.takeIf { it.isNotEmpty() }
            val rawPayload = mapOf(
                "userId" to uid,
                "examTrack" to track.name,
                "subject" to subject.trim().take(50).ifBlank { "General" },
                "chapterName" to chapterName.trim().take(120).ifBlank { "Chapter" },
                "questionText" to questionText.trim().take(1000),
                "options" to options.take(6),
                "correctIndex" to correctIndex.coerceIn(0, 5),
                "explanation" to explanation.trim().take(2000),
                "pyqTag" to safeTag,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            ).filterValues { it != null }

            db.collection("users").document(uid)
                .collection("bookmarks").document(bookmarkId)
                .set(rawPayload)
                .await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    suspend fun deleteBookmark(userId: String, bookmarkId: String): Result<Unit> {
        val path = "users/$userId/bookmarks/$bookmarkId"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            require(bookmarkId.isNotBlank())
            db.collection("users").document(uid)
                .collection("bookmarks").document(bookmarkId)
                .delete()
                .await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, path)
            Result.failure(e)
        }
    }
}
