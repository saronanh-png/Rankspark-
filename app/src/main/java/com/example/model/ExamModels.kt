package com.example.model

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp
import java.util.Calendar

enum class ExamTrack(
    val displayName: String,
    val shortLabel: String,
    val tagline: String,
    val positiveMarks: Int,
    val negativeMarks: Int,
    val minutesPerPaper: Int,
    val syllabusScope: String,
    val classLevels: List<Int>
) {
    BOARD_12(
        displayName = "12th Board",
        shortLabel = "12TH BOARD",
        tagline = "Class 12 Board Final Prep • Previous 10-Yr Blueprint",
        positiveMarks = 1,
        negativeMarks = 0,
        minutesPerPaper = 15,
        syllabusScope = "NCERT Class 12 Board Exam Blueprint & Previous 10-Year Papers",
        classLevels = listOf(12)
    ),
    CLASS_11(
        displayName = "11th Exams",
        shortLabel = "11TH",
        tagline = "Class 11 NCERT Foundation & Annual Exam Prep",
        positiveMarks = 1,
        negativeMarks = 0,
        minutesPerPaper = 12,
        syllabusScope = "NCERT Class 11 Full Chapter-Wise Syllabus & School Finals",
        classLevels = listOf(11)
    ),
    CLASS_12(
        displayName = "12th Exams",
        shortLabel = "12TH",
        tagline = "Class 12 Term, Unit & Pre-Board Chapter Prep",
        positiveMarks = 1,
        negativeMarks = 0,
        minutesPerPaper = 12,
        syllabusScope = "NCERT Class 12 Unit Tests & Pre-Board Syllabus",
        classLevels = listOf(12)
    ),
    NEET(
        displayName = "NEET UG",
        shortLabel = "NEET",
        tagline = "Medical Entrance • 11th + 12th NCERT + PYQs",
        positiveMarks = 4,
        negativeMarks = 1,
        minutesPerPaper = 15,
        syllabusScope = "NTA NEET UG Class 11 & 12 Physics, Chemistry & Biology PYQ Syllabus",
        classLevels = listOf(11, 12)
    ),
    JEE(
        displayName = "JEE Main",
        shortLabel = "JEE",
        tagline = "Engineering • 11th + 12th Numericals + PYQs",
        positiveMarks = 4,
        negativeMarks = 1,
        minutesPerPaper = 18,
        syllabusScope = "NTA JEE Main Class 11 & 12 Physics, Chemistry & Maths PYQ Syllabus",
        classLevels = listOf(11, 12)
    ),
    CET(
        displayName = "CET",
        shortLabel = "CET",
        tagline = "State CET • 11th + 12th Speed-Solving PYQs",
        positiveMarks = 1,
        negativeMarks = 0,
        minutesPerPaper = 10,
        syllabusScope = "State CET Class 11 & 12 Speed-Solving Previous Exam Syllabus",
        classLevels = listOf(11, 12)
    );

    fun subjects(): List<Subject> = when (this) {
        BOARD_12, CLASS_11, CLASS_12, CET -> listOf(
            Subject.PHYSICS,
            Subject.CHEMISTRY,
            Subject.MATHEMATICS,
            Subject.BIOLOGY
        )
        NEET -> listOf(Subject.PHYSICS, Subject.CHEMISTRY, Subject.BIOLOGY)
        JEE -> listOf(Subject.PHYSICS, Subject.CHEMISTRY, Subject.MATHEMATICS)
    }

    fun markingRuleLabel(): String =
        if (negativeMarks > 0) "+$positiveMarks / -$negativeMarks marking" else "+$positiveMarks / 0 no negative"

    companion object {
        val schoolBoardTracks: List<ExamTrack> = listOf(CLASS_11, CLASS_12, BOARD_12)
        val competitiveEntranceTracks: List<ExamTrack> = listOf(NEET, JEE, CET)

        fun fromRaw(raw: String?): ExamTrack {
            if (raw.equals("BOARD", ignoreCase = true)) return BOARD_12
            return entries.firstOrNull { it.name.equals(raw, ignoreCase = true) } ?: BOARD_12
        }
    }
}

enum class Subject(val label: String) {
    PHYSICS("Physics"),
    CHEMISTRY("Chemistry"),
    MATHEMATICS("Mathematics"),
    BIOLOGY("Biology");

    companion object {
        fun fromRaw(raw: String?): Subject =
            entries.firstOrNull {
                it.label.equals(raw, ignoreCase = true) || it.name.equals(raw, ignoreCase = true)
            } ?: PHYSICS
    }
}

enum class WeekDayOption(val label: String, val shortLabel: String, val calendarDay: Int) {
    MONDAY("Monday", "Mon", Calendar.MONDAY),
    TUESDAY("Tuesday", "Tue", Calendar.TUESDAY),
    WEDNESDAY("Wednesday", "Wed", Calendar.WEDNESDAY),
    THURSDAY("Thursday", "Thu", Calendar.THURSDAY),
    FRIDAY("Friday", "Fri", Calendar.FRIDAY),
    SATURDAY("Saturday", "Sat", Calendar.SATURDAY),
    SUNDAY("Sunday", "Sun", Calendar.SUNDAY);

    companion object {
        fun fromRaw(raw: String?): WeekDayOption =
            entries.firstOrNull { it.name.equals(raw, ignoreCase = true) } ?: SUNDAY
    }
}

data class ChapterInfo(
    val id: String,
    val classLevel: Int,
    val subject: Subject,
    val title: String,
    val syllabusSummary: String,
    val studyNotes: List<String>,
    val pyqWeightage: String,
    val tracks: List<ExamTrack>
)

data class WeeklyExamPlan(
    val weekKey: String,
    val weekLabel: String,
    val track: ExamTrack,
    val subject: Subject,
    val chapter: ChapterInfo,
    val completed: Boolean
)

data class ExamQuestion(
    val id: String,
    val subject: Subject,
    val chapterName: String,
    val questionText: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val pyqTag: String? = null,
    val conceptHint: String = ""
)

@Keep
@IgnoreExtraProperties
data class UserProfile(
    @DocumentId val id: String = "",
    val userId: String = "",
    val displayName: String = "",
    val selectedExamTrack: String = "BOARD_12",
    val dailyTestLimitEnabled: Boolean = true,
    val totalTestsCompleted: Long = 0L,
    val bestPercentage: Long = 0L,
    val reminderEnabled: Boolean = true,
    val reminderHour: Long = 19L,
    val reminderMinute: Long = 0L,
    val weeklyExamDay: String = "SUNDAY",
    val lastWeeklyExamKey: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class AttemptQuestionReview(
    val questionText: String = "",
    val options: List<String> = emptyList(),
    val selectedIndex: Long = -1L,
    val correctIndex: Long = 0L,
    val explanation: String = "",
    val pyqTag: String = ""
)

@Keep
@IgnoreExtraProperties
data class TestAttempt(
    @DocumentId val id: String = "",
    val userId: String = "",
    val examTrack: String = "BOARD_12",
    val subject: String = "",
    val chapterName: String = "",
    val aiGenerated: Boolean = false,
    val totalQuestions: Long = 0L,
    val correctCount: Long = 0L,
    val wrongCount: Long = 0L,
    val skippedCount: Long = 0L,
    val score: Long = 0L,
    val maxScore: Long = 0L,
    val accuracyPercent: Long = 0L,
    val durationSeconds: Long = 0L,
    val questions: List<AttemptQuestionReview> = emptyList(),
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class BookmarkItem(
    @DocumentId val id: String = "",
    val userId: String = "",
    val examTrack: String = "BOARD_12",
    val subject: String = "",
    val chapterName: String = "",
    val questionText: String = "",
    val options: List<String> = emptyList(),
    val correctIndex: Long = 0L,
    val explanation: String = "",
    val pyqTag: String? = null,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

data class RobotChatMessage(
    val id: String,
    val fromRobot: Boolean,
    val text: String,
    val streaming: Boolean = false
)

data class ConceptLessonSlide(
    val sceneLabel: String,
    val title: String,
    val keyPoints: List<String>,
    val formulaHighlight: String,
    val examTip: String
)

data class ChapterVideoLesson(
    val chapter: ChapterInfo,
    val track: ExamTrack,
    val durationLabel: String,
    val slides: List<ConceptLessonSlide>,
    val youtubeSearchQuery: String
)

data class TrackPrepGuide(
    val track: ExamTrack,
    val overview: String,
    val syllabusSplit: String,
    val examStrategy: String,
    val scoreTargetTip: String
)
