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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.TrendingDown
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.data.AccentTone
import com.example.data.GuidesData
import com.example.ui.components.AccentPill
import com.example.ui.components.SectionHeader
import com.example.ui.components.TerminalCard
import com.example.ui.components.XauSessionsTimeline
import com.example.ui.components.brightColor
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
import com.example.ui.theme.TradeBlue
import com.example.ui.theme.TradeBlueBright
import com.example.ui.viewmodel.CalculatorState

@Composable
fun XauUsdScreen(
    calculatorState: CalculatorState,
    onCapitalChange: (String) -> Unit,
    onRiskChange: (String) -> Unit,
    onSlChange: (String) -> Unit,
    onTpChange: (String) -> Unit,
    onEntryChange: (String) -> Unit,
    onDirectionChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(DeepObsidian),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                AccentPill(text = "ACTIF SPÉCIALISÉ • OR SPOT", tone = AccentTone.GREEN)
                Text(
                    text = "Maîtriser XAUUSD",
                    style = MaterialTheme.typography.headlineLarge,
                    color = IceWhite
                )
                Text(
                    text = "Comprendre la valeur d'un pip, le contrat de 100 oz, les meilleures sessions et calculer votre taille de lot exacte.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = CoolSlateText
                )
            }
        }

        // Fiche technique XAUUSD
        item {
            TerminalCard(borderColor = TradeBlue.copy(alpha = 0.5f)) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "Fiche d'identité XAUUSD",
                        style = MaterialTheme.typography.titleLarge,
                        color = TradeBlueBright
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        SpecTile("1.00 lot", "100 oz", "$100 / 1 $", AccentTone.BLUE, Modifier.weight(1f))
                        SpecTile("0.10 lot", "10 oz", "$10 / 1 $", AccentTone.GREEN, Modifier.weight(1f))
                        SpecTile("0.01 lot", "1 oz", "$1 / 1 $", AccentTone.RED, Modifier.weight(1f))
                    }
                    Surface(
                        color = SlateElevated,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Exemple concret : si l'or monte de 2650.00 $ à 2655.00 $ (+5.00 $, soit 50 pips de 0.10 $), un achat de 0.01 lot gagne +5.00 $ brut (hors spread).",
                            style = MaterialTheme.typography.bodySmall,
                            color = CoolSlateText,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }
            }
        }

        // Calculateur de Lot & R:R interactif
        item {
            SectionHeader(
                title = "Calculateur de Lot & R:R",
                subtitle = "Calculez avant chaque ordre sur MetaTrader 5",
                accent = AccentTone.BLUE
            )
        }

        item {
            LotCalculatorCard(
                state = calculatorState,
                onCapitalChange = onCapitalChange,
                onRiskChange = onRiskChange,
                onSlChange = onSlChange,
                onTpChange = onTpChange,
                onEntryChange = onEntryChange,
                onDirectionChange = onDirectionChange
            )
        }

        // Sessions de trading XAUUSD
        item {
            SectionHeader(
                title = "Meilleures sessions (GMT)",
                subtitle = "Intensité de volatilité typique sur 24 heures",
                accent = AccentTone.RED
            )
        }

        item {
            TerminalCard {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    XauSessionsTimeline()
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("00h", style = MaterialTheme.typography.labelSmall, color = MutedSlateText)
                        Text("06h", style = MaterialTheme.typography.labelSmall, color = MutedSlateText)
                        Text("12h", style = MaterialTheme.typography.labelSmall, color = MutedSlateText)
                        Text("18h", style = MaterialTheme.typography.labelSmall, color = MutedSlateText)
                        Text("24h", style = MaterialTheme.typography.labelSmall, color = MutedSlateText)
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        SessionLegend("Asie", TradeBlue)
                        SessionLegend("Londres", BullGreen)
                        SessionLegend("Peak 13–16h", BearRed)
                    }
                }
            }
        }

        items(GuidesData.xauSessions, key = { it.name }) { session ->
            TerminalCard(borderColor = session.tone.primaryColor().copy(alpha = 0.4f)) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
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
                                imageVector = Icons.Default.Schedule,
                                contentDescription = null,
                                tint = session.tone.brightColor(),
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = session.name,
                                style = MaterialTheme.typography.titleMedium,
                                color = IceWhite
                            )
                        }
                        AccentPill(text = session.volatilityLevel, tone = session.tone)
                    }
                    Text(
                        text = session.hoursGmt,
                        style = MaterialTheme.typography.labelMedium,
                        color = session.tone.brightColor()
                    )
                    Text(
                        text = session.advice,
                        style = MaterialTheme.typography.bodySmall,
                        color = CoolSlateText
                    )
                }
            }
        }

        // Facteurs macroéconomiques
        item {
            SectionHeader(
                title = "Facteurs qui font bouger l'Or",
                subtitle = "Corrélations majeures à surveiller chaque semaine",
                accent = AccentTone.GREEN
            )
        }

        items(GuidesData.macroFactors, key = { it.symbol }) { factor ->
            TerminalCard(borderColor = if (factor.isInverse) BearRed.copy(alpha = 0.45f) else BullGreen.copy(alpha = 0.45f)) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (factor.isInverse) BearRedContainer else BullGreenContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (factor.isInverse) Icons.Default.TrendingDown else Icons.Default.TrendingUp,
                            contentDescription = null,
                            tint = if (factor.isInverse) BearRedBright else BullGreenBright
                        )
                    }
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(factor.title, style = MaterialTheme.typography.titleMedium, color = IceWhite)
                            AccentPill(
                                text = factor.correlation,
                                tone = if (factor.isInverse) AccentTone.RED else AccentTone.GREEN
                            )
                        }
                        Text(factor.explanation, style = MaterialTheme.typography.bodySmall, color = CoolSlateText)
                    }
                }
            }
        }

        // Alerte sécurité XAUUSD
        item {
            TerminalCard(
                borderColor = BearRed.copy(alpha = 0.7f),
                backgroundColor = BearRedContainer.copy(alpha = 0.6f)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(Icons.Default.Warning, contentDescription = null, tint = BearRedBright)
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("Règle d'or de sécurité", style = MaterialTheme.typography.titleMedium, color = BearRedBright)
                        Text(
                            "Évitez de trader 15 minutes avant et après les annonces NFP, CPI et décisions de la Fed : le spread s'élargit fortement et les Stop-Loss peuvent glisser (slippage).",
                            style = MaterialTheme.typography.bodySmall,
                            color = IceWhite
                        )
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(14.dp)) }
    }
}

@Composable
private fun SpecTile(
    title: String,
    oz: String,
    value: String,
    tone: AccentTone,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = SlateElevated,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, tone.primaryColor().copy(alpha = 0.45f))
    ) {
        Column(
            modifier = Modifier.padding(vertical = 10.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(title, style = MaterialTheme.typography.labelLarge, color = tone.brightColor())
            Text(oz, style = MaterialTheme.typography.bodySmall, color = IceWhite)
            Text(value, style = MaterialTheme.typography.labelSmall, color = MutedSlateText)
        }
    }
}

@Composable
private fun SessionLegend(label: String, color: androidx.compose.ui.graphics.Color) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(5.dp)) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .clip(RoundedCornerShape(3.dp))
                .background(color)
        )
        Text(label, style = MaterialTheme.typography.labelSmall, color = MutedSlateText)
    }
}

@Composable
private fun LotCalculatorCard(
    state: CalculatorState,
    onCapitalChange: (String) -> Unit,
    onRiskChange: (String) -> Unit,
    onSlChange: (String) -> Unit,
    onTpChange: (String) -> Unit,
    onEntryChange: (String) -> Unit,
    onDirectionChange: (Boolean) -> Unit
) {
    val rrTone = when {
        state.rrRatio >= 2.0 -> AccentTone.GREEN
        state.rrRatio >= 1.5 -> AccentTone.BLUE
        else -> AccentTone.RED
    }

    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = TradeBlueBright,
        unfocusedBorderColor = BorderNavy,
        focusedTextColor = IceWhite,
        unfocusedTextColor = IceWhite,
        focusedLabelColor = TradeBlueBright,
        unfocusedLabelColor = MutedSlateText,
        cursorColor = TradeBlueBright,
        focusedContainerColor = DeepObsidian,
        unfocusedContainerColor = DeepObsidian
    )

    TerminalCard(borderColor = TradeBlue.copy(alpha = 0.55f)) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(Icons.Default.Calculate, contentDescription = null, tint = TradeBlueBright)
                Text("Simulateur XAUUSD", style = MaterialTheme.typography.titleMedium, color = IceWhite)
            }

            // Direction BUY / SELL
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = { onDirectionChange(true) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (state.isBuy) BullGreen else SlateElevated,
                        contentColor = if (state.isBuy) DeepObsidian else MutedSlateText
                    ),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("calc_buy_button")
                ) {
                    Text("ACHAT (BUY)", style = MaterialTheme.typography.labelLarge)
                }
                Button(
                    onClick = { onDirectionChange(false) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (!state.isBuy) BearRed else SlateElevated,
                        contentColor = if (!state.isBuy) IceWhite else MutedSlateText
                    ),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("calc_sell_button")
                ) {
                    Text("VENTE (SELL)", style = MaterialTheme.typography.labelLarge)
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = state.capitalUsd,
                    onValueChange = onCapitalChange,
                    label = { Text("Capital ($)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    colors = fieldColors,
                    modifier = Modifier.weight(1f).testTag("calc_capital_input")
                )
                OutlinedTextField(
                    value = state.riskPercent,
                    onValueChange = onRiskChange,
                    label = { Text("Risque (%)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    colors = fieldColors,
                    modifier = Modifier.weight(1f).testTag("calc_risk_input")
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = state.stopLossDollars,
                    onValueChange = onSlChange,
                    label = { Text("SL (en $)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    colors = fieldColors,
                    modifier = Modifier.weight(1f).testTag("calc_sl_input")
                )
                OutlinedTextField(
                    value = state.takeProfitDollars,
                    onValueChange = onTpChange,
                    label = { Text("TP (en $)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    colors = fieldColors,
                    modifier = Modifier.weight(1f).testTag("calc_tp_input")
                )
            }

            OutlinedTextField(
                value = state.entryPrice,
                onValueChange = onEntryChange,
                label = { Text("Prix d'entrée XAUUSD ($)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true,
                colors = fieldColors,
                modifier = Modifier.fillMaxWidth().testTag("calc_entry_input")
            )

            // Résultats
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = DeepObsidian,
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, rrTone.primaryColor().copy(alpha = 0.6f))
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
                            Text("Lot recommandé", style = MaterialTheme.typography.labelSmall, color = MutedSlateText)
                            Text(
                                text = "${"%.2f".format(state.recommendedLots)} lot",
                                style = MaterialTheme.typography.headlineMedium,
                                color = TradeBlueBright,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        AccentPill(
                            text = "R:R 1:${"%.2f".format(state.rrRatio)}",
                            tone = rrTone
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text("Perte max (SL ${state.slPips} pips)", style = MaterialTheme.typography.labelSmall, color = MutedSlateText)
                            Text(
                                text = "-${"%.2f".format(state.actualRiskAtRecommendedLot)} $",
                                style = MaterialTheme.typography.titleMedium,
                                color = BearRedBright
                            )
                            Text(
                                text = "Niveau : ${"%.2f".format(state.stopLossLevel)}",
                                style = MaterialTheme.typography.labelSmall,
                                color = BearRedBright.copy(alpha = 0.85f)
                            )
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text("Gain cible (TP ${state.tpPips} pips)", style = MaterialTheme.typography.labelSmall, color = MutedSlateText)
                            Text(
                                text = "+${"%.2f".format(state.potentialProfitUsd)} $",
                                style = MaterialTheme.typography.titleMedium,
                                color = BullGreenBright
                            )
                            Text(
                                text = "Niveau : ${"%.2f".format(state.takeProfitLevel)}",
                                style = MaterialTheme.typography.labelSmall,
                                color = BullGreenBright.copy(alpha = 0.85f)
                            )
                        }
                    }

                    // Barre visuelle Risque (Rouge) vs Gain (Vert)
                    val total = (state.actualRiskAtRecommendedLot + state.potentialProfitUsd).coerceAtLeast(1.0)
                    val riskFrac = (state.actualRiskAtRecommendedLot / total).toFloat().coerceIn(0.1f, 0.9f)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(RoundedCornerShape(50))
                    ) {
                        Box(modifier = Modifier.weight(riskFrac).height(10.dp).background(BearRed))
                        Box(modifier = Modifier.weight(1f - riskFrac).height(10.dp).background(BullGreen))
                    }

                    if (state.rawLots < 0.01) {
                        Text(
                            text = "Note : le risque exact (${"%.2f".format(state.riskAmountUsd)} $) est inférieur au minimum 0.01 lot pour ce SL. Augmentez le capital ou réduisez le SL.",
                            style = MaterialTheme.typography.labelSmall,
                            color = BearRedBright
                        )
                    }
                }
            }
        }
    }
}
