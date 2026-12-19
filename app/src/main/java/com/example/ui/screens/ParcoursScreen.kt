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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.AccentTone
import com.example.data.QuizData
import com.example.data.StepsContent
import com.example.data.TradingStep
import com.example.data.UserProgress
import com.example.ui.components.AccentPill
import com.example.ui.components.InfographicPreviewDialog
import com.example.ui.components.SectionHeader
import com.example.ui.components.SegmentedProgressBar
import com.example.ui.components.TerminalCard
import com.example.ui.components.brightColor
import com.example.ui.components.containerColor
import com.example.ui.components.primaryColor
import com.example.ui.theme.BearRed
import com.example.ui.theme.BorderNavy
import com.example.ui.theme.BullGreen
import com.example.ui.theme.BullGreenBright
import com.example.ui.theme.CoolSlateText
import com.example.ui.theme.DeepObsidian
import com.example.ui.theme.IceWhite
import com.example.ui.theme.MutedSlateText
import com.example.ui.theme.NightNavy
import com.example.ui.theme.SlateElevated
import com.example.ui.theme.SlateSurface
import com.example.ui.theme.TradeBlue
import com.example.ui.theme.TradeBlueBright

@Composable
fun ParcoursScreen(
    progress: UserProgress,
    onStepClick: (Int) -> Unit,
    onOpenCharts: () -> Unit,
    onOpenQuizHub: () -> Unit,
    onOpenStrategies: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showInfographicDialog by remember { mutableStateOf(false) }

    val totalSteps = StepsContent.steps.size
    val validatedSteps = StepsContent.steps.count { step ->
        step.validationChecks.indices.all { idx ->
            "step_${step.number}_c_${idx}" in progress.checkedCriteriaKeys
        }
    }
    val completedQuizzes = progress.bestQuizScores.size
    val totalQuizzes = QuizData.quizzes.size
    val globalProgress = ((validatedSteps.toFloat() / totalSteps) * 0.6f) +
        ((completedQuizzes.toFloat() / totalQuizzes) * 0.4f)

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(DeepObsidian),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Hero Header mode sombre bleu/vert/rouge avec illustration
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(22.dp))
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_trading_foundations_1797686803989),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.matchParentSize()
                )
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    DeepObsidian.copy(alpha = 0.72f),
                                    NightNavy.copy(alpha = 0.88f),
                                    DeepObsidian.copy(alpha = 0.96f)
                                )
                            )
                        )
                )
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            AccentPill(text = "PARCOURS • XAUUSD", tone = AccentTone.BLUE)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Golden pip Scalper",
                                style = MaterialTheme.typography.displayLarge,
                                color = IceWhite
                            )
                            Text(
                                text = "Les 6 étapes complètes du trading, de débutant à expert sur l'or.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = CoolSlateText
                            )
                        }
                    }

                    // Barre de progression globale
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        color = SlateSurface.copy(alpha = 0.9f),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, BorderNavy)
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Maîtrise globale",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = IceWhite
                                )
                                Text(
                                    text = "${(globalProgress * 100).toInt()} %",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = BullGreenBright
                                )
                            }
                            SegmentedProgressBar(progress = globalProgress, color = BullGreen, heightDp = 8)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                StatMiniBadge("Étapes", "$validatedSteps/$totalSteps", AccentTone.BLUE)
                                StatMiniBadge("Quiz réussis", "$completedQuizzes/$totalQuizzes", AccentTone.GREEN)
                                StatMiniBadge("Série réelle", "${progress.disciplinedTradesCount}/30", AccentTone.RED)
                            }
                        }
                    }

                    // Actions rapides
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = onOpenCharts,
                            colors = ButtonDefaults.buttonColors(containerColor = TradeBlue),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("hero_charts_button")
                        ) {
                            Icon(Icons.Default.ShowChart, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Graphiques", style = MaterialTheme.typography.labelLarge, maxLines = 1)
                        }
                        Button(
                            onClick = onOpenQuizHub,
                            colors = ButtonDefaults.buttonColors(containerColor = BullGreen, contentColor = DeepObsidian),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("hero_quiz_button")
                        ) {
                            Icon(Icons.Default.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Lancer un quiz", style = MaterialTheme.typography.labelLarge, maxLines = 1)
                        }
                    }
                }
            }
        }

        // Accès rapide Stratégies SMC & SND
        item {
            TerminalCard(
                modifier = Modifier
                    .clickable(onClick = onOpenStrategies)
                    .testTag("open_strategies_card"),
                borderColor = BullGreen.copy(alpha = 0.55f)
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
                            .size(48.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(AccentTone.BLUE.containerColor()),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.ShowChart,
                            contentDescription = null,
                            tint = BullGreenBright,
                            modifier = Modifier.size(26.dp)
                        )
                    }
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "OB, FVG, Liq, AMD & SND",
                                style = MaterialTheme.typography.titleMedium,
                                color = IceWhite
                            )
                            AccentPill(text = "ILLUSTRÉ", tone = AccentTone.GREEN)
                        }
                        Text(
                            text = "6 Order Blocks, 4 FVG, Fibo/OTE, 5 Liquidités, AMD/PO3 & 4 bases SND illustrés.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MutedSlateText,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Ouvrir SMC et SND",
                        tint = BullGreenBright
                    )
                }
            }
        }

        // Carte d'aperçu de l'infographie originale fournie par l'utilisateur
        item {
            TerminalCard(
                modifier = Modifier
                    .clickable { showInfographicDialog = true }
                    .testTag("open_infographic_card"),
                borderColor = TradeBlue.copy(alpha = 0.45f)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.infographie_6_etapes),
                        contentDescription = "Aperçu de l'infographie Les 6 Étapes",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(width = 64.dp, height = 82.dp)
                            .clip(RoundedCornerShape(10.dp))
                    )
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Icon(
                                imageVector = Icons.Default.Image,
                                contentDescription = null,
                                tint = TradeBlueBright,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "Infographie de référence",
                                style = MaterialTheme.typography.titleMedium,
                                color = IceWhite
                            )
                        }
                        Text(
                            text = "Touchez pour afficher le schéma complet « Les 6 Étapes » en plein écran avec zoom.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MutedSlateText,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Ouvrir l'infographie",
                        tint = TradeBlueBright
                    )
                }
            }
        }

        item {
            SectionHeader(
                title = "Les 6 Étapes du Parcours",
                subtitle = "Chaque étape inclut des explications détaillées, cas XAUUSD et validation",
                accent = AccentTone.BLUE
            )
        }

        items(StepsContent.steps, key = { it.number }) { step ->
            val checkedCount = step.validationChecks.indices.count { idx ->
                "step_${step.number}_c_${idx}" in progress.checkedCriteriaKeys
            }
            val quizBest = progress.bestQuizScores[step.quizId]
            RoadmapStepCard(
                step = step,
                checkedCount = checkedCount,
                totalChecks = step.validationChecks.size,
                quizBest = quizBest,
                onClick = { onStepClick(step.number) }
            )
        }

        item { Spacer(modifier = Modifier.height(12.dp)) }
    }

    if (showInfographicDialog) {
        InfographicPreviewDialog(onDismiss = { showInfographicDialog = false })
    }
}

@Composable
private fun StatMiniBadge(
    label: String,
    value: String,
    tone: AccentTone
) {
    Column(horizontalAlignment = Alignment.Start) {
        Text(text = label, style = MaterialTheme.typography.labelSmall, color = MutedSlateText)
        Text(
            text = value,
            style = MaterialTheme.typography.labelLarge,
            color = tone.brightColor(),
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun RoadmapStepCard(
    step: TradingStep,
    checkedCount: Int,
    totalChecks: Int,
    quizBest: Int?,
    onClick: () -> Unit
) {
    val isValidated = checkedCount == totalChecks
    val accentColor = if (isValidated) BullGreen else step.tone.primaryColor()
    val progressFraction = if (totalChecks > 0) checkedCount.toFloat() / totalChecks else 0f

    TerminalCard(
        modifier = Modifier
            .clickable(onClick = onClick)
            .testTag("step_card_${step.number}"),
        borderColor = accentColor.copy(alpha = 0.5f)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(step.tone.containerColor()),
                    contentAlignment = Alignment.Center
                ) {
                    if (isValidated) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = "Étape validée",
                            tint = BullGreenBright,
                            modifier = Modifier.size(26.dp)
                        )
                    } else {
                        Text(
                            text = step.number.toString(),
                            style = MaterialTheme.typography.headlineSmall,
                            color = step.tone.brightColor(),
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = step.title,
                        style = MaterialTheme.typography.titleLarge,
                        color = IceWhite
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.CalendarMonth,
                            contentDescription = null,
                            tint = step.tone.brightColor(),
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = step.period,
                            style = MaterialTheme.typography.labelMedium,
                            color = step.tone.brightColor()
                        )
                        if (quizBest != null) {
                            AccentPill(
                                text = "Quiz $quizBest/5",
                                tone = if (quizBest >= 4) AccentTone.GREEN else AccentTone.BLUE
                            )
                        }
                    }
                }

                Icon(
                    imageVector = Icons.Default.PlayArrow,
                    contentDescription = "Ouvrir l'étape ${step.number}",
                    tint = accentColor
                )
            }

            Text(
                text = step.imageSummary,
                style = MaterialTheme.typography.bodyMedium,
                color = CoolSlateText
            )

            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = SlateElevated,
                shape = RoundedCornerShape(10.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = if (isValidated) BullGreenBright else BearRed.copy(alpha = 0.85f),
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = "Validation : ${step.validationCriterion}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MutedSlateText,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                SegmentedProgressBar(
                    progress = progressFraction,
                    color = accentColor,
                    heightDp = 6,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = "$checkedCount/$totalChecks",
                    style = MaterialTheme.typography.labelSmall,
                    color = if (isValidated) BullGreenBright else MutedSlateText
                )
            }
        }
    }
}
