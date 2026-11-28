package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.TopicWithProgress
import com.example.data.curriculum.CurriculumCatalog
import com.example.data.curriculum.SeniorLevel
import com.example.data.curriculum.SubjectInfo
import com.example.ui.components.TopicListCard
import com.example.ui.components.subjectIcon

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubjectDetailScreen(
    subject: SubjectInfo,
    allSubjectTopics: List<TopicWithProgress>,
    initialSeniorLevel: SeniorLevel?,
    onBack: () -> Unit,
    onOpenTopic: (String) -> Unit,
    onToggleBookmark: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedLevel by rememberSaveable(subject.id) {
        mutableStateOf(initialSeniorLevel ?: SeniorLevel.S1)
    }

    val filteredTopics = allSubjectTopics.filter { it.topic.seniorLevel == selectedLevel }
    val groupedByTerm = filteredTopics.groupBy { it.topic.term }.toSortedMap()

    val completedTotal = allSubjectTopics.count { it.isCompleted }
    val totalCount = allSubjectTopics.size.coerceAtLeast(1)
    val masteryFraction = completedTotal.toFloat() / totalCount

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = subject.name,
                            style = MaterialTheme.typography.titleLarge
                        )
                        Text(
                            text = subject.compulsoryStatus,
                            style = MaterialTheme.typography.labelSmall,
                            color = subject.accentColor
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("subject_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Navigate back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            SubjectHeaderCard(
                subject = subject,
                completedTopics = completedTotal,
                totalTopics = allSubjectTopics.size,
                masteryFraction = masteryFraction,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )

            val selectedTabIndex = SeniorLevel.entries.indexOf(selectedLevel)
            PrimaryTabRow(
                selectedTabIndex = selectedTabIndex,
                containerColor = MaterialTheme.colorScheme.background
            ) {
                SeniorLevel.entries.forEach { level ->
                    Tab(
                        selected = selectedLevel == level,
                        onClick = { selectedLevel = level },
                        modifier = Modifier.testTag("subject_tab_${level.shortLabel.lowercase()}"),
                        text = {
                            Text(
                                text = level.label,
                                style = MaterialTheme.typography.titleSmall
                            )
                        }
                    )
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                groupedByTerm.forEach { (term, topicsInTerm) ->
                    item(key = "term_header_$term") {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 4.dp)
                        ) {
                            Text(
                                text = "Term $term • ${selectedLevel.label}",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "${topicsInTerm.count { it.isCompleted }}/${topicsInTerm.size} done",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    items(topicsInTerm, key = { it.topic.id }) { item ->
                        TopicListCard(
                            item = item,
                            showSubjectBadge = false,
                            onOpenTopic = { onOpenTopic(item.topic.id) },
                            onToggleBookmark = { onToggleBookmark(item.topic.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SubjectHeaderCard(
    subject: SubjectInfo,
    completedTopics: Int,
    totalTopics: Int,
    masteryFraction: Float,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(subject.accentColor.copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = subjectIcon(subject.iconType),
                        contentDescription = subject.name,
                        tint = subject.accentColor,
                        modifier = Modifier.size(26.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = subject.description,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            LinearProgressIndicator(
                progress = { masteryFraction },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(7.dp)
                    .clip(CircleShape),
                color = subject.accentColor,
                trackColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                strokeCap = StrokeCap.Round
            )

            Spacer(modifier = Modifier.height(6.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "S1–S4 Syllabus Coverage",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "$completedTopics of $totalTopics topics mastered",
                    style = MaterialTheme.typography.labelSmall,
                    color = subject.accentColor
                )
            }
        }
    }
}
