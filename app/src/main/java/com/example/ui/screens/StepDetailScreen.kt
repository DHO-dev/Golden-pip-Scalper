package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckBox
import androidx.compose.material.icons.filled.CheckBoxOutlineBlank
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.ShowChart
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.AccentTone
import com.example.data.LessonSection
import com.example.data.StepsContent
import com.example.data.UserProgress
import com.example.ui.components.AccentPill
import com.example.ui.components.SectionHeader
import com.example.ui.components.SegmentedProgressBar
import com.example.ui.components.StepMiniDiagram
import com.example.ui.components.TerminalCard
import com.example.ui.components.brightColor
import com.example.ui.components.containerColor
import com.example.ui.components.primaryColor
import com.example.ui.theme.BearRed
import com.example.ui.theme.BearRedBright
import com.example.ui.theme.BorderNavy
import com.example.ui.theme.BullGreen
import com.example.ui.theme.BullGreenBright
import com.example.ui.theme.CoolSlateText
import com.example.ui.theme.DeepObsidian
import com.example.ui.theme.IceWhite
import com.example.ui.theme.MutedSlateText
import com.example.ui.theme.SlateElevated
import com.example.ui.theme.TradeBlue
import com.example.ui.theme.TradeBlueBright

@Composable
fun StepDetailScreen(
    stepNumber: Int,
    progress: UserProgress,
    onBack: () -> Unit,
    onToggleCriterion: (Int, Int) -> Unit,
    onDisciplinedTradesChange: (Int) -> Unit,
    onLaunchQuiz: (String) -> Unit,
    onOpenCharts: () -> Unit,
    onOpenStrategies: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)

    val step = StepsContent.steps.find { it.number == stepNumber } ?: StepsContent.steps.first()
    val checkedCount = step.validationChecks.indices.count { idx ->
        "step_${step.number}_c_${idx}" in progress.checkedCriteriaKeys
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(DeepObsidian)
    ) {
        // Barre supérieure compacte
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier.testTag("step_detail_back_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Retour au parcours",
                    tint = IceWhite
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Étape ${step.number} • ${step.period}",
                    style = MaterialTheme.typography.labelMedium,
                    color = step.tone.brightColor()
                )
                Text(
                    text = step.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = IceWhite
                )
            }
            AccentPill(
                text = "$checkedCount/${step.validationChecks.size}",
                tone = if (checkedCount == step.validationChecks.size) AccentTone.GREEN else step.tone
            )
            Spacer(modifier = Modifier.width(8.dp))
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Schéma visuel + résumé
            item {
                TerminalCard(borderColor = step.tone.primaryColor().copy(alpha = 0.5f)) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        StepMiniDiagram(type = step.diagramType)
                        Text(
                            text = step.imageSummary,
                            style = MaterialTheme.typography.bodyMedium,
                            color = CoolSlateText
                        )
                    }
                }
            }

            // Modules explicatifs détaillés
            items(step.sections, key = { it.id }) { section ->
                LessonSectionCard(section)
            }

            // Compteur interactif 30 trades consécutifs (Étape 5)
            if (step.number == 5) {
                item {
                    Discipline30TradesCard(
                        count = progress.disciplinedTradesCount,
                        onUpdate = onDisciplinedTradesChange
                    )
                }
            }

            // Encadré spécial XAUUSD
            item {
                TerminalCard(
                    borderColor = BullGreen.copy(alpha = 0.55f),
                    backgroundColor = AccentTone.GREEN.containerColor().copy(alpha = 0.55f)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.ShowChart,
                                contentDescription = null,
                                tint = BullGreenBright,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = step.xauApplicationTitle,
                                style = MaterialTheme.typography.titleMedium,
                                color = BullGreenBright,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        step.xauApplicationPoints.forEach { point ->
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("•", color = BullGreenBright, fontWeight = FontWeight.Bold)
                                Text(point, style = MaterialTheme.typography.bodyMedium, color = IceWhite)
                            }
                        }
                    }
                }
            }

            // Critère de validation interactif
            item {
                SectionHeader(
                    title = "Critère de validation",
                    subtitle = step.validationCriterion,
                    accent = AccentTone.GREEN
                )
            }

            item {
                TerminalCard(borderColor = BorderNavy) {
                    Column(modifier = Modifier.padding(vertical = 6.dp)) {
                        step.validationChecks.forEachIndexed { idx, label ->
                            val isChecked = "step_${step.number}_c_${idx}" in progress.checkedCriteriaKeys
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onToggleCriterion(step.number, idx) }
                                    .padding(horizontal = 12.dp, vertical = 12.dp)
                                    .testTag("criterion_check_${step.number}_$idx"),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = if (isChecked) Icons.Default.CheckBox else Icons.Default.CheckBoxOutlineBlank,
                                    contentDescription = if (isChecked) "Validé" else "À valider",
                                    tint = if (isChecked) BullGreenBright else MutedSlateText,
                                    modifier = Modifier.size(24.dp)
                                )
                                Text(
                                    text = label,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = if (isChecked) BullGreenBright else IceWhite,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }

            // Boutons d'action fin de leçon
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (step.number == 2) {
                        OutlinedButton(
                            onClick = onOpenCharts,
                            border = BorderStroke(1.dp, TradeBlue),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                        ) {
                            Icon(Icons.Default.ShowChart, contentDescription = null, tint = TradeBlueBright, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Pratiquer", color = TradeBlueBright, style = MaterialTheme.typography.labelLarge)
                        }
                    } else if (step.number == 3) {
                        OutlinedButton(
                            onClick = onOpenStrategies,
                            border = BorderStroke(1.dp, BullGreen),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                                .testTag("step3_open_strategies_button")
                        ) {
                            Icon(Icons.Default.ShowChart, contentDescription = null, tint = BullGreenBright, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("SMC & SND", color = BullGreenBright, style = MaterialTheme.typography.labelLarge)
                        }
                    }
                    Button(
                        onClick = { onLaunchQuiz(step.quizId) },
                        colors = ButtonDefaults.buttonColors(containerColor = step.tone.primaryColor()),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .testTag("step_launch_quiz_button")
                    ) {
                        Icon(Icons.Default.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Tester mes connaissances", style = MaterialTheme.typography.labelLarge)
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(20.dp)) }
        }
    }
}

@Composable
private fun LessonSectionCard(section: LessonSection) {
    TerminalCard(borderColor = section.tone.primaryColor().copy(alpha = 0.35f)) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = section.title,
                style = MaterialTheme.typography.titleLarge,
                color = section.tone.brightColor()
            )
            Text(
                text = section.summary,
                style = MaterialTheme.typography.bodyMedium,
                color = CoolSlateText
            )
            Spacer(modifier = Modifier.height(2.dp))
            section.bullets.forEach { bullet ->
                val parts = bullet.split(" : ", limit = 2)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .padding(top = 7.dp)
                            .size(6.dp)
                            .clip(RoundedCornerShape(3.dp))
                            .background(section.tone.primaryColor())
                    )
                    if (parts.size == 2) {
                        Text(
                            text = "${parts[0]} : ${parts[1]}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = IceWhite
                        )
                    } else {
                        Text(
                            text = bullet,
                            style = MaterialTheme.typography.bodyMedium,
                            color = IceWhite
                        )
                    }
                }
            }
            section.keyFormulaOrTip?.let { tip ->
                Spacer(modifier = Modifier.height(4.dp))
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = SlateElevated,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, section.tone.primaryColor().copy(alpha = 0.35f))
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = Icons.Default.Lightbulb,
                            contentDescription = null,
                            tint = section.tone.brightColor(),
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = tip,
                            style = MaterialTheme.typography.bodySmall,
                            color = IceWhite
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun Discipline30TradesCard(
    count: Int,
    onUpdate: (Int) -> Unit
) {
    TerminalCard(
        borderColor = BearRed.copy(alpha = 0.6f),
        backgroundColor = AccentTone.RED.containerColor().copy(alpha = 0.4f)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Défi des 30 trades disciplinés",
                        style = MaterialTheme.typography.titleMedium,
                        color = IceWhite
                    )
                    Text(
                        text = "100 % du plan respecté, sans dévier",
                        style = MaterialTheme.typography.bodySmall,
                        color = MutedSlateText
                    )
                }
                Text(
                    text = "$count / 30",
                    style = MaterialTheme.typography.headlineSmall,
                    color = if (count >= 30) BullGreenBright else BearRedBright
                )
            }
            SegmentedProgressBar(
                progress = count / 30f,
                color = if (count >= 30) BullGreen else BearRed,
                heightDp = 10
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    IconButton(
                        onClick = { onUpdate(count - 1) },
                        modifier = Modifier.testTag("discipline_minus_button")
                    ) {
                        Icon(Icons.Default.Remove, contentDescription = "Retirer un trade", tint = IceWhite)
                    }
                    IconButton(
                        onClick = { onUpdate(0) },
                        modifier = Modifier.testTag("discipline_reset_button")
                    ) {
                        Icon(Icons.Default.Refresh, contentDescription = "Réinitialiser la série", tint = BearRedBright)
                    }
                }
                Button(
                    onClick = { onUpdate(count + 1) },
                    colors = ButtonDefaults.buttonColors(containerColor = BullGreen, contentColor = DeepObsidian),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.testTag("discipline_plus_button")
                ) {
                    Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Trade conforme", style = MaterialTheme.typography.labelLarge)
                }
            }
        }
    }
}
