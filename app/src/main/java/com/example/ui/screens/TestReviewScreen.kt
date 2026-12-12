package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.BookmarkAdd
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.RemoveCircleOutline
import androidx.compose.material.icons.rounded.SmartToy
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material3.FilterChip
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.AttemptQuestionReview
import com.example.model.ExamTrack
import com.example.model.TestAttempt
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.ErrorRedContainer
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenContainer

private enum class ReviewFilter(val label: String) {
    ALL("All"),
    WRONG("Wrong"),
    SKIPPED("Skipped"),
    CORRECT("Correct")
}

@Composable
fun TestReviewScreen(
    attempt: TestAttempt,
    onClose: () -> Unit,
    onBookmarkQuestion: (AttemptQuestionReview) -> Unit,
    onAskRobot: (questionText: String, explanation: String, chapterName: String) -> Unit,
    onSpeakText: (String) -> Unit
) {
    BackHandler(onBack = onClose)

    val track = ExamTrack.fromRaw(attempt.examTrack)
    val mins = attempt.durationSeconds / 60
    val secs = attempt.durationSeconds % 60
    val timeFormatted = "${mins}m ${secs}s"
    var activeFilter by remember { mutableStateOf(ReviewFilter.ALL) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .windowInsetsPadding(WindowInsets.safeDrawing),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 720.dp)
                .fillMaxSize()
        ) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onClose,
                    modifier = Modifier.testTag("review_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Back to dashboard"
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Score & Answer Key",
                        style = MaterialTheme.typography.titleLarge
                    )
                    Text(
                        text = "${track.displayName} • ${attempt.subject} • ${attempt.chapterName}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1
                    )
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Score Breakdown Hero Card
                item {
                    Card(
                        shape = RoundedCornerShape(24.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    Brush.linearGradient(
                                        colors = listOf(
                                            Color(0xFF1E1B4B),
                                            Color(0xFF283593),
                                            Color(0xFF00798C)
                                        )
                                    )
                                )
                                .padding(20.dp)
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text(
                                            text = "YOUR SCORE",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = Color(0xFFA5F3FC)
                                        )
                                        Text(
                                            text = "${attempt.score} / ${attempt.maxScore}",
                                            style = MaterialTheme.typography.displaySmall,
                                            color = Color.White,
                                            modifier = Modifier.testTag("review_score_text")
                                        )
                                    }

                                    Surface(
                                        shape = RoundedCornerShape(18.dp),
                                        color = Color.White.copy(alpha = 0.16f)
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally
                                        ) {
                                            Text(
                                                text = "${attempt.accuracyPercent}%",
                                                style = MaterialTheme.typography.headlineSmall,
                                                color = Color(0xFFFBBF24)
                                            )
                                            Text(
                                                text = "Accuracy",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = Color.White
                                            )
                                        }
                                    }
                                }

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    StatPill(
                                        label = "Correct",
                                        value = "${attempt.correctCount}",
                                        bg = Color(0x3310B981),
                                        fg = Color(0xFF6EE7B7),
                                        modifier = Modifier.weight(1f)
                                    )
                                    StatPill(
                                        label = "Wrong",
                                        value = "${attempt.wrongCount}",
                                        bg = Color(0x33EF4444),
                                        fg = Color(0xFFFCA5A5),
                                        modifier = Modifier.weight(1f)
                                    )
                                    StatPill(
                                        label = "Skipped",
                                        value = "${attempt.skippedCount}",
                                        bg = Color(0x26FFFFFF),
                                        fg = Color.White,
                                        modifier = Modifier.weight(1f)
                                    )
                                    StatPill(
                                        label = "Time",
                                        value = timeFormatted,
                                        bg = Color(0x26FFFFFF),
                                        fg = Color.White,
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }
                        }
                    }
                }

                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "Verified Answers & Step-by-Step Solutions (${attempt.questions.size})",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            ReviewFilter.entries.forEach { filter ->
                                FilterChip(
                                    selected = filter == activeFilter,
                                    onClick = { activeFilter = filter },
                                    label = { Text(filter.label) },
                                    modifier = Modifier.testTag("review_filter_${filter.name.lowercase()}")
                                )
                            }
                        }
                    }
                }

                val indexedFiltered = attempt.questions.mapIndexed { idx, q -> idx to q }.filter { (_, q) ->
                    val sel = q.selectedIndex.toInt()
                    val cor = q.correctIndex.toInt()
                    when (activeFilter) {
                        ReviewFilter.ALL -> true
                        ReviewFilter.WRONG -> sel >= 0 && sel != cor
                        ReviewFilter.SKIPPED -> sel < 0
                        ReviewFilter.CORRECT -> sel == cor
                    }
                }

                itemsIndexed(indexedFiltered) { _, (origIdx, q) ->
                    QuestionReviewCard(
                        index = origIdx,
                        review = q,
                        chapterName = attempt.chapterName,
                        onBookmark = { onBookmarkQuestion(q) },
                        onSpeakAnswer = {
                            val ansLetter = ('A' + q.correctIndex.toInt())
                            val ansText = q.options.getOrElse(q.correctIndex.toInt()) { "" }
                            onSpeakText("Question ${origIdx + 1}. Correct answer is option $ansLetter: $ansText. Explanation: ${q.explanation}")
                        },
                        onAskRobot = {
                            onAskRobot(q.questionText, q.explanation, attempt.chapterName)
                        }
                    )
                }

                item {
                    Button(
                        onClick = onClose,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("review_done_button")
                    ) {
                        Text("Back to Exam Prep")
                    }
                    Spacer(Modifier.height(24.dp))
                }
            }
        }
    }
}

@Composable
private fun StatPill(
    label: String,
    value: String,
    bg: Color,
    fg: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = bg,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(vertical = 8.dp, horizontal = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = value, style = MaterialTheme.typography.labelLarge, color = fg)
            Text(text = label, style = MaterialTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.8f))
        }
    }
}

@Composable
private fun QuestionReviewCard(
    index: Int,
    review: AttemptQuestionReview,
    chapterName: String,
    onBookmark: () -> Unit,
    onSpeakAnswer: () -> Unit,
    onAskRobot: () -> Unit
) {
    val selected = review.selectedIndex.toInt()
    val correct = review.correctIndex.toInt()
    val isCorrect = selected == correct
    val isSkipped = selected < 0
    val correctLetter = ('A' + correct)
    val correctOptionText = review.options.getOrElse(correct) { "" }

    val statusColor = when {
        isCorrect -> SuccessGreen
        isSkipped -> MaterialTheme.colorScheme.onSurfaceVariant
        else -> ErrorRed
    }
    val statusLabel = when {
        isCorrect -> "Correct"
        isSkipped -> "Skipped"
        else -> "Incorrect"
    }
    val statusIcon = when {
        isCorrect -> Icons.Rounded.CheckCircle
        isSkipped -> Icons.Rounded.RemoveCircleOutline
        else -> Icons.Rounded.Cancel
    }

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = statusIcon,
                        contentDescription = statusLabel,
                        tint = statusColor,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = "Q${index + 1} • $statusLabel",
                        style = MaterialTheme.typography.labelLarge,
                        color = statusColor
                    )
                    if (review.pyqTag.isNotBlank()) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = MaterialTheme.colorScheme.tertiaryContainer
                        ) {
                            Text(
                                text = review.pyqTag,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                    }
                }

                IconButton(
                    onClick = onBookmark,
                    modifier = Modifier.testTag("bookmark_review_q_$index")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.BookmarkAdd,
                        contentDescription = "Save question to bookmarks",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Text(
                text = review.questionText,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface
            )

            // Options with Correct / Wrong highlight
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                review.options.forEachIndexed { optIdx, text ->
                    val isRightOpt = optIdx == correct
                    val isWrongChosen = optIdx == selected && !isCorrect
                    val bgColor = when {
                        isRightOpt -> SuccessGreenContainer.copy(alpha = 0.7f)
                        isWrongChosen -> ErrorRedContainer.copy(alpha = 0.7f)
                        else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
                    }
                    val borderColor = when {
                        isRightOpt -> SuccessGreen
                        isWrongChosen -> ErrorRed
                        else -> Color.Transparent
                    }
                    val textColor = when {
                        isRightOpt -> Color(0xFF065F46)
                        isWrongChosen -> Color(0xFF991B1B)
                        else -> MaterialTheme.colorScheme.onSurface
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(bgColor)
                            .border(
                                width = if (borderColor != Color.Transparent) 1.5.dp else 0.dp,
                                color = borderColor,
                                shape = RoundedCornerShape(12.dp)
                            )
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${'A' + optIdx}. $text",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = if (isRightOpt || isWrongChosen) FontWeight.SemiBold else FontWeight.Normal,
                            color = textColor,
                            modifier = Modifier.weight(1f)
                        )
                        if (isRightOpt) {
                            Text(
                                text = "Correct",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFF065F46)
                            )
                        } else if (isWrongChosen) {
                            Text(
                                text = "Your Pick",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFF991B1B)
                            )
                        }
                    }
                }
            }

            // Explicit Verified Answer Summary Callout
            if (correctOptionText.isNotBlank()) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = SuccessGreenContainer.copy(alpha = 0.85f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Verified Answer: $correctLetter. $correctOptionText",
                            style = MaterialTheme.typography.labelLarge,
                            color = Color(0xFF065F46),
                            fontWeight = FontWeight.Bold
                        )
                        if (!isCorrect && !isSkipped) {
                            val chosenLetter = ('A' + selected)
                            val chosenText = review.options.getOrElse(selected) { "" }
                            Text(
                                text = "Your Pick: $chosenLetter. $chosenText",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFF991B1B)
                            )
                        }
                    }
                }
            }

            // Explanation Callout with Listen Button
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Lightbulb,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(20.dp)
                    )
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Step-by-Step Explanation",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                            IconButton(
                                onClick = onSpeakAnswer,
                                modifier = Modifier
                                    .size(32.dp)
                                    .testTag("speak_review_q_$index")
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                                    contentDescription = "Listen to answer and explanation",
                                    tint = MaterialTheme.colorScheme.secondary,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                        Text(
                            text = review.explanation,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
            }

            OutlinedButton(
                onClick = onAskRobot,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("ask_robot_review_$index")
            ) {
                Icon(
                    imageVector = Icons.Rounded.SmartToy,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text("Ask RoboPulse about $chapterName")
            }
        }
    }
}
