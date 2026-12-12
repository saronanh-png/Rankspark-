package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.SmartToy
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.SmartToy
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.ai.ExamAiService
import com.example.auth.authStateFlow
import com.example.auth.signOut
import com.example.data.ExamFirestoreRepository
import com.example.firebase.configureAppCheck
import com.example.model.ExamTrack
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.ChapterSyllabusStudyContent
import com.example.ui.screens.ConceptVideoClassroomScreen
import com.example.ui.screens.ExamRunnerScreen
import com.example.ui.screens.InAppReminderAlertDialog
import com.example.ui.screens.PrepDashboardScreen
import com.example.ui.screens.RobotTutorView
import com.example.ui.screens.SavedBookmarksScreen
import com.example.ui.screens.ScoresHistoryScreen
import com.example.ui.screens.TestReviewScreen
import com.example.ui.screens.trackAccentColor
import com.example.ui.theme.ExamPulseTheme
import com.example.viewmodel.AppTab
import com.example.viewmodel.DataState
import com.example.viewmodel.ExamViewModel
import com.example.voice.VoiceAssistantManager
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Configure Firebase App Check before Compose UI, ViewModels, or Firebase operations.
        configureAppCheck(this, intent)

        enableEdgeToEdge()
        setContent {
            ExamPulseTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val auth = remember { Firebase.auth }
    val currentUser by auth.authStateFlow().collectAsStateWithLifecycle(initialValue = auth.currentUser)

    val user = currentUser
    if (user == null) {
        AuthScreen(onAuthSuccess = {})
    } else {
        key(user.uid) {
            AuthenticatedExamApp(
                currentUserId = user.uid,
                displayName = user.displayName ?: user.email ?: "Student"
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuthenticatedExamApp(
    currentUserId: String,
    displayName: String
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }

    val examViewModel: ExamViewModel = viewModel(
        key = currentUserId,
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) {
                    "APPLICATION_KEY missing from CreationExtras"
                }
                val databaseId = app.getString(R.string.firestore_database_id)
                val db = FirebaseFirestore.getInstance(databaseId)
                ExamViewModel(
                    repository = ExamFirestoreRepository(db),
                    aiService = ExamAiService(),
                    currentUserId = currentUserId,
                    displayName = displayName
                )
            }
        }
    )

    val voiceManager = remember(context) { VoiceAssistantManager(context) }
    DisposableEffect(voiceManager) {
        onDispose { voiceManager.destroy() }
    }

    val profileState by examViewModel.profileState.collectAsStateWithLifecycle()
    val attemptsState by examViewModel.attemptsState.collectAsStateWithLifecycle()
    val bookmarksState by examViewModel.bookmarksState.collectAsStateWithLifecycle()
    val selectedTab by examViewModel.selectedTab.collectAsStateWithLifecycle()
    val selectedTrack by examViewModel.selectedTrack.collectAsStateWithLifecycle()
    val selectedSubject by examViewModel.selectedSubject.collectAsStateWithLifecycle()
    val classLevelFilter by examViewModel.classLevelFilter.collectAsStateWithLifecycle()
    val dailyLimitMode by examViewModel.dailyLimitMode.collectAsStateWithLifecycle()
    val completedChapterKeys by examViewModel.completedChapterKeys.collectAsStateWithLifecycle()
    val weeklyPlans by examViewModel.weeklyPlans.collectAsStateWithLifecycle()
    val reminderSettings by examViewModel.reminderSettings.collectAsStateWithLifecycle()
    val activeInAppReminder by examViewModel.activeInAppReminder.collectAsStateWithLifecycle()
    val studyChapterSheet by examViewModel.studyChapterSheet.collectAsStateWithLifecycle()
    val activeVideoLesson by examViewModel.activeVideoLesson.collectAsStateWithLifecycle()
    val activeSession by examViewModel.activeSession.collectAsStateWithLifecycle()
    val reviewAttempt by examViewModel.reviewAttempt.collectAsStateWithLifecycle()
    val aiExamState by examViewModel.aiExamState.collectAsStateWithLifecycle()
    val robotSheetOpen by examViewModel.robotSheetOpen.collectAsStateWithLifecycle()
    val robotMessages by examViewModel.robotMessages.collectAsStateWithLifecycle()
    val isRobotResponding by examViewModel.isRobotResponding.collectAsStateWithLifecycle()
    val voiceSpeakEnabled by examViewModel.voiceSpeakEnabled.collectAsStateWithLifecycle()
    val toastMessage by examViewModel.toastMessage.collectAsStateWithLifecycle()
    val speakQueue by examViewModel.speakQueue.collectAsStateWithLifecycle()

    val isListening by voiceManager.isListening.collectAsStateWithLifecycle()
    val partialTranscript by voiceManager.partialTranscript.collectAsStateWithLifecycle()
    val isSpeaking by voiceManager.isSpeaking.collectAsStateWithLifecycle()
    val voiceError by voiceManager.voiceError.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(toastMessage) {
        val msg = toastMessage
        if (!msg.isNullOrBlank()) {
            snackbarHostState.showSnackbar(msg)
            examViewModel.clearToast()
        }
    }

    LaunchedEffect(speakQueue, voiceSpeakEnabled) {
        val toSpeak = speakQueue
        if (!toSpeak.isNullOrBlank()) {
            if (voiceSpeakEnabled) {
                voiceManager.speak(toSpeak)
            }
            examViewModel.consumeSpeakQueue()
        }
    }

    val profile = (profileState as? DataState.Success)?.data

    // Priority 1: Active Exam Runner
    val session = activeSession
    if (session != null) {
        ExamRunnerScreen(
            session = session,
            onSelectOption = { qIdx, optIdx -> examViewModel.selectOption(qIdx, optIdx) },
            onClearSelection = { qIdx -> examViewModel.clearSelection(qIdx) },
            onGoToQuestion = { idx -> examViewModel.goToQuestion(idx) },
            onSubmit = { examViewModel.submitActiveTest() },
            onExit = { examViewModel.exitActiveTest() }
        )
        return
    }

    // Priority 2: Concept Video Classroom
    val videoLesson = activeVideoLesson
    if (videoLesson != null) {
        ConceptVideoClassroomScreen(
            lesson = videoLesson,
            isSpeaking = isSpeaking,
            onSpeakSlide = { text -> voiceManager.speak(text) },
            onStopSpeaking = { voiceManager.stopSpeaking() },
            onStartChapterTest = { ch -> examViewModel.startCuratedChapterTest(ch) },
            onClose = { examViewModel.closeVideoLesson() }
        )
        return
    }

    // Priority 3: Post-Test Review Screen (Correct Answers, Explanations & Score)
    val review = reviewAttempt
    if (review != null) {
        TestReviewScreen(
            attempt = review,
            onClose = { examViewModel.closeReview() },
            onBookmarkQuestion = { qReview ->
                examViewModel.bookmarkQuestion(
                    track = ExamTrack.fromRaw(review.examTrack),
                    subject = review.subject,
                    chapterName = review.chapterName,
                    questionText = qReview.questionText,
                    options = qReview.options,
                    correctIndex = qReview.correctIndex.toInt(),
                    explanation = qReview.explanation,
                    pyqTag = qReview.pyqTag
                )
            },
            onAskRobot = { qText, expl, chapter ->
                examViewModel.askRobotAboutQuestion(qText, expl, chapter)
            },
            onSpeakText = { text -> voiceManager.speak(text) }
        )
    } else {
        if (selectedTab != AppTab.PREP) {
            BackHandler {
                examViewModel.selectTab(AppTab.PREP)
            }
        }

        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useRail = maxWidth >= 700.dp

            Scaffold(
                snackbarHost = { SnackbarHost(snackbarHostState) },
                contentWindowInsets = WindowInsets.safeDrawing,
                floatingActionButton = {
                    if (selectedTab != AppTab.ROBOT) {
                        FloatingActionButton(
                            onClick = { examViewModel.openRobotSheet() },
                            shape = CircleShape,
                            containerColor = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.testTag("fab_robot_tutor")
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.img_robot_tutor_avatar),
                                contentDescription = "Open RoboPulse AI Robot & Voice Commands",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(46.dp)
                                    .clip(CircleShape)
                                    .border(1.5.dp, MaterialTheme.colorScheme.onSecondary, CircleShape)
                            )
                        }
                    }
                },
                bottomBar = {
                    if (!useRail) {
                        NavigationBar(
                            windowInsets = WindowInsets.navigationBars
                        ) {
                            AppTab.entries.forEach { tab ->
                                val selected = tab == selectedTab
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { examViewModel.selectTab(tab) },
                                    icon = { TabIcon(tab, selected) },
                                    label = { Text(tab.label) },
                                    modifier = Modifier.testTag("nav_tab_${tab.name.lowercase()}")
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    if (useRail) {
                        NavigationRail(modifier = Modifier.fillMaxHeight()) {
                            AppTab.entries.forEach { tab ->
                                val selected = tab == selectedTab
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { examViewModel.selectTab(tab) },
                                    icon = { TabIcon(tab, selected) },
                                    label = { Text(tab.label) },
                                    modifier = Modifier.testTag("rail_tab_${tab.name.lowercase()}")
                                )
                            }
                        }
                    }

                    Box(modifier = Modifier.weight(1f)) {
                        when (selectedTab) {
                            AppTab.PREP -> PrepDashboardScreen(
                                displayName = displayName,
                                profile = profile,
                                selectedTrack = selectedTrack,
                                selectedSubject = selectedSubject,
                                classLevelFilter = classLevelFilter,
                                dailyLimitMode = dailyLimitMode,
                                completedChapterKeys = completedChapterKeys,
                                weeklyPlans = weeklyPlans,
                                reminderSettings = reminderSettings,
                                aiExamState = aiExamState,
                                onSelectTrack = { examViewModel.selectTrack(it) },
                                onSelectSubject = { examViewModel.selectSubject(it) },
                                onSelectClassLevelFilter = { examViewModel.selectClassLevelFilter(it) },
                                onToggleDailyLimit = { examViewModel.toggleDailyLimitMode(it) },
                                onStartCuratedChapter = { examViewModel.startCuratedChapterTest(it) },
                                onStudyChapter = { examViewModel.openChapterSyllabus(it) },
                                onWatchVideoChapter = { examViewModel.openChapterVideoLesson(it) },
                                onPrepareAiChapter = { ch ->
                                    examViewModel.generateAndStartAiExam(
                                        subject = ch.subject,
                                        chapterTitle = ch.title,
                                        isFullSyllabus = false
                                    )
                                },
                                onPrepareAiFullSyllabus = { subj ->
                                    examViewModel.generateAndStartAiExam(
                                        subject = subj,
                                        chapterTitle = "${selectedTrack.shortLabel} ${subj.label}",
                                        isFullSyllabus = true
                                    )
                                },
                                onStartWeeklyExam = { plan -> examViewModel.startWeeklyAutoExam(plan, useAiFreshPaper = false) },
                                onStartAiWeeklyExam = { plan -> examViewModel.startWeeklyAutoExam(plan, useAiFreshPaper = true) },
                                onUpdateReminderSchedule = { enabled, hour, minute, weekDay ->
                                    examViewModel.updateReminderSchedule(enabled, hour, minute, weekDay)
                                },
                                onTriggerPreviewReminder = { examViewModel.triggerPreviewReminder() },
                                onDismissAiError = { examViewModel.clearAiExamError() },
                                onOpenRobotVoice = { examViewModel.openRobotSheet() },
                                onSignOutClick = {
                                    voiceManager.stopListening()
                                    voiceManager.stopSpeaking()
                                    signOut(credentialManager, scope)
                                }
                            )

                            AppTab.HISTORY -> ScoresHistoryScreen(
                                profile = profile,
                                attemptsState = attemptsState,
                                onOpenAttemptReview = { examViewModel.openAttemptReview(it) }
                            )

                            AppTab.SAVED -> SavedBookmarksScreen(
                                bookmarksState = bookmarksState,
                                onDeleteBookmark = { examViewModel.deleteBookmark(it) },
                                onAskRobot = { qText, expl, chapter ->
                                    examViewModel.askRobotAboutQuestion(qText, expl, chapter)
                                }
                            )

                            AppTab.ROBOT -> RobotTutorView(
                                selectedTrack = selectedTrack,
                                messages = robotMessages,
                                isResponding = isRobotResponding,
                                isListening = isListening,
                                partialTranscript = partialTranscript,
                                isSpeaking = isSpeaking,
                                voiceSpeakEnabled = voiceSpeakEnabled,
                                voiceError = voiceError,
                                onStartVoice = {
                                    voiceManager.startListening { transcript ->
                                        examViewModel.handleVoiceTranscript(transcript)
                                    }
                                },
                                onStopVoice = { voiceManager.stopListening() },
                                onToggleVoiceSpeak = { enabled ->
                                    examViewModel.toggleVoiceSpeak(enabled)
                                    if (!enabled) voiceManager.stopSpeaking()
                                },
                                onStopSpeaking = { voiceManager.stopSpeaking() },
                                onSpeakMessage = { voiceManager.speak(it) },
                                onClearVoiceError = { voiceManager.clearError() },
                                onSendMessage = { examViewModel.sendMessageToRobot(it) },
                                onVoiceCommandSubmit = { examViewModel.handleVoiceTranscript(it) }
                            )
                        }
                    }
                }
            }
        }
    }

    // Quick-Access ModalBottomSheet for RoboPulse AI + Voice Commands
    if (robotSheetOpen) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { examViewModel.closeRobotSheet() },
            sheetState = sheetState,
            modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = 8.dp)
            ) {
                RobotTutorView(
                    selectedTrack = selectedTrack,
                    messages = robotMessages,
                    isResponding = isRobotResponding,
                    isListening = isListening,
                    partialTranscript = partialTranscript,
                    isSpeaking = isSpeaking,
                    voiceSpeakEnabled = voiceSpeakEnabled,
                    voiceError = voiceError,
                    onStartVoice = {
                        voiceManager.startListening { transcript ->
                            examViewModel.handleVoiceTranscript(transcript)
                        }
                    },
                    onStopVoice = { voiceManager.stopListening() },
                    onToggleVoiceSpeak = { enabled ->
                        examViewModel.toggleVoiceSpeak(enabled)
                        if (!enabled) voiceManager.stopSpeaking()
                    },
                    onStopSpeaking = { voiceManager.stopSpeaking() },
                    onSpeakMessage = { voiceManager.speak(it) },
                    onClearVoiceError = { voiceManager.clearError() },
                    onSendMessage = { examViewModel.sendMessageToRobot(it) },
                    onVoiceCommandSubmit = { examViewModel.handleVoiceTranscript(it) }
                )
            }
        }
    }

    // Chapter Syllabus Study ModalBottomSheet
    val studyChapter = studyChapterSheet
    if (studyChapter != null) {
        val studySheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { examViewModel.closeChapterSyllabus() },
            sheetState = studySheetState,
            modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars)
        ) {
            ChapterSyllabusStudyContent(
                chapter = studyChapter,
                track = selectedTrack,
                trackColor = trackAccentColor(selectedTrack),
                onWatchVideo = { examViewModel.openChapterVideoLesson(it) },
                onAskRobot = { examViewModel.askRobotToExplainChapter(it) },
                onStartTest = { examViewModel.startCuratedChapterTest(it) }
            )
        }
    }

    // Live In-App Study & Weekly Exam Reminder AlertDialog
    val reminderAlert = activeInAppReminder
    if (reminderAlert != null) {
        InAppReminderAlertDialog(
            alert = reminderAlert,
            onStartExam = { examViewModel.startExamFromReminder() },
            onSnooze = { examViewModel.snoozeReminder(10) },
            onDismiss = { examViewModel.dismissReminder() }
        )
    }
}

@Composable
private fun TabIcon(tab: AppTab, selected: Boolean) {
    val icon = when (tab) {
        AppTab.PREP -> if (selected) Icons.AutoMirrored.Rounded.MenuBook else Icons.AutoMirrored.Outlined.MenuBook
        AppTab.HISTORY -> if (selected) Icons.Rounded.History else Icons.Outlined.History
        AppTab.SAVED -> if (selected) Icons.Rounded.Bookmark else Icons.Outlined.BookmarkBorder
        AppTab.ROBOT -> if (selected) Icons.Rounded.SmartToy else Icons.Outlined.SmartToy
    }
    Icon(imageVector = icon, contentDescription = tab.label)
}
