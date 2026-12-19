package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.AccentTone
import com.example.data.QuizData
import com.example.data.QuizDefinition
import com.example.data.UserProgress
import com.example.ui.components.AccentPill
import com.example.ui.components.SegmentedProgressBar
import com.example.ui.components.TerminalCard
import com.example.ui.components.brightColor
import com.example.ui.components.containerColor
import com.example.ui.components.primaryColor
import com.example.ui.theme.BearRed
import com.example.ui.theme.BearRedBright
import com.example.ui.theme.BearRedContainer
import com.example.ui.theme.BorderNavy
import com.example.ui.theme.BullGreen
import com.example.ui.theme.BullGreenBright
import com.example.ui.theme.BullGreenContainer
import com.example.ui.theme.CoolSlateText
import com.example.ui.theme.DeepObsidian
import com.example.ui.theme.IceWhite
import com.example.ui.theme.MutedSlateText
import com.example.ui.theme.SlateElevated
import com.example.ui.theme.SlateSurface
import com.example.ui.theme.TradeBlue
import com.example.ui.theme.TradeBlueBright
import com.example.ui.viewmodel.QuizSessionState

@Composable
fun QuizScreen(
    progress: UserProgress,
    session: QuizSessionState,
    onStartQuiz: (String) -> Unit,
    onSelectAnswer: (Int) -> Unit,
    onNextQuestion: () -> Unit,
    onCloseQuiz: () -> Unit,
    modifier: Modifier = Modifier
) {
    val activeQuiz = session.activeQuiz
    if (activeQuiz != null) {
        BackHandler(onBack = onCloseQuiz)
        if (session.isFinished) {
            QuizResultsView(
                quiz = activeQuiz,
                session = session,
                onRetry = { onStartQuiz(activeQuiz.id) },
                onDone = onCloseQuiz,
                modifier = modifier
            )
        } else {
            QuizPlayerView(
                quiz = activeQuiz,
                session = session,
                onSelectAnswer = onSelectAnswer,
                onNext = onNextQuestion,
                onBack = onCloseQuiz,
                modifier = modifier
            )
        }
    } else {
        QuizHubView(
            progress = progress,
            onStartQuiz = onStartQuiz,
            modifier = modifier
        )
    }
}

@Composable
private fun QuizHubView(
    progress: UserProgress,
    onStartQuiz: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val completedCount = progress.bestQuizScores.size
    val totalCount = QuizData.quizzes.size
    val totalPoints = progress.bestQuizScores.values.sum()
    val maxPossiblePoints = QuizData.quizzes.sumOf { it.questions.size }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(DeepObsidian),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                AccentPill(text = "ÉVALUATION INTERACTIVE", tone = AccentTone.BLUE)
                Text(
                    text = "Quiz de Connaissances",
                    style = MaterialTheme.typography.headlineLarge,
                    color = IceWhite
                )
                Text(
                    text = "40 questions corrigées avec explications pour valider chaque étape, XAUUSD, MetaTrader 5 et Free Chart.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = CoolSlateText
                )
            }
        }

        item {
            TerminalCard(borderColor = TradeBlue.copy(alpha = 0.55f)) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(54.dp)
                            .clip(CircleShape)
                            .background(AccentTone.GREEN.containerColor()),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.EmojiEvents,
                            contentDescription = null,
                            tint = BullGreenBright,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Score cumulé", style = MaterialTheme.typography.titleMedium, color = IceWhite)
                            Text(
                                text = "$totalPoints / $maxPossiblePoints",
                                style = MaterialTheme.typography.labelLarge,
                                color = BullGreenBright
                            )
                        }
                        SegmentedProgressBar(
                            progress = if (maxPossiblePoints > 0) totalPoints.toFloat() / maxPossiblePoints else 0f,
                            color = BullGreen,
                            heightDp = 7
                        )
                        Text(
                            text = "$completedCount quiz tentés sur $totalCount",
                            style = MaterialTheme.typography.labelSmall,
                            color = MutedSlateText
                        )
                    }
                }
            }
        }

        items(QuizData.quizzes, key = { it.id }) { quiz ->
            val best = progress.bestQuizScores[quiz.id]
            val passed = best != null && best >= 4
            TerminalCard(
                modifier = Modifier
                    .clickable { onStartQuiz(quiz.id) }
                    .testTag("quiz_card_${quiz.id}"),
                borderColor = if (passed) BullGreen.copy(alpha = 0.6f) else quiz.tone.primaryColor().copy(alpha = 0.45f)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(46.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(quiz.tone.containerColor()),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (passed) Icons.Default.CheckCircle else Icons.Default.Quiz,
                            contentDescription = null,
                            tint = if (passed) BullGreenBright else quiz.tone.brightColor()
                        )
                    }
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = quiz.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = IceWhite
                            )
                            AccentPill(text = quiz.badge, tone = quiz.tone)
                        }
                        Text(
                            text = quiz.subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MutedSlateText
                        )
                        Text(
                            text = if (best != null) "Meilleur score : $best / ${quiz.questions.size}" else "${quiz.questions.size} questions • Non commencé",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (passed) BullGreenBright else TradeBlueBright
                        )
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Démarrer ${quiz.title}",
                        tint = quiz.tone.brightColor()
                    )
                }
            }
        }

        item { Spacer(modifier = Modifier.height(14.dp)) }
    }
}

@Composable
private fun QuizPlayerView(
    quiz: QuizDefinition,
    session: QuizSessionState,
    onSelectAnswer: (Int) -> Unit,
    onNext: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val question = quiz.questions[session.currentQuestionIndex]
    val answered = session.selectedOptionIndex != null
    val isCorrect = session.selectedOptionIndex == question.correctIndex

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(DeepObsidian)
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier.testTag("quiz_back_button")
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Quitter le quiz", tint = IceWhite)
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(quiz.title, style = MaterialTheme.typography.titleMedium, color = IceWhite)
                Text(
                    text = "Question ${session.currentQuestionIndex + 1} sur ${quiz.questions.size}",
                    style = MaterialTheme.typography.labelSmall,
                    color = TradeBlueBright
                )
            }
            AccentPill(text = "${session.score} pts", tone = AccentTone.GREEN)
            Spacer(modifier = Modifier.width(8.dp))
        }

        SegmentedProgressBar(
            progress = (session.currentQuestionIndex + 1f) / quiz.questions.size,
            color = quiz.tone.primaryColor(),
            heightDp = 6,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                TerminalCard(borderColor = quiz.tone.primaryColor().copy(alpha = 0.55f)) {
                    Text(
                        text = question.question,
                        style = MaterialTheme.typography.headlineSmall,
                        color = IceWhite,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }

            items(question.options.size) { idx ->
                val optionText = question.options[idx]
                val isSelected = session.selectedOptionIndex == idx
                val isRightOption = idx == question.correctIndex

                val bgColor = when {
                    !answered -> SlateSurface
                    isRightOption -> BullGreenContainer
                    isSelected -> BearRedContainer
                    else -> SlateSurface.copy(alpha = 0.6f)
                }
                val borderColor = when {
                    !answered -> BorderNavy
                    isRightOption -> BullGreen
                    isSelected -> BearRed
                    else -> BorderNavy.copy(alpha = 0.4f)
                }
                val letter = ('A' + idx).toString()

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(enabled = !answered) { onSelectAnswer(idx) }
                        .testTag("quiz_option_$idx"),
                    color = bgColor,
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.4.dp, borderColor)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(32.dp)
                                .clip(CircleShape)
                                .background(
                                    when {
                                        !answered -> SlateElevated
                                        isRightOption -> BullGreen
                                        isSelected -> BearRed
                                        else -> SlateElevated
                                    }
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = letter,
                                style = MaterialTheme.typography.labelLarge,
                                color = if (answered && (isRightOption || isSelected)) DeepObsidian else IceWhite
                            )
                        }
                        Text(
                            text = optionText,
                            style = MaterialTheme.typography.bodyLarge,
                            color = IceWhite,
                            modifier = Modifier.weight(1f)
                        )
                        if (answered && isRightOption) {
                            Icon(Icons.Default.CheckCircle, contentDescription = "Bonne réponse", tint = BullGreenBright)
                        } else if (answered && isSelected) {
                            Icon(Icons.Default.Cancel, contentDescription = "Mauvaise réponse", tint = BearRedBright)
                        }
                    }
                }
            }

            item {
                AnimatedVisibility(visible = answered) {
                    Surface(
                        color = if (isCorrect) BullGreenContainer else BearRedContainer,
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, if (isCorrect) BullGreen else BearRed),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = if (isCorrect) "Exact ! Bonne analyse" else "Pas tout à fait",
                                style = MaterialTheme.typography.titleMedium,
                                color = if (isCorrect) BullGreenBright else BearRedBright,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = question.explanation,
                                style = MaterialTheme.typography.bodyMedium,
                                color = IceWhite
                            )
                        }
                    }
                }
            }
        }

        if (answered) {
            Button(
                onClick = onNext,
                colors = ButtonDefaults.buttonColors(containerColor = TradeBlue),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .height(52.dp)
                    .testTag("quiz_next_button")
            ) {
                Text(
                    text = if (session.currentQuestionIndex < quiz.questions.lastIndex) "Question suivante" else "Voir mon résultat",
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}

@Composable
private fun QuizResultsView(
    quiz: QuizDefinition,
    session: QuizSessionState,
    onRetry: () -> Unit,
    onDone: () -> Unit,
    modifier: Modifier = Modifier
) {
    val total = quiz.questions.size
    val score = session.score
    val ratio = score.toFloat() / total.coerceAtLeast(1)
    val gaugeColor = when {
        ratio >= 0.8f -> BullGreen
        ratio >= 0.6f -> TradeBlue
        else -> BearRed
    }
    val verdict = when {
        ratio >= 0.8f -> "Excellent niveau ! Vous maîtrisez ce module."
        ratio >= 0.6f -> "Bon résultat ! Relisez les points manqués pour viser 100 %."
        else -> "Continuez l'entraînement : relisez la fiche de l'étape puis retentez."
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(DeepObsidian),
        contentPadding = PaddingValues(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(12.dp))
            Box(
                modifier = Modifier.size(160.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.size(160.dp)) {
                    drawArc(
                        color = BorderNavy,
                        startAngle = 0f,
                        sweepAngle = 360f,
                        useCenter = false,
                        style = Stroke(width = 16f, cap = StrokeCap.Round)
                    )
                    drawArc(
                        color = gaugeColor,
                        startAngle = -90f,
                        sweepAngle = 360f * ratio,
                        useCenter = false,
                        style = Stroke(width = 16f, cap = StrokeCap.Round)
                    )
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "$score / $total",
                        style = MaterialTheme.typography.displayLarge,
                        color = gaugeColor
                    )
                    Text(
                        text = "${(ratio * 100).toInt()} %",
                        style = MaterialTheme.typography.labelLarge,
                        color = IceWhite
                    )
                }
            }
        }

        item {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(quiz.title, style = MaterialTheme.typography.headlineMedium, color = IceWhite, textAlign = TextAlign.Center)
                Text(verdict, style = MaterialTheme.typography.bodyMedium, color = CoolSlateText, textAlign = TextAlign.Center)
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onRetry,
                    border = BorderStroke(1.dp, TradeBlue),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                        .testTag("quiz_retry_button")
                ) {
                    Icon(Icons.Default.Refresh, contentDescription = null, tint = TradeBlueBright, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Recommencer", color = TradeBlueBright)
                }
                Button(
                    onClick = onDone,
                    colors = ButtonDefaults.buttonColors(containerColor = BullGreen, contentColor = DeepObsidian),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                        .testTag("quiz_done_button")
                ) {
                    Text("Terminer", style = MaterialTheme.typography.labelLarge)
                }
            }
        }

        item {
            Text(
                text = "Bilan des réponses",
                style = MaterialTheme.typography.titleLarge,
                color = IceWhite,
                modifier = Modifier.fillMaxWidth()
            )
        }

        items(quiz.questions.indices.toList()) { idx ->
            val q = quiz.questions[idx]
            val userAns = session.answers[idx]
            val ok = userAns == q.correctIndex
            TerminalCard(borderColor = if (ok) BullGreen.copy(alpha = 0.5f) else BearRed.copy(alpha = 0.5f)) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(
                            imageVector = if (ok) Icons.Default.CheckCircle else Icons.Default.Cancel,
                            contentDescription = null,
                            tint = if (ok) BullGreenBright else BearRedBright,
                            modifier = Modifier.size(18.dp)
                        )
                        Text("Question ${idx + 1}", style = MaterialTheme.typography.labelLarge, color = if (ok) BullGreenBright else BearRedBright)
                    }
                    Text(q.question, style = MaterialTheme.typography.bodyMedium, color = IceWhite)
                    Text("Réponse : ${q.options[q.correctIndex]}", style = MaterialTheme.typography.labelSmall, color = BullGreenBright)
                    Text(q.explanation, style = MaterialTheme.typography.bodySmall, color = MutedSlateText)
                }
            }
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}
