package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.QuizAnswerRecord
import com.example.ui.QuizSessionState
import com.example.ui.theme.ErrorContainerLight
import com.example.ui.theme.ErrorCrimson
import com.example.ui.theme.SuccessContainer
import com.example.ui.theme.SuccessEmerald

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(
    quizState: QuizSessionState,
    onSelectOption: (Int) -> Unit,
    onCheckAnswer: () -> Unit,
    onNextQuestion: () -> Unit,
    onRetakeQuiz: () -> Unit,
    onBackToTopic: () -> Unit,
    modifier: Modifier = Modifier
) {
    val topic = quizState.topic
    val subject = quizState.subject

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = if (quizState.isFinished) "Quiz Results" else "End-of-Topic Quiz",
                            style = MaterialTheme.typography.titleMedium
                        )
                        if (topic != null && subject != null) {
                            Text(
                                text = "${subject.shortName} • ${topic.seniorLevel.shortLabel} • ${topic.title}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1
                            )
                        }
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBackToTopic,
                        modifier = Modifier.testTag("quiz_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Exit quiz"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        },
        bottomBar = {
            if (!quizState.isFinished && quizState.currentQuestion != null) {
                Surface(
                    tonalElevation = 3.dp,
                    shadowElevation = 6.dp,
                    color = MaterialTheme.colorScheme.surfaceContainerLowest
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .navigationBarsPadding()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        if (!quizState.isAnswerChecked) {
                            Button(
                                onClick = onCheckAnswer,
                                enabled = quizState.selectedOptionIndex != null,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .widthIn(max = 560.dp)
                                    .height(52.dp)
                                    .testTag("quiz_check_button"),
                                shape = MaterialTheme.shapes.medium
                            ) {
                                Text(
                                    text = "Check Answer",
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                        } else {
                            val isLast = quizState.currentQuestionIndex + 1 >= quizState.totalQuestions
                            Button(
                                onClick = onNextQuestion,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .widthIn(max = 560.dp)
                                    .height(52.dp)
                                    .testTag("quiz_next_button"),
                                shape = MaterialTheme.shapes.medium
                            ) {
                                Text(
                                    text = if (isLast) "Finish & View Results" else "Next Question",
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            if (quizState.isFinished) {
                QuizResultsContent(
                    quizState = quizState,
                    onRetakeQuiz = onRetakeQuiz,
                    onBackToTopic = onBackToTopic,
                    modifier = Modifier.widthIn(max = 720.dp)
                )
            } else {
                val question = quizState.currentQuestion
                if (question != null) {
                    ActiveQuestionContent(
                        quizState = quizState,
                        onSelectOption = onSelectOption,
                        modifier = Modifier.widthIn(max = 720.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun ActiveQuestionContent(
    quizState: QuizSessionState,
    onSelectOption: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val question = quizState.currentQuestion ?: return
    val progress = if (quizState.totalQuestions > 0) {
        (quizState.currentQuestionIndex + 1).toFloat() / quizState.totalQuestions
    } else 0f
    val listState = rememberLazyListState()

    LaunchedEffect(quizState.currentQuestionIndex) {
        listState.scrollToItem(0)
    }

    LazyColumn(
        state = listState,
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Question ${quizState.currentQuestionIndex + 1} of ${quizState.totalQuestions}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Score: ${quizState.score}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }

                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(CircleShape),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                    strokeCap = StrokeCap.Round
                )
            }
        }

        if (question.scenario.isNotBlank()) {
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("quiz_scenario_card"),
                    shape = MaterialTheme.shapes.medium,
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.35f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.Assignment,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "UCE Competency Scenario",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = question.scenario,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
            }
        }

        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Text(
                    text = question.question,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(18.dp)
                )
            }
        }

        val letters = listOf("A", "B", "C", "D")
        itemsIndexed(question.options) { index, optionText ->
            val isSelected = quizState.selectedOptionIndex == index
            val isCorrectOption = index == question.correctIndex
            val checked = quizState.isAnswerChecked

            val containerColor = when {
                checked && isCorrectOption -> SuccessContainer
                checked && isSelected && !isCorrectOption -> ErrorContainerLight
                isSelected -> MaterialTheme.colorScheme.primaryContainer
                else -> MaterialTheme.colorScheme.surfaceContainerLowest
            }

            val borderColor = when {
                checked && isCorrectOption -> SuccessEmerald
                checked && isSelected && !isCorrectOption -> ErrorCrimson
                isSelected -> MaterialTheme.colorScheme.primary
                else -> MaterialTheme.colorScheme.outlineVariant
            }

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("quiz_option_$index")
                    .clickable(enabled = !checked) { onSelectOption(index) },
                shape = MaterialTheme.shapes.medium,
                color = containerColor,
                border = BorderStroke(if (isSelected || (checked && isCorrectOption)) 2.dp else 1.dp, borderColor)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(
                                when {
                                    checked && isCorrectOption -> SuccessEmerald
                                    checked && isSelected && !isCorrectOption -> ErrorCrimson
                                    isSelected -> MaterialTheme.colorScheme.primary
                                    else -> MaterialTheme.colorScheme.surfaceContainerHigh
                                }
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = letters.getOrElse(index) { "${index + 1}" },
                            style = MaterialTheme.typography.labelMedium,
                            color = if (isSelected || (checked && isCorrectOption)) {
                                MaterialTheme.colorScheme.onPrimary
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            }
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Text(
                        text = optionText,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f)
                    )

                    if (checked && isCorrectOption) {
                        Icon(
                            imageVector = Icons.Filled.CheckCircle,
                            contentDescription = "Correct option",
                            tint = SuccessEmerald
                        )
                    } else if (checked && isSelected && !isCorrectOption) {
                        Icon(
                            imageVector = Icons.Filled.Cancel,
                            contentDescription = "Incorrect option",
                            tint = ErrorCrimson
                        )
                    }
                }
            }
        }

        if (quizState.isAnswerChecked) {
            val userWasCorrect = quizState.selectedOptionIndex == question.correctIndex
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("quiz_explanation_card"),
                    shape = MaterialTheme.shapes.medium,
                    color = if (userWasCorrect) SuccessContainer else ErrorContainerLight,
                    border = BorderStroke(
                        1.dp,
                        if (userWasCorrect) SuccessEmerald else ErrorCrimson
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = if (userWasCorrect) "Correct Answer!" else "Review Explanation",
                            style = MaterialTheme.typography.titleSmall,
                            color = if (userWasCorrect) SuccessEmerald else ErrorCrimson
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = question.explanation,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun QuizResultsContent(
    quizState: QuizSessionState,
    onRetakeQuiz: () -> Unit,
    onBackToTopic: () -> Unit,
    modifier: Modifier = Modifier
) {
    val verdictTitle = when {
        quizState.percentage >= 80 -> "Outstanding Mastery!"
        quizState.passed -> "Good Progress!"
        else -> "Keep Revising!"
    }
    val verdictDesc = when {
        quizState.percentage >= 80 -> "You demonstrated strong NCDC competency on this topic."
        quizState.passed -> "You passed this topic quiz. Review any missed notes to reach distinction."
        else -> "Revisit the topic summary sections and Uganda examples, then retake the quiz."
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_quiz_trophy),
                        contentDescription = "Quiz results badge",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(120.dp)
                            .clip(RoundedCornerShape(20.dp))
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = verdictTitle,
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "${quizState.score} / ${quizState.totalQuestions} (${quizState.percentage}%)",
                        style = MaterialTheme.typography.displaySmall,
                        color = if (quizState.passed) SuccessEmerald else MaterialTheme.colorScheme.secondary
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = verdictDesc,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedButton(
                            onClick = onRetakeQuiz,
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("retake_quiz_button"),
                            shape = MaterialTheme.shapes.medium
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Refresh,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Retake")
                        }
                        Button(
                            onClick = onBackToTopic,
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("back_to_topic_button"),
                            shape = MaterialTheme.shapes.medium,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary
                            )
                        ) {
                            Text(stringResource(R.string.back_to_topic), maxLines = 1)
                        }
                    }
                }
            }
        }

        item {
            Text(
                text = "Question Review",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        itemsIndexed(quizState.answers) { index, record ->
            AnswerReviewCard(index = index + 1, record = record)
        }
    }
}

@Composable
private fun AnswerReviewCard(
    index: Int,
    record: QuizAnswerRecord
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        border = BorderStroke(
            1.dp,
            if (record.isCorrect) SuccessEmerald.copy(alpha = 0.5f) else ErrorCrimson.copy(alpha = 0.5f)
        )
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Question $index",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = if (record.isCorrect) "Correct" else "Incorrect",
                    style = MaterialTheme.typography.labelSmall,
                    color = if (record.isCorrect) SuccessEmerald else ErrorCrimson
                )
            }
            if (record.question.scenario.isNotBlank()) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = record.question.scenario,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = record.question.question,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Your answer: ${record.question.options.getOrElse(record.selectedIndex) { "" }}",
                style = MaterialTheme.typography.bodySmall,
                color = if (record.isCorrect) SuccessEmerald else ErrorCrimson
            )
            if (!record.isCorrect) {
                Text(
                    text = "Correct answer: ${record.question.options.getOrElse(record.question.correctIndex) { "" }}",
                    style = MaterialTheme.typography.bodySmall,
                    color = SuccessEmerald
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = record.question.explanation,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
