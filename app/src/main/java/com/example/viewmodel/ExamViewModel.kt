package com.example.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ai.ExamAiService
import com.example.ai.VoiceActionIntent
import com.example.data.CuratedSyllabusRepository
import com.example.data.ExamFirestoreRepository
import com.example.model.BookmarkItem
import com.example.model.ChapterInfo
import com.example.model.ChapterVideoLesson
import com.example.model.ExamQuestion
import com.example.model.ExamTrack
import com.example.model.RobotChatMessage
import com.example.model.Subject
import com.example.model.TestAttempt
import com.example.model.UserProfile
import com.example.model.WeekDayOption
import com.example.model.WeeklyExamPlan
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.content
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Calendar
import java.util.UUID

sealed interface DataState<out T> {
    data object Loading : DataState<Nothing>
    data class Success<T>(val data: T) : DataState<T>
    data class Error(val message: String) : DataState<Nothing>
}

sealed interface AiExamGenState {
    data object Idle : AiExamGenState
    data class Loading(val label: String) : AiExamGenState
    data class Error(val message: String) : AiExamGenState
}

data class ReminderSettingsState(
    val enabled: Boolean = true,
    val hour: Int = 19,
    val minute: Int = 0,
    val weeklyExamDay: WeekDayOption = WeekDayOption.SUNDAY
)

data class InAppReminderAlert(
    val title: String,
    val message: String,
    val isWeeklyExamDue: Boolean,
    val suggestedPlan: WeeklyExamPlan?
)

data class ActiveExamSession(
    val examTrack: ExamTrack,
    val subject: Subject,
    val chapterName: String,
    val aiGenerated: Boolean,
    val questions: List<ExamQuestion>,
    val currentIndex: Int = 0,
    val selectedAnswers: Map<Int, Int> = emptyMap(),
    val totalSeconds: Int,
    val remainingSeconds: Int,
    val isSubmitting: Boolean = false
)

enum class AppTab(val label: String) {
    PREP("Prepare"),
    HISTORY("Scores"),
    SAVED("Saved"),
    ROBOT("RoboPulse")
}

class ExamViewModel(
    private val repository: ExamFirestoreRepository,
    private val aiService: ExamAiService,
    private val currentUserId: String,
    private val displayName: String
) : ViewModel() {

    private companion object {
        const val TAG = "ExamViewModel"
        const val STOP_TIMEOUT_MS = 5000L
        const val REMINDER_TICK_MS = 15_000L
    }

    val profileState: StateFlow<DataState<UserProfile?>> = repository.observeUserProfile(currentUserId)
        .map<UserProfile?, DataState<UserProfile?>> { DataState.Success(it) }
        .catch { error ->
            val firestoreError = generateSequence(error) { it.cause }
                .filterIsInstance<FirebaseFirestoreException>()
                .firstOrNull()
            if (firestoreError == null && error is CancellationException) throw error
            val root = firestoreError ?: error
            Log.w(TAG, "Error observing profile", root)
            emit(DataState.Error(root.message ?: "Failed to load student profile"))
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
            initialValue = DataState.Loading
        )

    val attemptsState: StateFlow<DataState<List<TestAttempt>>> = repository.observeTestAttempts(currentUserId)
        .map<List<TestAttempt>, DataState<List<TestAttempt>>> { DataState.Success(it) }
        .catch { error ->
            val firestoreError = generateSequence(error) { it.cause }
                .filterIsInstance<FirebaseFirestoreException>()
                .firstOrNull()
            if (firestoreError == null && error is CancellationException) throw error
            val root = firestoreError ?: error
            Log.w(TAG, "Error observing attempts", root)
            emit(DataState.Error(root.message ?: "Failed to load test history"))
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
            initialValue = DataState.Loading
        )

    val bookmarksState: StateFlow<DataState<List<BookmarkItem>>> = repository.observeBookmarks(currentUserId)
        .map<List<BookmarkItem>, DataState<List<BookmarkItem>>> { DataState.Success(it) }
        .catch { error ->
            val firestoreError = generateSequence(error) { it.cause }
                .filterIsInstance<FirebaseFirestoreException>()
                .firstOrNull()
            if (firestoreError == null && error is CancellationException) throw error
            val root = firestoreError ?: error
            Log.w(TAG, "Error observing bookmarks", root)
            emit(DataState.Error(root.message ?: "Failed to load bookmarks"))
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
            initialValue = DataState.Loading
        )

    private val _selectedTab = MutableStateFlow(AppTab.PREP)
    val selectedTab: StateFlow<AppTab> = _selectedTab.asStateFlow()

    private val _selectedTrack = MutableStateFlow(ExamTrack.BOARD_12)
    val selectedTrack: StateFlow<ExamTrack> = _selectedTrack.asStateFlow()

    private val _selectedSubject = MutableStateFlow(Subject.PHYSICS)
    val selectedSubject: StateFlow<Subject> = _selectedSubject.asStateFlow()

    private val _classLevelFilter = MutableStateFlow<Int?>(null)
    val classLevelFilter: StateFlow<Int?> = _classLevelFilter.asStateFlow()

    private val _dailyLimitMode = MutableStateFlow(true)
    val dailyLimitMode: StateFlow<Boolean> = _dailyLimitMode.asStateFlow()

    private val _studyChapterSheet = MutableStateFlow<ChapterInfo?>(null)
    val studyChapterSheet: StateFlow<ChapterInfo?> = _studyChapterSheet.asStateFlow()

    private val _activeVideoLesson = MutableStateFlow<ChapterVideoLesson?>(null)
    val activeVideoLesson: StateFlow<ChapterVideoLesson?> = _activeVideoLesson.asStateFlow()

    private val _reminderSettings = MutableStateFlow(ReminderSettingsState())
    val reminderSettings: StateFlow<ReminderSettingsState> = _reminderSettings.asStateFlow()

    private val _activeInAppReminder = MutableStateFlow<InAppReminderAlert?>(null)
    val activeInAppReminder: StateFlow<InAppReminderAlert?> = _activeInAppReminder.asStateFlow()

    private val _activeSession = MutableStateFlow<ActiveExamSession?>(null)
    val activeSession: StateFlow<ActiveExamSession?> = _activeSession.asStateFlow()

    private val _reviewAttempt = MutableStateFlow<TestAttempt?>(null)
    val reviewAttempt: StateFlow<TestAttempt?> = _reviewAttempt.asStateFlow()

    private val _aiExamState = MutableStateFlow<AiExamGenState>(AiExamGenState.Idle)
    val aiExamState: StateFlow<AiExamGenState> = _aiExamState.asStateFlow()

    private val _robotSheetOpen = MutableStateFlow(false)
    val robotSheetOpen: StateFlow<Boolean> = _robotSheetOpen.asStateFlow()

    private val _voiceSpeakEnabled = MutableStateFlow(true)
    val voiceSpeakEnabled: StateFlow<Boolean> = _voiceSpeakEnabled.asStateFlow()

    private val _robotMessages = MutableStateFlow(
        listOf(
            RobotChatMessage(
                id = "welcome",
                fromRobot = true,
                text = "Hi! I'm RoboPulse, your AI exam co-pilot for 11th, 12th, 12th Board, NEET, JEE, and CET. Speak a command like \"Start weekly 12th Board exam\" or \"Start NEET Biology test\", or ask me any syllabus formula!"
            )
        )
    )
    val robotMessages: StateFlow<List<RobotChatMessage>> = _robotMessages.asStateFlow()

    private val _isRobotResponding = MutableStateFlow(false)
    val isRobotResponding: StateFlow<Boolean> = _isRobotResponding.asStateFlow()

    private val _toastMessage = MutableStateFlow<String?>(null)
    val toastMessage: StateFlow<String?> = _toastMessage.asStateFlow()

    private val _speakQueue = MutableStateFlow<String?>(null)
    val speakQueue: StateFlow<String?> = _speakQueue.asStateFlow()

    val completedChapterKeys: StateFlow<Set<String>> = combine(attemptsState, _dailyLimitMode) { state, limitOn ->
        if (!limitOn || state !is DataState.Success) emptySet()
        else state.data
            .filter { !it.aiGenerated }
            .map { "${it.examTrack}::${it.chapterName}" }
            .toSet()
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), emptySet())

    val weeklyPlans: StateFlow<List<WeeklyExamPlan>> = combine(_selectedTrack, profileState) { track, pState ->
        val completedWeekKey = (pState as? DataState.Success)?.data?.lastWeeklyExamKey.orEmpty()
        CuratedSyllabusRepository.weeklyPlansFor(track, completedWeekKey)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
        initialValue = CuratedSyllabusRepository.weeklyPlansFor(ExamTrack.BOARD_12, "")
    )

    private val chatHistory = mutableListOf<Content>()
    private var timerJob: Job? = null
    private var hasSyncedInitialProfile = false
    private var pendingWeeklyKeyForSession: String? = null
    private var lastFiredMinuteKey: String? = null
    private var snoozeUntilMillis: Long = 0L

    init {
        viewModelScope.launch {
            repository.ensureUserProfile(currentUserId, displayName)
        }
        viewModelScope.launch {
            profileState.collect { state ->
                if (state is DataState.Success && state.data != null) {
                    val user = state.data
                    _reminderSettings.value = ReminderSettingsState(
                        enabled = user.reminderEnabled,
                        hour = user.reminderHour.toInt().coerceIn(0, 23),
                        minute = user.reminderMinute.toInt().coerceIn(0, 59),
                        weeklyExamDay = WeekDayOption.fromRaw(user.weeklyExamDay)
                    )
                    if (!hasSyncedInitialProfile) {
                        hasSyncedInitialProfile = true
                        val track = ExamTrack.fromRaw(user.selectedExamTrack)
                        _selectedTrack.value = track
                        if (_selectedSubject.value !in track.subjects()) {
                            _selectedSubject.value = track.subjects().first()
                        }
                        _dailyLimitMode.value = user.dailyTestLimitEnabled
                    }
                }
            }
        }
        viewModelScope.launch {
            while (true) {
                checkInAppReminderTick()
                delay(REMINDER_TICK_MS)
            }
        }
    }

    private fun checkInAppReminderTick() {
        if (_activeSession.value != null || _activeInAppReminder.value != null) return
        val settings = _reminderSettings.value
        if (!settings.enabled) return

        val now = Calendar.getInstance()
        if (snoozeUntilMillis > 0L) {
            if (now.timeInMillis >= snoozeUntilMillis) {
                snoozeUntilMillis = 0L
                fireReminderAlert()
            }
            return
        }

        val currentHour = now.get(Calendar.HOUR_OF_DAY)
        val currentMinute = now.get(Calendar.MINUTE)
        if (currentHour == settings.hour && currentMinute == settings.minute) {
            val minuteKey = "%04d-%02d-%02d %02d:%02d".format(
                now.get(Calendar.YEAR),
                now.get(Calendar.MONTH) + 1,
                now.get(Calendar.DAY_OF_MONTH),
                currentHour,
                currentMinute
            )
            if (minuteKey != lastFiredMinuteKey) {
                lastFiredMinuteKey = minuteKey
                fireReminderAlert()
            }
        }
    }

    private fun fireReminderAlert() {
        val settings = _reminderSettings.value
        val track = _selectedTrack.value
        val thisWeekPlan = weeklyPlans.value.firstOrNull()
        val todayDayOfWeek = Calendar.getInstance().get(Calendar.DAY_OF_WEEK)
        val isWeeklyDue = (todayDayOfWeek == settings.weeklyExamDay.calendarDay) &&
            (thisWeekPlan?.completed == false)

        val timeText = "%02d:%02d".format(settings.hour, settings.minute)
        val title = if (isWeeklyDue) {
            "Weekly Auto-Exam Due (${settings.weeklyExamDay.label})"
        } else {
            "Study & Practice Reminder ($timeText)"
        }
        val message = if (isWeeklyDue) {
            val plan = checkNotNull(thisWeekPlan)
            "Your ${track.displayName} weekly exam on \"${plan.chapter.title}\" is ready. Review the syllabus notes and take your weekly test now!"
        } else if (thisWeekPlan != null) {
            "Time for your $timeText study session! Revise ${track.displayName} syllabus or try this week's exam: ${thisWeekPlan.chapter.title}."
        } else {
            "Time for your $timeText ${track.displayName} study and chapter test session!"
        }

        _activeInAppReminder.value = InAppReminderAlert(
            title = title,
            message = message,
            isWeeklyExamDue = isWeeklyDue,
            suggestedPlan = thisWeekPlan
        )
        if (_voiceSpeakEnabled.value) {
            _speakQueue.value = "$title. $message"
        }
    }

    fun triggerPreviewReminder() {
        fireReminderAlert()
    }

    fun updateReminderSchedule(
        enabled: Boolean,
        hour: Int,
        minute: Int,
        weeklyDay: WeekDayOption
    ) {
        val clampedHour = hour.coerceIn(0, 23)
        val clampedMin = minute.coerceIn(0, 59)
        _reminderSettings.value = ReminderSettingsState(
            enabled = enabled,
            hour = clampedHour,
            minute = clampedMin,
            weeklyExamDay = weeklyDay
        )
        lastFiredMinuteKey = null
        snoozeUntilMillis = 0L

        viewModelScope.launch {
            val result = repository.updateReminderSettings(
                userId = currentUserId,
                enabled = enabled,
                hour = clampedHour,
                minute = clampedMin,
                weeklyExamDay = weeklyDay.name
            )
            result.fold(
                onSuccess = {
                    val timeStr = "%02d:%02d".format(clampedHour, clampedMin)
                    _toastMessage.value = if (enabled) {
                        "In-app reminder set for $timeStr • Weekly exam on ${weeklyDay.label}"
                    } else {
                        "In-app study reminders paused."
                    }
                },
                onFailure = {
                    _toastMessage.value = "Could not save reminder schedule."
                }
            )
        }
    }

    fun snoozeReminder(minutes: Int = 10) {
        _activeInAppReminder.value = null
        snoozeUntilMillis = System.currentTimeMillis() + minutes * 60_000L
        _toastMessage.value = "Reminder snoozed for $minutes minutes."
    }

    fun dismissReminder() {
        _activeInAppReminder.value = null
        snoozeUntilMillis = 0L
    }

    fun startExamFromReminder() {
        val suggested = _activeInAppReminder.value?.suggestedPlan
        dismissReminder()
        if (suggested != null) {
            startWeeklyAutoExam(suggested)
        }
    }

    fun selectTab(tab: AppTab) {
        _selectedTab.value = tab
    }

    fun openRobotSheet() {
        _robotSheetOpen.value = true
    }

    fun closeRobotSheet() {
        _robotSheetOpen.value = false
    }

    fun openChapterSyllabus(chapter: ChapterInfo) {
        _studyChapterSheet.value = chapter
    }

    fun closeChapterSyllabus() {
        _studyChapterSheet.value = null
    }

    fun openChapterVideoLesson(chapter: ChapterInfo) {
        _studyChapterSheet.value = null
        _activeVideoLesson.value = CuratedSyllabusRepository.videoLessonFor(chapter, _selectedTrack.value)
    }

    fun closeVideoLesson() {
        _activeVideoLesson.value = null
    }

    fun askRobotToExplainChapter(chapter: ChapterInfo) {
        _studyChapterSheet.value = null
        _robotSheetOpen.value = true
        sendMessageToRobot(
            text = "Teach me the key syllabus concepts, formulas, and common exam traps for Class ${chapter.classLevel} ${chapter.subject.label}: ${chapter.title}.",
            contextInfo = "Syllabus summary: ${chapter.syllabusSummary}. Key notes: ${chapter.studyNotes.joinToString(" | ")}"
        )
    }

    fun toggleVoiceSpeak(enabled: Boolean) {
        _voiceSpeakEnabled.value = enabled
    }

    fun consumeSpeakQueue() {
        _speakQueue.value = null
    }

    fun clearToast() {
        _toastMessage.value = null
    }

    fun clearAiExamError() {
        if (_aiExamState.value is AiExamGenState.Error) {
            _aiExamState.value = AiExamGenState.Idle
        }
    }

    fun selectTrack(track: ExamTrack) {
        _selectedTrack.value = track
        _classLevelFilter.value = null
        if (_selectedSubject.value !in track.subjects()) {
            _selectedSubject.value = track.subjects().first()
        }
        viewModelScope.launch {
            repository.updateSelectedTrack(currentUserId, track)
        }
    }

    fun selectSubject(subject: Subject) {
        if (subject in _selectedTrack.value.subjects()) {
            _selectedSubject.value = subject
        }
    }

    fun selectClassLevelFilter(level: Int?) {
        _classLevelFilter.value = level
    }

    fun toggleDailyLimitMode(enabled: Boolean) {
        _dailyLimitMode.value = enabled
        viewModelScope.launch {
            repository.updateExamDisciplineMode(currentUserId, enabled)
        }
    }

    fun startCuratedChapterTest(chapter: ChapterInfo) {
        val track = _selectedTrack.value
        val key = "${track.name}::${chapter.title}"
        if (_dailyLimitMode.value && key in completedChapterKeys.value) {
            val existingAttempt = (attemptsState.value as? DataState.Success)?.data
                ?.firstOrNull { !it.aiGenerated && it.examTrack == track.name && it.chapterName == chapter.title }
            if (existingAttempt != null) {
                _reviewAttempt.value = existingAttempt
                _toastMessage.value = "1-Attempt Exam Rule active: reviewing your submitted paper. Use AI Auto-Prepare for a fresh paper!"
                return
            }
        }

        val questions = CuratedSyllabusRepository.questionsForChapter(chapter.id, track)
        if (questions.isEmpty()) {
            _toastMessage.value = "No questions available for this chapter."
            return
        }
        pendingWeeklyKeyForSession = null
        launchSession(
            track = track,
            subject = chapter.subject,
            chapterName = chapter.title,
            aiGenerated = false,
            questions = questions
        )
    }

    fun startWeeklyAutoExam(plan: WeeklyExamPlan, useAiFreshPaper: Boolean = false) {
        if (useAiFreshPaper) {
            pendingWeeklyKeyForSession = plan.weekKey
            generateAndStartAiExamInternal(
                subject = plan.subject,
                chapterTitle = "Weekly (${plan.weekKey.substringAfter("-")}): ${plan.chapter.title}",
                isFullSyllabus = false,
                questionCount = 6,
                weeklyKey = plan.weekKey
            )
            return
        }

        val questions = CuratedSyllabusRepository.questionsForChapter(plan.chapter.id, plan.track)
        if (questions.isEmpty()) {
            _toastMessage.value = "No questions found for this weekly exam."
            return
        }
        pendingWeeklyKeyForSession = plan.weekKey
        launchSession(
            track = plan.track,
            subject = plan.subject,
            chapterName = "Weekly (${plan.weekKey.substringAfter("-")}): ${plan.chapter.title}",
            aiGenerated = false,
            questions = questions
        )
    }

    fun generateAndStartAiExam(
        subject: Subject,
        chapterTitle: String,
        isFullSyllabus: Boolean,
        questionCount: Int = 6
    ) {
        generateAndStartAiExamInternal(
            subject = subject,
            chapterTitle = chapterTitle,
            isFullSyllabus = isFullSyllabus,
            questionCount = questionCount,
            weeklyKey = null
        )
    }

    private fun generateAndStartAiExamInternal(
        subject: Subject,
        chapterTitle: String,
        isFullSyllabus: Boolean,
        questionCount: Int,
        weeklyKey: String?
    ) {
        val track = _selectedTrack.value
        val label = if (isFullSyllabus) {
            "Preparing ${track.shortLabel} ${subject.label} Previous-Exam Syllabus..."
        } else {
            "Preparing ${track.shortLabel} AI Test: $chapterTitle..."
        }

        viewModelScope.launch {
            _aiExamState.value = AiExamGenState.Loading(label)
            val result = aiService.generateExamPaper(
                track = track,
                subject = subject,
                chapterTitle = chapterTitle,
                isFullSyllabus = isFullSyllabus,
                questionCount = questionCount
            )
            result.fold(
                onSuccess = { generated ->
                    _aiExamState.value = AiExamGenState.Idle
                    val finalChapterName = if (isFullSyllabus) {
                        "${track.shortLabel} ${subject.label} Full Syllabus"
                    } else if (weeklyKey != null) {
                        chapterTitle
                    } else {
                        "$chapterTitle (AI PYQ)"
                    }
                    pendingWeeklyKeyForSession = weeklyKey
                    launchSession(
                        track = track,
                        subject = subject,
                        chapterName = finalChapterName,
                        aiGenerated = true,
                        questions = generated
                    )
                },
                onFailure = { error ->
                    pendingWeeklyKeyForSession = null
                    _aiExamState.value = AiExamGenState.Error(
                        error.localizedMessage ?: "Failed to prepare AI exam paper."
                    )
                }
            )
        }
    }

    private fun launchSession(
        track: ExamTrack,
        subject: Subject,
        chapterName: String,
        aiGenerated: Boolean,
        questions: List<ExamQuestion>
    ) {
        timerJob?.cancel()
        val totalSeconds = track.minutesPerPaper * 60
        _reviewAttempt.value = null
        _studyChapterSheet.value = null
        _activeSession.value = ActiveExamSession(
            examTrack = track,
            subject = subject,
            chapterName = chapterName,
            aiGenerated = aiGenerated,
            questions = questions,
            currentIndex = 0,
            selectedAnswers = emptyMap(),
            totalSeconds = totalSeconds,
            remainingSeconds = totalSeconds
        )

        timerJob = viewModelScope.launch {
            while (true) {
                delay(1000L)
                val current = _activeSession.value ?: break
                if (current.isSubmitting) break
                val next = current.remainingSeconds - 1
                if (next <= 0) {
                    _activeSession.value = current.copy(remainingSeconds = 0)
                    submitActiveTest()
                    break
                } else {
                    _activeSession.value = current.copy(remainingSeconds = next)
                }
            }
        }
    }

    fun selectOption(questionIndex: Int, optionIndex: Int) {
        val current = _activeSession.value ?: return
        if (current.isSubmitting) return
        val updated = current.selectedAnswers.toMutableMap().apply {
            put(questionIndex, optionIndex)
        }
        _activeSession.value = current.copy(selectedAnswers = updated)
    }

    fun clearSelection(questionIndex: Int) {
        val current = _activeSession.value ?: return
        if (current.isSubmitting) return
        val updated = current.selectedAnswers.toMutableMap().apply {
            remove(questionIndex)
        }
        _activeSession.value = current.copy(selectedAnswers = updated)
    }

    fun goToQuestion(index: Int) {
        val current = _activeSession.value ?: return
        if (index in current.questions.indices) {
            _activeSession.value = current.copy(currentIndex = index)
        }
    }

    fun exitActiveTest() {
        timerJob?.cancel()
        pendingWeeklyKeyForSession = null
        _activeSession.value = null
    }

    fun submitActiveTest() {
        val session = _activeSession.value ?: return
        if (session.isSubmitting) return
        timerJob?.cancel()
        _activeSession.value = session.copy(isSubmitting = true)

        val elapsed = (session.totalSeconds - session.remainingSeconds).coerceAtLeast(1)
        val prevBest = ((profileState.value as? DataState.Success)?.data?.bestPercentage ?: 0L).toInt()
        val completedWeeklyKey = pendingWeeklyKeyForSession

        viewModelScope.launch {
            val result = repository.saveTestAttempt(
                userId = currentUserId,
                track = session.examTrack,
                subject = session.subject.label,
                chapterName = session.chapterName,
                aiGenerated = session.aiGenerated,
                questions = session.questions,
                selectedAnswers = session.selectedAnswers,
                durationSeconds = elapsed,
                previousBestPercentage = prevBest
            )
            result.fold(
                onSuccess = { savedAttempt ->
                    pendingWeeklyKeyForSession = null
                    _activeSession.value = null
                    _reviewAttempt.value = savedAttempt
                    if (!completedWeeklyKey.isNullOrBlank()) {
                        repository.markWeeklyExamCompleted(currentUserId, completedWeeklyKey)
                    }
                    if (_voiceSpeakEnabled.value) {
                        _speakQueue.value =
                            "Test submitted. You scored ${savedAttempt.score} out of ${savedAttempt.maxScore}, with ${savedAttempt.accuracyPercent} percent accuracy."
                    }
                },
                onFailure = { error ->
                    _activeSession.value = session.copy(isSubmitting = false)
                    _toastMessage.value = "Could not save score: ${error.localizedMessage ?: "Network error"}"
                }
            )
        }
    }

    fun openAttemptReview(attempt: TestAttempt) {
        _reviewAttempt.value = attempt
    }

    fun closeReview() {
        _reviewAttempt.value = null
    }

    fun bookmarkQuestion(
        track: ExamTrack,
        subject: String,
        chapterName: String,
        questionText: String,
        options: List<String>,
        correctIndex: Int,
        explanation: String,
        pyqTag: String?
    ) {
        viewModelScope.launch {
            val result = repository.saveBookmark(
                userId = currentUserId,
                track = track,
                subject = subject,
                chapterName = chapterName,
                questionText = questionText,
                options = options,
                correctIndex = correctIndex,
                explanation = explanation,
                pyqTag = pyqTag
            )
            result.fold(
                onSuccess = { _toastMessage.value = "Saved to Bookmarks for quick revision." },
                onFailure = { _toastMessage.value = "Failed to save bookmark." }
            )
        }
    }

    fun deleteBookmark(bookmarkId: String) {
        viewModelScope.launch {
            repository.deleteBookmark(currentUserId, bookmarkId)
        }
    }

    fun askRobotAboutQuestion(questionText: String, explanation: String, chapterName: String) {
        _robotSheetOpen.value = true
        sendMessageToRobot(
            text = "Help me understand this $chapterName question step-by-step and give a memory trick: $questionText",
            contextInfo = "Official explanation: $explanation"
        )
    }

    fun handleVoiceTranscript(transcript: String) {
        val clean = transcript.trim()
        if (clean.isBlank()) return

        when (val intent = aiService.parseVoiceCommand(clean)) {
            is VoiceActionIntent.StartWeeklyExam -> {
                val targetTrack = intent.track ?: _selectedTrack.value
                selectTrack(targetTrack)
                val completedWeekKey = (profileState.value as? DataState.Success)?.data?.lastWeeklyExamKey.orEmpty()
                val plan = CuratedSyllabusRepository.weeklyPlansFor(targetTrack, completedWeekKey).firstOrNull()
                if (plan != null) {
                    val reply = "Starting your weekly ${targetTrack.displayName} exam: ${plan.chapter.title}!"
                    appendRobotPair(clean, reply)
                    if (_voiceSpeakEnabled.value) _speakQueue.value = reply
                    _robotSheetOpen.value = false
                    startWeeklyAutoExam(plan)
                } else {
                    sendMessageToRobot(clean, contextInfo = null)
                }
            }
            is VoiceActionIntent.SwitchTrackOnly -> {
                selectTrack(intent.track)
                val reply = "Switched your exam mode to ${intent.track.displayName} (${intent.track.markingRuleLabel()})."
                appendRobotPair(clean, reply)
                if (_voiceSpeakEnabled.value) _speakQueue.value = reply
            }
            is VoiceActionIntent.SwitchTrackAndStartTest -> {
                val targetTrack = intent.track ?: _selectedTrack.value
                selectTrack(targetTrack)
                val targetSubject = intent.subject ?: _selectedSubject.value
                if (targetSubject in targetTrack.subjects()) {
                    selectSubject(targetSubject)
                }
                val activeSubj = _selectedSubject.value
                val reply = "Preparing an AI ${targetTrack.shortLabel} ${activeSubj.label} exam from previous syllabus now!"
                appendRobotPair(clean, reply)
                if (_voiceSpeakEnabled.value) _speakQueue.value = reply
                _robotSheetOpen.value = false
                generateAndStartAiExam(
                    subject = activeSubj,
                    chapterTitle = "${targetTrack.shortLabel} ${activeSubj.label}",
                    isFullSyllabus = true
                )
            }
            is VoiceActionIntent.AskRobot -> {
                sendMessageToRobot(clean, contextInfo = null)
            }
        }
    }

    private fun appendRobotPair(userText: String, robotText: String) {
        val userMsg = RobotChatMessage(id = UUID.randomUUID().toString(), fromRobot = false, text = userText)
        val botMsg = RobotChatMessage(id = UUID.randomUUID().toString(), fromRobot = true, text = robotText)
        _robotMessages.value = _robotMessages.value + userMsg + botMsg
    }

    fun sendMessageToRobot(text: String, contextInfo: String? = null) {
        val clean = text.trim()
        if (clean.isBlank() || _isRobotResponding.value) return

        val userMsg = RobotChatMessage(
            id = UUID.randomUUID().toString(),
            fromRobot = false,
            text = clean
        )
        val botMsgId = UUID.randomUUID().toString()
        val placeholderBot = RobotChatMessage(
            id = botMsgId,
            fromRobot = true,
            text = "",
            streaming = true
        )
        _robotMessages.value = _robotMessages.value + userMsg + placeholderBot
        _isRobotResponding.value = true

        viewModelScope.launch {
            var latestReply = ""
            try {
                aiService.streamRobotTutorReply(
                    userMessage = clean,
                    track = _selectedTrack.value,
                    contextInfo = contextInfo,
                    history = chatHistory.toList()
                ).collect { partial ->
                    latestReply = partial
                    _robotMessages.value = _robotMessages.value.map { msg ->
                        if (msg.id == botMsgId) msg.copy(text = partial, streaming = true) else msg
                    }
                }

                _robotMessages.value = _robotMessages.value.map { msg ->
                    if (msg.id == botMsgId) msg.copy(text = latestReply, streaming = false) else msg
                }

                if (latestReply.isNotBlank()) {
                    chatHistory.add(content("user") { text(clean) })
                    chatHistory.add(content("model") { text(latestReply) })
                    if (chatHistory.size > 12) {
                        chatHistory.removeAt(0)
                        chatHistory.removeAt(0)
                    }
                    if (_voiceSpeakEnabled.value) {
                        _speakQueue.value = latestReply
                    }
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "RoboPulse response failed", e)
                val errMsg = "RoboPulse error: ${e.localizedMessage ?: "Could not reach AI Tutor. Please try again."}"
                _robotMessages.value = _robotMessages.value.map { msg ->
                    if (msg.id == botMsgId) msg.copy(text = errMsg, streaming = false) else msg
                }
            } finally {
                _isRobotResponding.value = false
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
    }
}
