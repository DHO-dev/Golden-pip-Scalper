package com.example.ui.screens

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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.CheckBox
import androidx.compose.material.icons.filled.CheckBoxOutlineBlank
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Smartphone
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.data.AccentTone
import com.example.data.GuideStep
import com.example.data.GuidesData
import com.example.data.UserProgress
import com.example.ui.components.AccentPill
import com.example.ui.components.PlatformMockupFullscreenDialog
import com.example.ui.components.PlatformStepMockup
import com.example.ui.components.SectionHeader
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
import com.example.ui.theme.TradeBlue
import com.example.ui.theme.TradeBlueBright
import com.example.ui.viewmodel.Mt5SimulatorState

@Composable
fun GuidesScreen(
    progress: UserProgress,
    mt5SimState: Mt5SimulatorState,
    onMt5OrderTypeChange: (String) -> Unit,
    onMt5DirectionChange: (Boolean) -> Unit,
    onMt5VolumeChange: (String) -> Unit,
    onMt5EntryChange: (String) -> Unit,
    onMt5SlChange: (String) -> Unit,
    onMt5TpChange: (String) -> Unit,
    onValidateMt5Order: () -> Unit,
    onTogglePreTradeCheck: (Int) -> Unit,
    onResetPreTradeChecks: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTab by rememberSaveable { mutableIntStateOf(0) } // 0 = MT5, 1 = Free Chart
    var zoomedGuide by remember { mutableStateOf<Pair<Boolean, GuideStep>?>(null) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(DeepObsidian),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                AccentPill(text = "GUIDES PRATIQUES", tone = AccentTone.RED)
                Text(
                    text = "MT5 & Free Chart",
                    style = MaterialTheme.typography.headlineLarge,
                    color = IceWhite
                )
                Text(
                    text = "Guides mobiles illustrés étape par étape : analysez sur Free Chart, puis exécutez sans erreur sur MetaTrader 5.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = CoolSlateText
                )
            }
        }

        // Sélecteur MT5 vs Free Chart
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(SlateElevated)
                    .padding(4.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                GuideSegmentButton(
                    title = "MetaTrader 5",
                    subtitle = "Exécution",
                    selected = selectedTab == 0,
                    activeColor = TradeBlue,
                    icon = { Icon(Icons.Default.Smartphone, contentDescription = null, modifier = Modifier.size(18.dp)) },
                    onClick = { selectedTab = 0 },
                    modifier = Modifier.weight(1f).testTag("guide_tab_mt5")
                )
                GuideSegmentButton(
                    title = "Free Chart",
                    subtitle = "Analyse",
                    selected = selectedTab == 1,
                    activeColor = BullGreen,
                    icon = { Icon(Icons.Default.Analytics, contentDescription = null, modifier = Modifier.size(18.dp)) },
                    onClick = { selectedTab = 1 },
                    modifier = Modifier.weight(1f).testTag("guide_tab_freechart")
                )
            }
        }

        if (selectedTab == 0) {
            items(GuidesData.mt5Steps, key = { "mt5_${it.number}" }) { step ->
                PlatformGuideCard(
                    step = step,
                    isMt5 = true,
                    onZoomMockup = { zoomedGuide = true to step }
                )
            }

            item {
                SectionHeader(
                    title = "Simulateur d'ordre MT5",
                    subtitle = "Entraînez-vous à saisir volume, SL et TP sur XAUUSD",
                    accent = AccentTone.RED
                )
            }

            item {
                Mt5OrderSimulatorCard(
                    state = mt5SimState,
                    onOrderTypeChange = onMt5OrderTypeChange,
                    onDirectionChange = onMt5DirectionChange,
                    onVolumeChange = onMt5VolumeChange,
                    onEntryChange = onMt5EntryChange,
                    onSlChange = onMt5SlChange,
                    onTpChange = onMt5TpChange,
                    onValidate = onValidateMt5Order
                )
            }
        } else {
            items(GuidesData.freeChartSteps, key = { "fc_${it.number}" }) { step ->
                PlatformGuideCard(
                    step = step,
                    isMt5 = false,
                    onZoomMockup = { zoomedGuide = false to step }
                )
            }

            item {
                val checkedCount = GuidesData.preTradeChecklist.indices.count { idx ->
                    "pt_$idx" in progress.preTradeChecklistKeys
                }
                SectionHeader(
                    title = "Checklist Pré-Trade ($checkedCount/${GuidesData.preTradeChecklist.size})",
                    subtitle = "Validez chaque point avant d'ouvrir MetaTrader 5",
                    accent = AccentTone.GREEN,
                    trailing = {
                        IconButton(
                            onClick = onResetPreTradeChecks,
                            modifier = Modifier.testTag("reset_pretrade_button")
                        ) {
                            Icon(Icons.Default.Refresh, contentDescription = "Réinitialiser la checklist", tint = TradeBlueBright)
                        }
                    }
                )
            }

            item {
                TerminalCard(borderColor = BullGreen.copy(alpha = 0.45f)) {
                    Column(modifier = Modifier.padding(vertical = 6.dp)) {
                        GuidesData.preTradeChecklist.forEachIndexed { idx, label ->
                            val isChecked = "pt_$idx" in progress.preTradeChecklistKeys
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onTogglePreTradeCheck(idx) }
                                    .padding(horizontal = 12.dp, vertical = 12.dp)
                                    .testTag("pretrade_check_$idx"),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = if (isChecked) Icons.Default.CheckBox else Icons.Default.CheckBoxOutlineBlank,
                                    contentDescription = if (isChecked) "Coché" else "Non coché",
                                    tint = if (isChecked) BullGreenBright else MutedSlateText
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
        }

        item { Spacer(modifier = Modifier.height(14.dp)) }
    }

    zoomedGuide?.let { (isMt5, step) ->
        PlatformMockupFullscreenDialog(
            isMt5 = isMt5,
            step = step,
            onDismiss = { zoomedGuide = null }
        )
    }
}

@Composable
private fun GuideSegmentButton(
    title: String,
    subtitle: String,
    selected: Boolean,
    activeColor: androidx.compose.ui.graphics.Color,
    icon: @Composable () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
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
            val contentColor = if (selected && activeColor == BullGreen) DeepObsidian else IceWhite
            androidx.compose.runtime.CompositionLocalProvider(
                androidx.compose.material3.LocalContentColor provides if (selected) contentColor else MutedSlateText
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
private fun PlatformGuideCard(
    step: GuideStep,
    isMt5: Boolean,
    onZoomMockup: () -> Unit
) {
    TerminalCard(borderColor = step.tone.primaryColor().copy(alpha = 0.45f)) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(CircleShape)
                        .background(step.tone.containerColor()),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = step.number.toString(),
                        style = MaterialTheme.typography.labelLarge,
                        color = step.tone.brightColor(),
                        fontWeight = FontWeight.Bold
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(step.title, style = MaterialTheme.typography.titleMedium, color = IceWhite)
                    Text(step.subtitle, style = MaterialTheme.typography.labelSmall, color = step.tone.brightColor())
                }
            }

            // Aperçu mobile exact annoté (cliquable pour zoom plein écran)
            PlatformStepMockup(
                isMt5 = isMt5,
                stepNumber = step.number,
                onClick = onZoomMockup,
                modifier = Modifier.testTag(if (isMt5) "mt5_mockup_${step.number}" else "fc_mockup_${step.number}")
            )

            Text(step.explanation, style = MaterialTheme.typography.bodySmall, color = CoolSlateText)

            step.actions.forEach { action ->
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("›", color = step.tone.brightColor(), fontWeight = FontWeight.Bold)
                    Text(action, style = MaterialTheme.typography.bodyMedium, color = IceWhite)
                }
            }

            Surface(
                color = SlateElevated,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(Icons.Default.Lightbulb, contentDescription = null, tint = BullGreenBright, modifier = Modifier.size(16.dp))
                    Text(step.proTip, style = MaterialTheme.typography.bodySmall, color = CoolSlateText)
                }
            }

            step.warning?.let { warn ->
                Surface(
                    color = BearRedContainer.copy(alpha = 0.65f),
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, BearRed.copy(alpha = 0.6f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(Icons.Default.Warning, contentDescription = null, tint = BearRedBright, modifier = Modifier.size(16.dp))
                        Text(warn, style = MaterialTheme.typography.bodySmall, color = IceWhite)
                    }
                }
            }
        }
    }
}

@Composable
private fun Mt5OrderSimulatorCard(
    state: Mt5SimulatorState,
    onOrderTypeChange: (String) -> Unit,
    onDirectionChange: (Boolean) -> Unit,
    onVolumeChange: (String) -> Unit,
    onEntryChange: (String) -> Unit,
    onSlChange: (String) -> Unit,
    onTpChange: (String) -> Unit,
    onValidate: () -> Unit
) {
    val orderTypes = listOf("Exécution au marché", "Buy Limit", "Sell Limit", "Buy Stop", "Sell Stop")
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

    TerminalCard(borderColor = TradeBlue.copy(alpha = 0.6f)) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("XAUUSD • Ticket d'entraînement", style = MaterialTheme.typography.titleMedium, color = IceWhite)
                AccentPill(text = "Prix ${"%.2f".format(state.marketPrice)}", tone = AccentTone.BLUE)
            }

            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(orderTypes) { type ->
                    val selected = state.orderType == type
                    Surface(
                        color = if (selected) TradeBlue else SlateElevated,
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.clickable { onOrderTypeChange(type) }
                    ) {
                        Text(
                            text = type,
                            style = MaterialTheme.typography.labelSmall,
                            color = IceWhite,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp)
                        )
                    }
                }
            }

            if (state.orderType == "Exécution au marché") {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = { onDirectionChange(true) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (state.isBuy) BullGreen else SlateElevated,
                            contentColor = if (state.isBuy) DeepObsidian else MutedSlateText
                        ),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.weight(1f).height(48.dp)
                    ) {
                        Text("BUY")
                    }
                    Button(
                        onClick = { onDirectionChange(false) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (!state.isBuy) BearRed else SlateElevated,
                            contentColor = if (!state.isBuy) IceWhite else MutedSlateText
                        ),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.weight(1f).height(48.dp)
                    ) {
                        Text("SELL")
                    }
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = state.volumeText,
                    onValueChange = onVolumeChange,
                    label = { Text("Volume (Lot)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    colors = fieldColors,
                    modifier = Modifier.weight(1f).testTag("mt5_volume_input")
                )
                if (state.orderType != "Exécution au marché") {
                    OutlinedTextField(
                        value = state.entryText,
                        onValueChange = onEntryChange,
                        label = { Text("Prix entrée") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        colors = fieldColors,
                        modifier = Modifier.weight(1f).testTag("mt5_entry_input")
                    )
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = state.slText,
                    onValueChange = onSlChange,
                    label = { Text("Stop-Loss (Rouge)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = BearRedBright,
                        unfocusedBorderColor = BorderNavy,
                        focusedTextColor = IceWhite,
                        unfocusedTextColor = IceWhite,
                        focusedLabelColor = BearRedBright,
                        unfocusedLabelColor = MutedSlateText,
                        cursorColor = BearRedBright,
                        focusedContainerColor = DeepObsidian,
                        unfocusedContainerColor = DeepObsidian
                    ),
                    modifier = Modifier.weight(1f).testTag("mt5_sl_input")
                )
                OutlinedTextField(
                    value = state.tpText,
                    onValueChange = onTpChange,
                    label = { Text("Take-Profit (Vert)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = BullGreenBright,
                        unfocusedBorderColor = BorderNavy,
                        focusedTextColor = IceWhite,
                        unfocusedTextColor = IceWhite,
                        focusedLabelColor = BullGreenBright,
                        unfocusedLabelColor = MutedSlateText,
                        cursorColor = BullGreenBright,
                        focusedContainerColor = DeepObsidian,
                        unfocusedContainerColor = DeepObsidian
                    ),
                    modifier = Modifier.weight(1f).testTag("mt5_tp_input")
                )
            }

            Button(
                onClick = onValidate,
                colors = ButtonDefaults.buttonColors(containerColor = TradeBlue),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("mt5_validate_order_button")
            ) {
                Text("Vérifier mon ordre MT5", style = MaterialTheme.typography.labelLarge)
            }

            state.feedbackMessage?.let { msg ->
                Surface(
                    color = if (state.feedbackIsSuccess) BullGreenContainer else BearRedContainer,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, if (state.feedbackIsSuccess) BullGreen else BearRed),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = if (state.feedbackIsSuccess) Icons.Default.CheckCircle else Icons.Default.Warning,
                            contentDescription = null,
                            tint = if (state.feedbackIsSuccess) BullGreenBright else BearRedBright,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(msg, style = MaterialTheme.typography.bodySmall, color = IceWhite)
                    }
                }
            }
        }
    }
}
