package com.example.ui.screens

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
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.SmartToy
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.model.BookmarkItem
import com.example.model.ExamTrack
import com.example.model.TestAttempt
import com.example.model.UserProfile
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.Track11Color
import com.example.ui.theme.Track12Color
import com.example.ui.theme.TrackBoardColor
import com.example.ui.theme.TrackCetColor
import com.example.ui.theme.TrackJeeColor
import com.example.ui.theme.TrackNeetColor
import com.example.viewmodel.DataState

@Composable
fun ScoresHistoryScreen(
    profile: UserProfile?,
    attemptsState: DataState<List<TestAttempt>>,
    onOpenAttemptReview: (TestAttempt) -> Unit
) {
    var selectedFilterTrack by remember { mutableStateOf<ExamTrack?>(null) }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 720.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    text = "Test Scores & Answer Keys",
                    style = MaterialTheme.typography.headlineSmall
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SummaryMetricCard(
                        title = "Tests Taken",
                        value = "${profile?.totalTestsCompleted ?: 0}",
                        modifier = Modifier.weight(1f)
                    )
                    SummaryMetricCard(
                        title = "Best Accuracy",
                        value = "${profile?.bestPercentage ?: 0}%",
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            item {
                TrackFilterBar(
                    selectedTrack = selectedFilterTrack,
                    onSelectTrack = { selectedFilterTrack = it },
                    tagPrefix = "scores_filter"
                )
            }

            when (attemptsState) {
                is DataState.Loading -> {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(32.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }
                }

                is DataState.Error -> {
                    item {
                        Surface(
                            color = MaterialTheme.colorScheme.errorContainer,
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = attemptsState.message,
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                    }
                }

                is DataState.Success -> {
                    val filtered = if (selectedFilterTrack == null) {
                        attemptsState.data
                    } else {
                        attemptsState.data.filter {
                            ExamTrack.fromRaw(it.examTrack) == selectedFilterTrack
                        }
                    }
                    if (filtered.isEmpty()) {
                        item {
                            val trackLabel = selectedFilterTrack?.displayName
                            EmptyStateCard(
                                icon = Icons.Rounded.EmojiEvents,
                                title = if (trackLabel != null) "No $trackLabel tests yet" else "No completed tests yet",
                                subtitle = if (trackLabel != null) {
                                    "Take any chapter or weekly exam in $trackLabel to see your separated scores and answer keys here."
                                } else {
                                    "Take any chapter-wise test or auto-prepare an AI exam to see your score, correct answers, and explanations here."
                                }
                            )
                        }
                    } else {
                        items(filtered, key = { it.id }) { attempt ->
                            AttemptHistoryCard(
                                attempt = attempt,
                                onClick = { onOpenAttemptReview(attempt) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TrackFilterBar(
    selectedTrack: ExamTrack?,
    onSelectTrack: (ExamTrack?) -> Unit,
    tagPrefix: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        FilterChip(
            selected = selectedTrack == null,
            onClick = { onSelectTrack(null) },
            label = { Text("All Exams") },
            modifier = Modifier.testTag("${tagPrefix}_all")
        )
        (ExamTrack.schoolBoardTracks + ExamTrack.competitiveEntranceTracks).forEach { track ->
            FilterChip(
                selected = selectedTrack == track,
                onClick = { onSelectTrack(track) },
                label = { Text(track.displayName) },
                modifier = Modifier.testTag("${tagPrefix}_${track.name.lowercase()}")
            )
        }
    }
}

@Composable
private fun SummaryMetricCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
private fun AttemptHistoryCard(
    attempt: TestAttempt,
    onClick: () -> Unit
) {
    val track = ExamTrack.fromRaw(attempt.examTrack)
    val trackColor = when (track) {
        ExamTrack.BOARD_12 -> TrackBoardColor
        ExamTrack.CLASS_11 -> Track11Color
        ExamTrack.CLASS_12 -> Track12Color
        ExamTrack.NEET -> TrackNeetColor
        ExamTrack.JEE -> TrackJeeColor
        ExamTrack.CET -> TrackCetColor
    }

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .testTag("attempt_card_${attempt.id}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = trackColor.copy(alpha = 0.14f)
                    ) {
                        Text(
                            text = track.shortLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = trackColor,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    Text(
                        text = attempt.subject,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    if (attempt.aiGenerated) {
                        Icon(
                            imageVector = Icons.Rounded.AutoAwesome,
                            contentDescription = "AI prepared exam",
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(15.dp)
                        )
                    }
                }

                Text(
                    text = attempt.chapterName,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Text(
                    text = "Score ${attempt.score}/${attempt.maxScore} • ${attempt.correctCount}✓ ${attempt.wrongCount}✗",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "${attempt.accuracyPercent}%",
                    style = MaterialTheme.typography.titleLarge,
                    color = if (attempt.accuracyPercent >= 60) SuccessGreen else MaterialTheme.colorScheme.tertiary
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Text(
                        text = "Review",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(14.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun SavedBookmarksScreen(
    bookmarksState: DataState<List<BookmarkItem>>,
    onDeleteBookmark: (String) -> Unit,
    onAskRobot: (questionText: String, explanation: String, chapterName: String) -> Unit
) {
    var selectedFilterTrack by remember { mutableStateOf<ExamTrack?>(null) }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 720.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    text = "Saved Revision Cards",
                    style = MaterialTheme.typography.headlineSmall
                )
            }

            item {
                TrackFilterBar(
                    selectedTrack = selectedFilterTrack,
                    onSelectTrack = { selectedFilterTrack = it },
                    tagPrefix = "saved_filter"
                )
            }

            when (bookmarksState) {
                is DataState.Loading -> {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(32.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }
                }

                is DataState.Error -> {
                    item {
                        Surface(
                            color = MaterialTheme.colorScheme.errorContainer,
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = bookmarksState.message,
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                    }
                }

                is DataState.Success -> {
                    val filtered = if (selectedFilterTrack == null) {
                        bookmarksState.data
                    } else {
                        bookmarksState.data.filter {
                            ExamTrack.fromRaw(it.examTrack) == selectedFilterTrack
                        }
                    }
                    if (filtered.isEmpty()) {
                        item {
                            val trackLabel = selectedFilterTrack?.displayName
                            EmptyStateCard(
                                icon = Icons.Rounded.BookmarkBorder,
                                title = if (trackLabel != null) "No saved $trackLabel cards yet" else "No saved questions yet",
                                subtitle = "Bookmark tricky questions after any test to revise their answers and explanations anytime."
                            )
                        }
                    } else {
                        items(filtered, key = { it.id }) { item ->
                            BookmarkCard(
                                item = item,
                                onDelete = { onDeleteBookmark(item.id) },
                                onAskRobot = {
                                    onAskRobot(item.questionText, item.explanation, item.chapterName)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun BookmarkCard(
    item: BookmarkItem,
    onDelete: () -> Unit,
    onAskRobot: () -> Unit
) {
    val correctOpt = item.options.getOrNull(item.correctIndex.toInt()).orEmpty()
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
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
                Text(
                    text = "${item.examTrack} • ${item.subject} • ${item.chapterName}",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.weight(1f)
                )
                IconButton(
                    onClick = onDelete,
                    modifier = Modifier.testTag("delete_bookmark_${item.id}")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.DeleteOutline,
                        contentDescription = "Remove bookmark",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }

            Text(
                text = item.questionText,
                style = MaterialTheme.typography.titleSmall
            )

            if (correctOpt.isNotBlank()) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFFD1FAE5)
                ) {
                    Text(
                        text = "Answer: $correctOpt",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF065F46),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(10.dp)
                    )
                }
            }

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f)
            ) {
                Row(
                    modifier = Modifier.padding(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Lightbulb,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = item.explanation,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }

            OutlinedButton(
                onClick = onAskRobot,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Rounded.SmartToy, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text("Ask RoboPulse")
            }
        }
    }
}

@Composable
private fun EmptyStateCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String
) {
    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(44.dp)
            )
            Text(text = title, style = MaterialTheme.typography.titleMedium)
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
