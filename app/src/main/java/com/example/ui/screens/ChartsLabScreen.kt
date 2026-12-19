package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material.icons.filled.ZoomOut
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.AccentTone
import com.example.data.ChartScenariosData
import com.example.data.PatternGuideItem
import com.example.ui.components.AccentPill
import com.example.ui.components.InteractiveCandlestickChart
import com.example.ui.components.PatternMiniIcon
import com.example.ui.components.SectionHeader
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
import com.example.ui.theme.SlateElevated
import com.example.ui.theme.TradeBlue
import com.example.ui.theme.TradeBlueBright
import com.example.ui.viewmodel.ChartLabState

@Composable
fun ChartsLabScreen(
    state: ChartLabState,
    onSelectScenario: (String) -> Unit,
    onToggleZones: () -> Unit,
    onToggleEma: () -> Unit,
    onToggleTradePlan: () -> Unit,
    onToggleRsi: () -> Unit,
    onToggleMacd: () -> Unit,
    onZoomChange: (Int) -> Unit,
    onShiftOffset: (Int) -> Unit,
    onSelectCandle: (Int?) -> Unit,
    onOpenStrategies: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scenario = remember(state.scenarioId) {
        ChartScenariosData.scenarios.find { it.id == state.scenarioId } ?: ChartScenariosData.scenarios.first()
    }
    val indicators = remember(scenario.id) {
        ChartScenariosData.computeIndicators(scenario.candles)
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(DeepObsidian),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                AccentPill(text = "LABORATOIRE INTERACTIF • XAUUSD", tone = AccentTone.BLUE)
                Text(
                    text = "Graphiques & Indicateurs",
                    style = MaterialTheme.typography.headlineLarge,
                    color = IceWhite
                )
                Text(
                    text = "Touchez une bougie pour lire son OHLC, glissez pour naviguer et activez RSI, MACD, EMA ou zones clés.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = CoolSlateText
                )
            }
        }

        // Accès rapide au cours SMC & SND
        item {
            Surface(
                color = SlateElevated,
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, BullGreen.copy(alpha = 0.5f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onOpenStrategies)
                    .testTag("charts_open_strategies_banner")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Stratégies SMC & SND intégrées", style = MaterialTheme.typography.titleSmall, color = BullGreenBright)
                        Text("Testez les scénarios Sweep+OB/FVG et DBR ci-dessous ou ouvrez le guide complet.", style = MaterialTheme.typography.labelSmall, color = CoolSlateText)
                    }
                    AccentPill(text = "Ouvrir", tone = AccentTone.BLUE)
                }
            }
        }

        // Sélecteur de scénarios
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(ChartScenariosData.scenarios, key = { it.id }) { item ->
                    val selected = item.id == scenario.id
                    Surface(
                        color = if (selected) TradeBlue else SlateElevated,
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, if (selected) TradeBlueBright else BorderNavy),
                        modifier = Modifier
                            .clickable { onSelectScenario(item.id) }
                            .testTag("scenario_chip_${item.id}")
                    ) {
                        Text(
                            text = item.title,
                            style = MaterialTheme.typography.labelLarge,
                            color = IceWhite,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                        )
                    }
                }
            }
        }

        // Graphique interactif + contrôles
        item {
            TerminalCard(borderColor = TradeBlue.copy(alpha = 0.5f)) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = scenario.title,
                                style = MaterialTheme.typography.titleLarge,
                                color = IceWhite
                            )
                            Text(
                                text = scenario.patternHighlight,
                                style = MaterialTheme.typography.labelSmall,
                                color = TradeBlueBright
                            )
                        }
                        AccentPill(
                            text = scenario.biasLabel,
                            tone = if (scenario.biasIsBullish) AccentTone.GREEN else AccentTone.RED
                        )
                    }

                    InteractiveCandlestickChart(
                        scenario = scenario,
                        indicators = indicators,
                        visibleCount = state.visibleCount,
                        startOffset = state.startOffset,
                        showZones = state.showZones,
                        showEma = state.showEma,
                        showTradePlan = state.showTradePlan,
                        showRsi = state.showRsi,
                        showMacd = state.showMacd,
                        selectedCandleIndex = state.selectedCandleIndex,
                        onSelectCandle = onSelectCandle,
                        onShiftOffset = onShiftOffset
                    )

                    // Barre navigation & zoom
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row {
                            IconButton(
                                onClick = { onShiftOffset(-3) },
                                modifier = Modifier.testTag("chart_pan_left")
                            ) {
                                Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = "Reculer", tint = IceWhite)
                            }
                            IconButton(
                                onClick = { onShiftOffset(3) },
                                modifier = Modifier.testTag("chart_pan_right")
                            ) {
                                Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = "Avancer", tint = IceWhite)
                            }
                        }
                        Text(
                            text = "${state.visibleCount} bougies",
                            style = MaterialTheme.typography.labelSmall,
                            color = MutedSlateText
                        )
                        Row {
                            IconButton(
                                onClick = { onZoomChange(state.visibleCount - 4) },
                                modifier = Modifier.testTag("chart_zoom_in")
                            ) {
                                Icon(Icons.Default.ZoomIn, contentDescription = "Zoomer", tint = TradeBlueBright)
                            }
                            IconButton(
                                onClick = { onZoomChange(state.visibleCount + 4) },
                                modifier = Modifier.testTag("chart_zoom_out")
                            ) {
                                Icon(Icons.Default.ZoomOut, contentDescription = "Dézoomer", tint = TradeBlueBright)
                            }
                        }
                    }

                    // Toggles indicateurs
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item { IndicatorToggleChip("S/R Zones", state.showZones, AccentTone.GREEN, onToggleZones, "toggle_zones") }
                        item { IndicatorToggleChip("EMA 9/21", state.showEma, AccentTone.BLUE, onToggleEma, "toggle_ema") }
                        item { IndicatorToggleChip("Plan SL/TP", state.showTradePlan, AccentTone.RED, onToggleTradePlan, "toggle_plan") }
                        item { IndicatorToggleChip("RSI (14)", state.showRsi, AccentTone.BLUE, onToggleRsi, "toggle_rsi") }
                        item { IndicatorToggleChip("MACD", state.showMacd, AccentTone.GREEN, onToggleMacd, "toggle_macd") }
                    }

                    // Explication pédagogique du scénario
                    Surface(
                        color = SlateElevated,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "Lecture du scénario",
                                style = MaterialTheme.typography.titleSmall,
                                color = TradeBlueBright
                            )
                            Text(
                                text = scenario.description,
                                style = MaterialTheme.typography.bodySmall,
                                color = IceWhite
                            )
                            Text(
                                text = scenario.tradePlan.label + " • Entrée ${"%.2f".format(scenario.tradePlan.entryPrice)} | SL ${"%.2f".format(scenario.tradePlan.stopLossPrice)} | TP ${"%.2f".format(scenario.tradePlan.takeProfitPrice)}",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (scenario.tradePlan.isBuy) BullGreenBright else BearRed.copy(alpha = 0.9f),
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }

        // Bibliothèque visuelle des chandeliers et figures chartistes
        item {
            SectionHeader(
                title = "Chandeliers & Figures clés",
                subtitle = "Repères visuels à mémoriser pour XAUUSD",
                accent = AccentTone.GREEN
            )
        }

        items(ChartScenariosData.patternsLibrary, key = { it.id }) { pattern ->
            PatternLibraryCard(pattern)
        }

        item { Spacer(modifier = Modifier.height(14.dp)) }
    }
}

@Composable
private fun IndicatorToggleChip(
    label: String,
    selected: Boolean,
    tone: AccentTone,
    onClick: () -> Unit,
    tag: String
) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = { Text(label, style = MaterialTheme.typography.labelMedium) },
        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = tone.containerColor(),
            selectedLabelColor = tone.brightColor(),
            containerColor = SlateElevated,
            labelColor = MutedSlateText
        ),
        border = FilterChipDefaults.filterChipBorder(
            enabled = true,
            selected = selected,
            borderColor = BorderNavy,
            selectedBorderColor = tone.primaryColor()
        ),
        modifier = Modifier.testTag(tag)
    )
}

@Composable
private fun PatternLibraryCard(item: PatternGuideItem) {
    TerminalCard(borderColor = item.tone.primaryColor().copy(alpha = 0.4f)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.Top
        ) {
            PatternMiniIcon(kind = item.kind)
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = item.name,
                        style = MaterialTheme.typography.titleMedium,
                        color = IceWhite
                    )
                    AccentPill(text = item.signalLabel, tone = item.tone)
                }
                Text(
                    text = item.category,
                    style = MaterialTheme.typography.labelSmall,
                    color = MutedSlateText
                )
                Text(
                    text = item.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = CoolSlateText
                )
                Surface(
                    color = SlateElevated,
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "XAUUSD : ${item.xauTip}",
                        style = MaterialTheme.typography.labelSmall,
                        color = item.tone.brightColor(),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                    )
                }
            }
        }
    }
}
