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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.AccentTone
import com.example.data.StrategiesData
import com.example.data.StrategyConcept
import com.example.ui.components.AccentPill
import com.example.ui.components.SectionHeader
import com.example.ui.components.SmcConceptDiagram
import com.example.ui.components.SndFormationDiagram
import com.example.ui.components.TerminalCard
import com.example.ui.components.brightColor
import com.example.ui.components.containerColor
import com.example.ui.components.primaryColor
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
fun StrategiesScreen(
    onBack: () -> Unit,
    onOpenChartScenario: (String) -> Unit,
    onLaunchQuiz: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)
    var selectedTab by rememberSaveable { mutableIntStateOf(0) } // 0 = SMC, 1 = SND

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(DeepObsidian)
    ) {
        // Barre supérieure
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier.testTag("strategies_back_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Retour",
                    tint = IceWhite
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "STRATÉGIES AVANCÉES • XAUUSD",
                    style = MaterialTheme.typography.labelSmall,
                    color = TradeBlueBright
                )
                Text(
                    text = "SMC & Supply / Demand",
                    style = MaterialTheme.typography.titleLarge,
                    color = IceWhite
                )
            }
            AccentPill(text = if (selectedTab == 0) "SMC" else "SND", tone = if (selectedTab == 0) AccentTone.BLUE else AccentTone.GREEN)
            Spacer(modifier = Modifier.width(8.dp))
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Sélecteur SMC / SND
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(SlateElevated)
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    StrategyTabButton(
                        title = "SMC",
                        subtitle = "Smart Money",
                        selected = selectedTab == 0,
                        activeColor = TradeBlue,
                        icon = { Icon(Icons.Default.AccountBalance, contentDescription = null, modifier = Modifier.size(18.dp)) },
                        onClick = { selectedTab = 0 },
                        modifier = Modifier.weight(1f).testTag("strategy_tab_smc")
                    )
                    StrategyTabButton(
                        title = "SND",
                        subtitle = "Offre & Demande",
                        selected = selectedTab == 1,
                        activeColor = BullGreen,
                        icon = { Icon(Icons.Default.Layers, contentDescription = null, modifier = Modifier.size(18.dp)) },
                        onClick = { selectedTab = 1 },
                        modifier = Modifier.weight(1f).testTag("strategy_tab_snd")
                    )
                }
            }

            if (selectedTab == 0) {
                item {
                    TerminalCard(borderColor = TradeBlue.copy(alpha = 0.45f)) {
                        Text(
                            text = "Les Smart Money Concepts (SMC) analysent les empreintes des banques et institutions : prise de liquidité, cassures de structure (BOS/CHoCH), Order Blocks et Fair Value Gaps.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = CoolSlateText,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                }

                items(StrategiesData.smcConcepts, key = { it.id }) { concept ->
                    StrategyConceptCard(concept)
                }

                item {
                    SectionHeader(
                        title = "Séquence d'entrée SMC en 5 étapes",
                        subtitle = "Routine complète pour exécuter sur XAUUSD",
                        accent = AccentTone.BLUE
                    )
                }

                item {
                    TerminalCard(borderColor = TradeBlue.copy(alpha = 0.45f)) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            StrategiesData.smcPlaybook.forEach { step ->
                                Row(
                                    verticalAlignment = Alignment.Top,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(28.dp)
                                            .clip(CircleShape)
                                            .background(step.tone.containerColor()),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = step.number.toString(),
                                            style = MaterialTheme.typography.labelLarge,
                                            color = step.tone.brightColor()
                                        )
                                    }
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(step.title, style = MaterialTheme.typography.titleSmall, color = IceWhite)
                                        Text(step.detail, style = MaterialTheme.typography.bodySmall, color = CoolSlateText)
                                    }
                                }
                            }
                        }
                    }
                }

                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = { onOpenChartScenario("smc_ob_fvg") },
                            border = BorderStroke(1.dp, TradeBlue),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                                .testTag("open_smc_chart_button")
                        ) {
                            Icon(Icons.Default.ShowChart, contentDescription = null, tint = TradeBlueBright, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Voir graphique", color = TradeBlueBright, style = MaterialTheme.typography.labelLarge)
                        }
                        Button(
                            onClick = { onLaunchQuiz("quiz_smc_snd") },
                            colors = ButtonDefaults.buttonColors(containerColor = BullGreen, contentColor = DeepObsidian),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                                .testTag("launch_smc_quiz_button")
                        ) {
                            Icon(Icons.Default.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Quiz SMC/SND", style = MaterialTheme.typography.labelLarge)
                        }
                    }
                }
            } else {
                item {
                    TerminalCard(borderColor = BullGreen.copy(alpha = 0.45f)) {
                        Text(
                            text = "La méthode Supply & Demand (SND / Offre & Demande) repère les zones d'accumulation ou de distribution d'où le prix a explosé violemment afin d'exploiter son premier retour.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = CoolSlateText,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                }

                items(StrategiesData.sndConcepts, key = { it.id }) { concept ->
                    StrategyConceptCard(concept)
                }

                item {
                    SectionHeader(
                        title = "Reconnaître une zone SND haute probabilité",
                        subtitle = "5 filtres essentiels avant d'entrer",
                        accent = AccentTone.GREEN
                    )
                }

                item {
                    TerminalCard(borderColor = BullGreen.copy(alpha = 0.45f)) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            StrategiesData.sndQualityCriteria.forEach { item ->
                                Row(
                                    verticalAlignment = Alignment.Top,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.CheckCircle,
                                        contentDescription = null,
                                        tint = BullGreenBright,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Text(item, style = MaterialTheme.typography.bodyMedium, color = IceWhite)
                                }
                            }
                        }
                    }
                }

                item {
                    SectionHeader(
                        title = "Support/Résistance vs SND",
                        subtitle = "Comprendre la différence clé",
                        accent = AccentTone.RED
                    )
                }

                item {
                    TerminalCard(borderColor = BorderNavy) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            StrategiesData.srVsSndComparison.forEach { (aspect, srText, sndText) ->
                                Surface(
                                    color = SlateElevated,
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier.padding(10.dp),
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Text(aspect, style = MaterialTheme.typography.titleSmall, color = IceWhite)
                                        Text("S/R classique : $srText", style = MaterialTheme.typography.bodySmall, color = BearRedBright)
                                        Text("SND : $sndText", style = MaterialTheme.typography.bodySmall, color = BullGreenBright)
                                    }
                                }
                            }
                        }
                    }
                }

                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = { onOpenChartScenario("snd_dbr") },
                            border = BorderStroke(1.dp, BullGreen),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                                .testTag("open_snd_chart_button")
                        ) {
                            Icon(Icons.Default.ShowChart, contentDescription = null, tint = BullGreenBright, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Voir DBR", color = BullGreenBright, style = MaterialTheme.typography.labelLarge)
                        }
                        Button(
                            onClick = { onLaunchQuiz("quiz_smc_snd") },
                            colors = ButtonDefaults.buttonColors(containerColor = TradeBlue),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                                .testTag("launch_snd_quiz_button")
                        ) {
                            Icon(Icons.Default.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Quiz SMC/SND", style = MaterialTheme.typography.labelLarge)
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(18.dp)) }
        }
    }
}

@Composable
private fun StrategyTabButton(
    title: String,
    subtitle: String,
    selected: Boolean,
    activeColor: androidx.compose.ui.graphics.Color,
    icon: @Composable () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val contentColor = if (selected && activeColor == BullGreen) DeepObsidian else IceWhite
    Surface(
        modifier = modifier
            .height(54.dp)
            .clickable(onClick = onClick),
        color = if (selected) activeColor else DeepObsidian.copy(alpha = 0.3f),
        shape = RoundedCornerShape(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            CompositionLocalProvider(
                LocalContentColor provides if (selected) contentColor else MutedSlateText
            ) {
                icon()
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(title, style = MaterialTheme.typography.labelLarge, color = if (selected) contentColor else MutedSlateText)
                    Text(subtitle, style = MaterialTheme.typography.labelSmall, color = if (selected) contentColor.copy(alpha = 0.85f) else MutedSlateText.copy(alpha = 0.7f))
                }
            }
        }
    }
}

@Composable
private fun StrategyConceptCard(concept: StrategyConcept) {
    TerminalCard(borderColor = concept.tone.primaryColor().copy(alpha = 0.5f)) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = concept.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = concept.tone.brightColor(),
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(8.dp))
                AccentPill(text = concept.badge, tone = concept.tone)
            }

            concept.smcKind?.let { SmcConceptDiagram(kind = it) }
            concept.sndKind?.let { SndFormationDiagram(kind = it) }

            Text(
                text = concept.explanation,
                style = MaterialTheme.typography.bodyMedium,
                color = CoolSlateText
            )

            concept.keyPoints.forEach { point ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .padding(top = 7.dp)
                            .size(6.dp)
                            .clip(RoundedCornerShape(3.dp))
                            .background(concept.tone.primaryColor())
                    )
                    Text(point, style = MaterialTheme.typography.bodyMedium, color = IceWhite)
                }
            }

            Surface(
                color = SlateElevated,
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.dp, concept.tone.primaryColor().copy(alpha = 0.35f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "XAUUSD : ${concept.xauTip}",
                    style = MaterialTheme.typography.bodySmall,
                    color = concept.tone.brightColor(),
                    modifier = Modifier.padding(10.dp)
                )
            }
        }
    }
}
