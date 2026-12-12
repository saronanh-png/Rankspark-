package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.OndemandVideo
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material.icons.rounded.SkipPrevious
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.CuratedSyllabusRepository
import com.example.model.ChapterInfo
import com.example.model.ChapterVideoLesson
import com.example.model.ExamTrack
import kotlinx.coroutines.delay

@Composable
fun TrackUnderstandingGuideCard(
    track: ExamTrack,
    trackColor: Color,
    sampleChapter: ChapterInfo?,
    onWatchConceptVideo: (ChapterInfo) -> Unit
) {
    val guide = remember(track) { CuratedSyllabusRepository.prepGuideFor(track) }
    var expanded by remember(track) { mutableStateOf(true) }

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("prep_guide_card_${track.name.lowercase()}")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .clickable { expanded = !expanded },
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = trackColor.copy(alpha = 0.14f)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.School,
                            contentDescription = "Preparation guide",
                            tint = trackColor,
                            modifier = Modifier
                                .padding(8.dp)
                                .size(20.dp)
                        )
                    }
                    Column {
                        Text(
                            text = "How to Prepare: ${track.displayName}",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Syllabus pattern, scoring strategy & video lecture",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Icon(
                    imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = if (expanded) "Collapse guide" else "Expand guide",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            AnimatedVisibility(visible = expanded) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = guide.overview,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = trackColor.copy(alpha = 0.08f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "Syllabus Split: ${guide.syllabusSplit}",
                                style = MaterialTheme.typography.labelMedium,
                                color = trackColor
                            )
                            Text(
                                text = "Exam Strategy: ${guide.examStrategy}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Scoring Target: ${guide.scoreTargetTip}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    if (sampleChapter != null) {
                        Button(
                            onClick = { onWatchConceptVideo(sampleChapter) },
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = trackColor,
                                contentColor = Color.White
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("guide_watch_video_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.OndemandVideo,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = "Open ${track.shortLabel} Concept Video Classroom",
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ConceptVideoClassroomScreen(
    lesson: ChapterVideoLesson,
    isSpeaking: Boolean,
    onSpeakSlide: (String) -> Unit,
    onStopSpeaking: () -> Unit,
    onStartChapterTest: (ChapterInfo) -> Unit,
    onClose: () -> Unit
) {
    BackHandler(onBack = {
        onStopSpeaking()
        onClose()
    })

    val context = LocalContext.current
    val trackColor = trackAccentColor(lesson.track)
    var slideIndex by remember(lesson) { mutableIntStateOf(0) }
    var isPlaying by remember(lesson) { mutableStateOf(true) }
    var autoNarrate by remember(lesson) { mutableStateOf(true) }
    val currentSlide = lesson.slides.getOrElse(slideIndex) { lesson.slides.first() }

    LaunchedEffect(slideIndex, autoNarrate) {
        if (autoNarrate) {
            val narration = buildString {
                append(currentSlide.title)
                append(". ")
                append(currentSlide.keyPoints.joinToString(". "))
                append(". Tip: ")
                append(currentSlide.examTip)
            }
            onSpeakSlide(narration)
        }
    }

    LaunchedEffect(isPlaying, slideIndex, lesson.slides.size) {
        if (isPlaying) {
            delay(10_000L)
            if (slideIndex < lesson.slides.lastIndex) {
                slideIndex += 1
            } else {
                isPlaying = false
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0A0F24))
            .windowInsetsPadding(WindowInsets.safeDrawing),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 760.dp)
                .fillMaxSize()
        ) {
            // Top Classroom Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = {
                            onStopSpeaking()
                            onClose()
                        },
                        modifier = Modifier.testTag("video_close_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Close video classroom",
                            tint = Color.White
                        )
                    }
                    Column {
                        Text(
                            text = "${lesson.track.displayName} • Video Classroom",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color(0xFF22D3EE)
                        )
                        Text(
                            text = lesson.chapter.title,
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.White,
                            maxLines = 1
                        )
                    }
                }

                IconButton(
                    onClick = {
                        autoNarrate = !autoNarrate
                        if (!autoNarrate) onStopSpeaking()
                    },
                    modifier = Modifier.testTag("video_voice_toggle")
                ) {
                    Icon(
                        imageVector = if (autoNarrate) Icons.AutoMirrored.Rounded.VolumeUp else Icons.AutoMirrored.Rounded.VolumeOff,
                        contentDescription = if (autoNarrate) "Mute lesson voice" else "Enable lesson voice",
                        tint = if (autoNarrate) Color(0xFF22D3EE) else Color(0xFF94A3B8)
                    )
                }
            }

            // Segmented Video Progress Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                lesson.slides.indices.forEach { idx ->
                    LinearProgressIndicator(
                        progress = {
                            when {
                                idx < slideIndex -> 1f
                                idx == slideIndex -> 1f
                                else -> 0.25f
                            }
                        },
                        color = if (idx <= slideIndex) Color(0xFF22D3EE) else Color(0xFF334155),
                        trackColor = Color(0xFF1E293B),
                        modifier = Modifier
                            .weight(1f)
                            .height(4.dp)
                            .clip(RoundedCornerShape(50))
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            // Main Animated Visual Blackboard Content
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AnimatedContent(
                    targetState = slideIndex,
                    label = "lesson_slide"
                ) { targetIdx ->
                    val slide = lesson.slides[targetIdx]
                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        color = Color(0xFF121A3A),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(
                                width = 1.dp,
                                brush = Brush.linearGradient(
                                    colors = listOf(Color(0xFF22D3EE).copy(alpha = 0.6f), trackColor)
                                ),
                                shape = RoundedCornerShape(24.dp)
                            )
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = Color(0xFF22D3EE).copy(alpha = 0.16f)
                                ) {
                                    Text(
                                        text = slide.sceneLabel,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color(0xFF67E8F9),
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                                if (isSpeaking) {
                                    Text(
                                        text = "Narrating...",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color(0xFFFBBF24)
                                    )
                                }
                            }

                            Text(
                                text = slide.title,
                                style = MaterialTheme.typography.titleLarge,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )

                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = Color(0xFF1E293B),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.AutoAwesome,
                                        contentDescription = null,
                                        tint = Color(0xFF22D3EE),
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Text(
                                        text = slide.formulaHighlight,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = Color(0xFFA5F3FC),
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }

                            slide.keyPoints.forEachIndexed { pIdx, pt ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(22.dp)
                                            .clip(CircleShape)
                                            .background(trackColor),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = "${pIdx + 1}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = Color.White
                                        )
                                    }
                                    Text(
                                        text = pt,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = Color(0xFFE2E8F0),
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }

                            HorizontalDivider(color = Color.White.copy(alpha = 0.12f))

                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Lightbulb,
                                    contentDescription = null,
                                    tint = Color(0xFFFBBF24),
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = slide.examTip,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFFFDE68A)
                                )
                            }
                        }
                    }
                }

                // Video Player Controls Dock
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = Color(0xFF151E3F),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = { if (slideIndex > 0) slideIndex -= 1 },
                            enabled = slideIndex > 0,
                            modifier = Modifier.testTag("video_prev_slide")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.SkipPrevious,
                                contentDescription = "Previous scene",
                                tint = if (slideIndex > 0) Color.White else Color(0xFF475569)
                            )
                        }

                        Surface(
                            shape = CircleShape,
                            color = Color(0xFF22D3EE),
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .clickable { isPlaying = !isPlaying }
                                .testTag("video_play_pause_button")
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = if (isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                                    contentDescription = if (isPlaying) "Pause lesson" else "Play lesson",
                                    tint = Color(0xFF0A0F24)
                                )
                            }
                        }

                        IconButton(
                            onClick = { if (slideIndex < lesson.slides.lastIndex) slideIndex += 1 },
                            enabled = slideIndex < lesson.slides.lastIndex,
                            modifier = Modifier.testTag("video_next_slide")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.SkipNext,
                                contentDescription = "Next scene",
                                tint = if (slideIndex < lesson.slides.lastIndex) Color.White else Color(0xFF475569)
                            )
                        }
                    }
                }

                // External Real Video Lectures Link (YouTube Chapter + Track Search)
                OutlinedButton(
                    onClick = {
                        onStopSpeaking()
                        val url = "https://www.youtube.com/results?search_query=${Uri.encode(lesson.youtubeSearchQuery)}"
                        try {
                            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                        } catch (_: Exception) {
                        }
                    },
                    shape = RoundedCornerShape(14.dp),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("watch_youtube_lectures_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.OndemandVideo,
                        contentDescription = null,
                        tint = Color(0xFF22D3EE),
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = "Watch Full Video Lectures (${lesson.track.shortLabel} YouTube)",
                        color = Color.White,
                        style = MaterialTheme.typography.labelLarge
                    )
                    Spacer(Modifier.width(6.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                        contentDescription = null,
                        tint = Color(0xFF94A3B8),
                        modifier = Modifier.size(15.dp)
                    )
                }

                Button(
                    onClick = {
                        onStopSpeaking()
                        onClose()
                        onStartChapterTest(lesson.chapter)
                    },
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = trackColor,
                        contentColor = Color.White
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("video_start_test_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.PlayArrow,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text("Take ${lesson.chapter.title} Test Now")
                }

                Spacer(Modifier.height(16.dp))
            }
        }
    }
}
