package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.OndemandVideo
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.CuratedSyllabusRepository
import com.example.model.ChapterInfo
import com.example.model.ExamTrack
import com.example.model.Subject
import com.example.model.UserProfile
import com.example.model.WeekDayOption
import com.example.model.WeeklyExamPlan
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.Track11Color
import com.example.ui.theme.Track12Color
import com.example.ui.theme.TrackBoardColor
import com.example.ui.theme.TrackCetColor
import com.example.ui.theme.TrackJeeColor
import com.example.ui.theme.TrackNeetColor
import com.example.viewmodel.AiExamGenState
import com.example.viewmodel.ReminderSettingsState

fun trackAccentColor(track: ExamTrack): Color = when (track) {
    ExamTrack.BOARD_12 -> TrackBoardColor
    ExamTrack.CLASS_11 -> Track11Color
    ExamTrack.CLASS_12 -> Track12Color
    ExamTrack.NEET -> TrackNeetColor
    ExamTrack.JEE -> TrackJeeColor
    ExamTrack.CET -> TrackCetColor
}

@Composable
fun PrepDashboardScreen(
    displayName: String,
    profile: UserProfile?,
    selectedTrack: ExamTrack,
    selectedSubject: Subject,
    classLevelFilter: Int?,
    dailyLimitMode: Boolean,
    completedChapterKeys: Set<String>,
    weeklyPlans: List<WeeklyExamPlan>,
    reminderSettings: ReminderSettingsState,
    aiExamState: AiExamGenState,
    onSelectTrack: (ExamTrack) -> Unit,
    onSelectSubject: (Subject) -> Unit,
    onSelectClassLevelFilter: (Int?) -> Unit,
    onToggleDailyLimit: (Boolean) -> Unit,
    onStartCuratedChapter: (ChapterInfo) -> Unit,
    onStudyChapter: (ChapterInfo) -> Unit,
    onWatchVideoChapter: (ChapterInfo) -> Unit,
    onPrepareAiChapter: (ChapterInfo) -> Unit,
    onPrepareAiFullSyllabus: (Subject) -> Unit,
    onStartWeeklyExam: (WeeklyExamPlan) -> Unit,
    onStartAiWeeklyExam: (WeeklyExamPlan) -> Unit,
    onUpdateReminderSchedule: (Boolean, Int, Int, WeekDayOption) -> Unit,
    onTriggerPreviewReminder: () -> Unit,
    onDismissAiError: () -> Unit,
    onOpenRobotVoice: () -> Unit,
    onSignOutClick: () -> Unit
) {
    val trackColor = trackAccentColor(selectedTrack)
    val effectiveClassFilter = if (selectedTrack.classLevels.size > 1) classLevelFilter else null
    val chapters = CuratedSyllabusRepository.chaptersFor(
        track = selectedTrack,
        subject = selectedSubject,
        classFilter = effectiveClassFilter
    )
    var showScheduleDialog by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 720.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Top Greeting & Sign Out
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        modifier = Modifier.weight(1f),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        RankSparkLogoMark(
                            size = 46.dp,
                            modifier = Modifier.testTag("dashboard_brand_logo")
                        )
                        Column {
                            Text(
                                text = "RankSpark",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Text(
                                text = "Hi ${displayName.substringBefore(" ").ifBlank { "Student" }} • ${profile?.totalTestsCompleted ?: 0} tests • Best ${profile?.bestPercentage ?: 0}%",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "Created by Saravanan Raj",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            modifier = Modifier
                                .clip(CircleShape)
                                .clickable(onClick = onOpenRobotVoice)
                                .testTag("header_voice_button")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Mic,
                                    contentDescription = "Voice Command AI Robot",
                                    tint = MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = "Voice AI",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                            }
                        }
                        IconButton(
                            onClick = onSignOutClick,
                            modifier = Modifier.testTag("sign_out_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.Logout,
                                contentDescription = "Sign out",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Separated Exam Hub Selector (11th, 12th, 12th Board | NEET, JEE, CET)
            item {
                SeparatedExamHubSelector(
                    selectedTrack = selectedTrack,
                    onSelectTrack = onSelectTrack
                )
            }

            // Track Preparation Understanding & Strategy Guide
            item {
                TrackUnderstandingGuideCard(
                    track = selectedTrack,
                    trackColor = trackColor,
                    sampleChapter = chapters.firstOrNull(),
                    onWatchConceptVideo = onWatchVideoChapter
                )
            }

            // Hero AI Auto-Prepare Previous-Exam Syllabus Card
            item {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Image(
                            painter = painterResource(id = R.drawable.img_exam_hero_banner),
                            contentDescription = "Auto-Prepare Exam Banner",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.matchParentSize()
                        )
                        Box(
                            modifier = Modifier
                                .matchParentSize()
                                .background(
                                    Brush.horizontalGradient(
                                        colors = listOf(
                                            Color(0xEB0E142D),
                                            trackColor.copy(alpha = 0.88f)
                                        )
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = Color.White.copy(alpha = 0.16f)
                            ) {
                                Text(
                                    text = "${selectedTrack.shortLabel} • FULL PYQ SYLLABUS",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }

                            Text(
                                text = selectedTrack.tagline,
                                style = MaterialTheme.typography.titleLarge,
                                color = Color.White
                            )
                            Text(
                                text = "Auto-prepare ${selectedSubject.label} questions from previous-year ${selectedTrack.displayName} syllabi with instant answers & explanations.",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.9f)
                            )

                            when (aiExamState) {
                                is AiExamGenState.Loading -> {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clip(RoundedCornerShape(14.dp))
                                            .background(Color.White.copy(alpha = 0.14f))
                                            .padding(12.dp)
                                    ) {
                                        CircularProgressIndicator(
                                            color = Color.White,
                                            strokeWidth = 2.5.dp,
                                            modifier = Modifier.size(20.dp)
                                        )
                                        Text(
                                            text = aiExamState.label,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = Color.White
                                        )
                                    }
                                }

                                is AiExamGenState.Error -> {
                                    Surface(
                                        shape = RoundedCornerShape(14.dp),
                                        color = MaterialTheme.colorScheme.errorContainer
                                    ) {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(10.dp),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = aiExamState.message,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onErrorContainer,
                                                modifier = Modifier.weight(1f)
                                            )
                                            OutlinedButton(onClick = onDismissAiError) {
                                                Text("Dismiss")
                                            }
                                        }
                                    }
                                }

                                AiExamGenState.Idle -> {
                                    Button(
                                        onClick = { onPrepareAiFullSyllabus(selectedSubject) },
                                        shape = RoundedCornerShape(14.dp),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = Color.White,
                                            contentColor = Color(0xFF0E142D)
                                        ),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .testTag("auto_prepare_full_syllabus_button")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.AutoAwesome,
                                            contentDescription = null,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(Modifier.width(8.dp))
                                        Text(
                                            text = "Auto-Prepare ${selectedTrack.shortLabel} ${selectedSubject.label} Exam",
                                            style = MaterialTheme.typography.labelLarge
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Weekly Auto-Exam & In-App Study Reminder Card
            item {
                WeeklyExamAndReminderCard(
                    track = selectedTrack,
                    trackColor = trackColor,
                    weeklyPlans = weeklyPlans,
                    reminderSettings = reminderSettings,
                    isGeneratingAi = aiExamState is AiExamGenState.Loading,
                    onStartWeeklyExam = onStartWeeklyExam,
                    onStartAiWeeklyExam = onStartAiWeeklyExam,
                    onStudyChapter = onStudyChapter,
                    onToggleReminderEnabled = { enabled ->
                        onUpdateReminderSchedule(
                            enabled,
                            reminderSettings.hour,
                            reminderSettings.minute,
                            reminderSettings.weeklyExamDay
                        )
                    },
                    onOpenScheduleEditor = { showScheduleDialog = true },
                    onTriggerPreviewReminder = onTriggerPreviewReminder
                )
            }

            // One Limitation Card: 1-Attempt Exam Discipline Toggle
            item {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            modifier = Modifier.weight(1f),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Timer,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Column {
                                Text(
                                    text = "1-Attempt Exam Discipline",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = if (dailyLimitMode) {
                                        "One limitation active: 1 live attempt per curated chapter paper; answers unlock on submit."
                                    } else {
                                        "Unlimited re-attempts enabled for curated chapter papers."
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Switch(
                            checked = dailyLimitMode,
                            onCheckedChange = onToggleDailyLimit,
                            modifier = Modifier.testTag("one_limitation_switch")
                        )
                    }
                }
            }

            // Subject & Class Filter Row
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Chapter-Wise Syllabus & Study",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        selectedTrack.subjects().forEach { subject ->
                            FilterChip(
                                selected = subject == selectedSubject,
                                onClick = { onSelectSubject(subject) },
                                label = {
                                    Text(
                                        text = subject.label,
                                        style = MaterialTheme.typography.labelLarge
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                ),
                                modifier = Modifier.testTag("subject_chip_${subject.name.lowercase()}")
                            )
                        }
                    }

                    if (selectedTrack.classLevels.size > 1) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            listOf(null to "All (11th + 12th)", 11 to "Class 11", 12 to "Class 12")
                                .forEach { (level, label) ->
                                    FilterChip(
                                        selected = classLevelFilter == level,
                                        onClick = { onSelectClassLevelFilter(level) },
                                        label = { Text(label, style = MaterialTheme.typography.labelMedium) },
                                        modifier = Modifier.testTag("class_filter_${level ?: "all"}")
                                    )
                                }
                        }
                    }
                }
            }

            // Chapter Cards
            items(chapters, key = { it.id }) { chapter ->
                val isCompletedLocked = "${selectedTrack.name}::${chapter.title}" in completedChapterKeys
                ChapterCard(
                    chapter = chapter,
                    track = selectedTrack,
                    trackColor = trackColor,
                    isCompletedLocked = isCompletedLocked,
                    isGeneratingAi = aiExamState is AiExamGenState.Loading,
                    onStudySyllabus = { onStudyChapter(chapter) },
                    onWatchVideo = { onWatchVideoChapter(chapter) },
                    onStartCurated = { onStartCuratedChapter(chapter) },
                    onPrepareAi = { onPrepareAiChapter(chapter) }
                )
            }

            // Creator Attribution Footer
            item {
                CreatorCreditFooter()
            }
        }
    }

    if (showScheduleDialog) {
        ReminderScheduleDialog(
            currentSettings = reminderSettings,
            onDismiss = { showScheduleDialog = false },
            onSave = { enabled, hour, minute, weekDay ->
                showScheduleDialog = false
                onUpdateReminderSchedule(enabled, hour, minute, weekDay)
            }
        )
    }
}

@Composable
private fun ChapterCard(
    chapter: ChapterInfo,
    track: ExamTrack,
    trackColor: Color,
    isCompletedLocked: Boolean,
    isGeneratingAi: Boolean,
    onStudySyllabus: () -> Unit,
    onWatchVideo: () -> Unit,
    onStartCurated: () -> Unit,
    onPrepareAi: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("chapter_card_${chapter.id}")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = trackColor.copy(alpha = 0.12f)
                ) {
                    Text(
                        text = chapter.pyqWeightage,
                        style = MaterialTheme.typography.labelSmall,
                        color = trackColor,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }

                if (isCompletedLocked) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = "Attempted",
                            tint = SuccessGreen,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "Attempted",
                            style = MaterialTheme.typography.labelSmall,
                            color = SuccessGreen
                        )
                    }
                } else {
                    Text(
                        text = "${track.minutesPerPaper} min • ${track.markingRuleLabel()}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Text(
                text = chapter.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = chapter.syllabusSummary,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = onStudySyllabus,
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("study_chapter_${chapter.id}")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                        contentDescription = "Study syllabus notes",
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = "Syllabus",
                        style = MaterialTheme.typography.labelMedium
                    )
                }

                OutlinedButton(
                    onClick = onWatchVideo,
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("video_chapter_${chapter.id}")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.OndemandVideo,
                        contentDescription = "Watch concept video lesson",
                        tint = trackColor,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = "Video",
                        style = MaterialTheme.typography.labelMedium,
                        color = trackColor
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = onStartCurated,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isCompletedLocked) MaterialTheme.colorScheme.surfaceVariant else trackColor,
                        contentColor = if (isCompletedLocked) MaterialTheme.colorScheme.onSurfaceVariant else Color.White
                    ),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("start_chapter_${chapter.id}")
                ) {
                    Icon(
                        imageVector = if (isCompletedLocked) Icons.Rounded.Lock else Icons.Rounded.PlayArrow,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = if (isCompletedLocked) "Answers" else "Start Test",
                        style = MaterialTheme.typography.labelLarge
                    )
                }

                OutlinedButton(
                    onClick = onPrepareAi,
                    enabled = !isGeneratingAi,
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("ai_chapter_${chapter.id}")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Psychology,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = "AI PYQ",
                        style = MaterialTheme.typography.labelMedium
                    )
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null,
                        modifier = Modifier.size(13.dp)
                    )
                }
            }
        }
    }
}
