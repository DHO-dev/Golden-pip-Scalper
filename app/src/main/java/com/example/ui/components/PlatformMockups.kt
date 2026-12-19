package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CandlestickChart
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CropSquare
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Mail
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material.icons.filled.Straighten
import androidx.compose.material.icons.filled.SwapVert
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.GuideStep
import com.example.ui.theme.BearRed
import com.example.ui.theme.BearRedBright
import com.example.ui.theme.BearRedContainer
import com.example.ui.theme.BorderNavy
import com.example.ui.theme.BullGreen
import com.example.ui.theme.BullGreenBright
import com.example.ui.theme.BullGreenContainer
import com.example.ui.theme.CoolSlateText
import com.example.ui.theme.DeepObsidian
import com.example.ui.theme.GridLineDark
import com.example.ui.theme.IceWhite
import com.example.ui.theme.MutedSlateText
import com.example.ui.theme.NightNavy
import com.example.ui.theme.SlateElevated
import com.example.ui.theme.SlateSurface
import com.example.ui.theme.TradeBlue
import com.example.ui.theme.TradeBlueBright

@Composable
fun PlatformStepMockup(
    isMt5: Boolean,
    stepNumber: Int,
    onClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(NightNavy)
            .border(1.dp, BorderNavy, RoundedCornerShape(16.dp))
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
            .padding(10.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = if (isMt5) TradeBlue.copy(alpha = 0.22f) else BullGreen.copy(alpha = 0.22f),
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(1.dp, if (isMt5) TradeBlue else BullGreen)
                ) {
                    Text(
                        text = if (isMt5) "CAPTURE MOBILE MT5 • ÉTAPE $stepNumber" else "CAPTURE FREE CHART • ÉTAPE $stepNumber",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (isMt5) TradeBlueBright else BullGreenBright,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
                if (onClick != null) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.ZoomIn,
                            contentDescription = "Agrandir l'aperçu mobile",
                            tint = TradeBlueBright,
                            modifier = Modifier.size(16.dp)
                        )
                        Text("Zoom", style = MaterialTheme.typography.labelSmall, color = TradeBlueBright)
                    }
                }
            }

            if (isMt5) {
                when (stepNumber) {
                    1 -> Mt5Step1AccountMockup()
                    2 -> Mt5Step2XauChartMockup()
                    3 -> Mt5Step3FiveTabsMockup()
                    4 -> Mt5Step4OrderTicketMockup()
                    else -> Mt5Step5ManagePositionMockup()
                }
            } else {
                when (stepNumber) {
                    1 -> FreeChartStep1SetupMockup()
                    2 -> FreeChartStep2MtfMockup()
                    3 -> FreeChartStep3DrawingToolsMockup()
                    4 -> FreeChartStep4IndicatorsMockup()
                    else -> FreeChartStep5BridgeMockup()
                }
            }
        }
    }
}

@Composable
private fun PhoneFrameShell(
    appBarTitle: String,
    accentColor: Color,
    trailing: (@Composable () -> Unit)? = null,
    bottomBar: (@Composable () -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    Surface(
        color = DeepObsidian,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.5.dp, accentColor.copy(alpha = 0.6f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Barre de statut mobile simulée
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(SlateSurface)
                    .padding(horizontal = 12.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("09:41", fontSize = 10.sp, color = MutedSlateText, fontWeight = FontWeight.SemiBold)
                Box(
                    modifier = Modifier
                        .width(42.dp)
                        .height(5.dp)
                        .clip(RoundedCornerShape(50))
                        .background(BorderNavy)
                )
                Text("5G • 94%", fontSize = 10.sp, color = MutedSlateText, fontWeight = FontWeight.SemiBold)
            }

            // App Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(SlateElevated)
                    .padding(horizontal = 10.dp, vertical = 7.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Default.Menu, contentDescription = null, tint = IceWhite, modifier = Modifier.size(16.dp))
                    Text(appBarTitle, style = MaterialTheme.typography.labelLarge, color = IceWhite)
                }
                if (trailing != null) trailing()
            }

            // Contenu écran
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(7.dp),
                content = content
            )

            if (bottomBar != null) {
                bottomBar()
            }
        }
    }
}

@Composable
private fun CalloutNumBadge(number: String, color: Color) {
    Box(
        modifier = Modifier
            .size(18.dp)
            .clip(CircleShape)
            .background(color),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = number,
            fontSize = 10.sp,
            fontWeight = FontWeight.ExtraBold,
            color = if (color == BullGreen || color == BullGreenBright) DeepObsidian else IceWhite
        )
    }
}

@Composable
private fun MockupHintPill(text: String, color: Color) {
    Surface(
        color = color.copy(alpha = 0.16f),
        shape = RoundedCornerShape(6.dp),
        border = BorderStroke(1.dp, color.copy(alpha = 0.65f))
    ) {
        Text(
            text = text,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            color = color,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

// =============================================================================
// METATRADER 5 MOBILE MOCKUPS (5 ÉTAPES)
// =============================================================================

@Composable
private fun Mt5Step1AccountMockup() {
    PhoneFrameShell(
        appBarTitle = "Gérer les comptes",
        accentColor = TradeBlue,
        trailing = {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                CalloutNumBadge("1", TradeBlue)
                Surface(
                    color = TradeBlue.copy(alpha = 0.25f),
                    shape = CircleShape,
                    border = BorderStroke(1.5.dp, TradeBlueBright)
                ) {
                    Icon(Icons.Default.Add, contentDescription = null, tint = IceWhite, modifier = Modifier.padding(3.dp).size(15.dp))
                }
            }
        }
    ) {
        // Champ recherche broker
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .background(SlateElevated)
                .border(1.dp, BullGreen.copy(alpha = 0.7f), RoundedCornerShape(8.dp))
                .padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            CalloutNumBadge("2", BullGreen)
            Icon(Icons.Default.Search, contentDescription = null, tint = MutedSlateText, modifier = Modifier.size(14.dp))
            Text("Trouver un broker (ex. Exness / XM / IC...)", fontSize = 10.sp, color = CoolSlateText, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }

        // Carte compte Démo connecté
        Surface(
            color = SlateSurface,
            shape = RoundedCornerShape(10.dp),
            border = BorderStroke(1.2.dp, BullGreen.copy(alpha = 0.65f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(9.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                        CalloutNumBadge("3", TradeBlue)
                        Text("MonBroker-Demo", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = IceWhite)
                    }
                    Surface(color = BullGreen, shape = RoundedCornerShape(4.dp)) {
                        Text("DÉMO", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = DeepObsidian, modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp))
                    }
                }
                Text("Login : 50482910  •  Serveur : Demo-01", fontSize = 10.sp, color = MutedSlateText)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("1 000.00 USD", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = BullGreenBright)
                    Text("● Connecté", fontSize = 10.sp, color = BullGreenBright, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

@Composable
private fun Mt5Step2XauChartMockup() {
    PhoneFrameShell(
        appBarTitle = "Cotations & Graphique",
        accentColor = BullGreen,
        trailing = {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                CalloutNumBadge("1", TradeBlue)
                Icon(Icons.Default.Add, contentDescription = null, tint = TradeBlueBright, modifier = Modifier.size(16.dp))
            }
        }
    ) {
        // Ligne XAUUSD dans Cotations
        Surface(
            color = SlateSurface,
            shape = RoundedCornerShape(8.dp),
            border = BorderStroke(1.2.dp, TradeBlue.copy(alpha = 0.7f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("XAUUSD", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = IceWhite)
                    Text("Spread: 25  •  Gold vs USD", fontSize = 9.sp, color = MutedSlateText)
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Column(horizontalAlignment = Alignment.End) {
                        Text("BID", fontSize = 8.sp, color = MutedSlateText)
                        Text("2650.20", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = BearRedBright)
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text("ASK", fontSize = 8.sp, color = MutedSlateText)
                        Text("2650.45", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = BullGreenBright)
                    }
                }
            }
        }

        // Aperçu graphique sombre avec bougies vertes/rouges + ligne Ask
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(84.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(NightNavy)
                .border(1.dp, BorderNavy, RoundedCornerShape(10.dp))
                .padding(6.dp)
        ) {
            Canvas(modifier = Modifier.fillMaxWidth().height(72.dp)) {
                val w = size.width
                val h = size.height
                val dash = PathEffect.dashPathEffect(floatArrayOf(6f, 4f))
                val candles = listOf(
                    Triple(0.12f, 0.74f to 0.54f, true),
                    Triple(0.24f, 0.54f to 0.62f, false),
                    Triple(0.36f, 0.62f to 0.36f, true),
                    Triple(0.48f, 0.36f to 0.44f, false),
                    Triple(0.60f, 0.44f to 0.24f, true),
                    Triple(0.72f, 0.24f to 0.30f, false),
                    Triple(0.84f, 0.30f to 0.18f, true)
                )
                candles.forEach { (xf, body, isBull) ->
                    val cx = xf * w
                    val c = if (isBull) BullGreen else BearRed
                    val top = minOf(body.first, body.second) * h
                    val bot = maxOf(body.first, body.second) * h
                    drawLine(c, Offset(cx, (top - 8f).coerceAtLeast(2f)), Offset(cx, (bot + 8f).coerceAtMost(h - 2f)), 2.2f, cap = StrokeCap.Round)
                    drawRect(c, Offset(cx - 7f, top), Size(14f, (bot - top).coerceAtLeast(4f)))
                }
                // Ligne BID rouge + ASK bleue
                drawLine(BearRedBright, Offset(0f, h * 0.32f), Offset(w, h * 0.32f), 1.6f, pathEffect = dash)
                drawLine(TradeBlueBright, Offset(0f, h * 0.22f), Offset(w, h * 0.22f), 2f, pathEffect = dash)
            }
            Row(
                modifier = Modifier.align(Alignment.TopStart),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                CalloutNumBadge("2", BullGreen)
                MockupHintPill("Ligne Ask (Spread) ON", TradeBlueBright)
            }
        }

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            MockupHintPill("Chandeliers ✓", BullGreenBright)
            MockupHintPill("Fond sombre ✓", TradeBlueBright)
            MockupHintPill("Vert / Rouge ✓", IceWhite)
        }
    }
}

@Composable
private fun Mt5Step3FiveTabsMockup() {
    PhoneFrameShell(
        appBarTitle = "Trade • Positions actives",
        accentColor = TradeBlue,
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(SlateElevated)
                    .padding(horizontal = 4.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Mt5TabIcon("1", "Cotations", Icons.Default.SwapVert, false)
                Mt5TabIcon("2", "Graphique", Icons.Default.CandlestickChart, false)
                Mt5TabIcon("3", "Trade", Icons.Default.AccountBalanceWallet, true)
                Mt5TabIcon("4", "Historique", Icons.Default.History, false)
                Mt5TabIcon("5", "Messages", Icons.Default.Mail, false)
            }
        }
    ) {
        Surface(
            color = SlateSurface,
            shape = RoundedCornerShape(9.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(8.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Solde :", fontSize = 10.sp, color = MutedSlateText)
                    Text("1 000.00 USD", fontSize = 10.sp, color = IceWhite, fontWeight = FontWeight.Bold)
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Équité :", fontSize = 10.sp, color = MutedSlateText)
                    Text("1 012.40 USD", fontSize = 10.sp, color = BullGreenBright, fontWeight = FontWeight.Bold)
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Marge libre :", fontSize = 10.sp, color = MutedSlateText)
                    Text("985.60 USD", fontSize = 10.sp, color = TradeBlueBright, fontWeight = FontWeight.Bold)
                }
            }
        }
        Surface(
            color = BullGreenContainer.copy(alpha = 0.35f),
            shape = RoundedCornerShape(8.dp),
            border = BorderStroke(1.dp, BullGreen.copy(alpha = 0.55f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("XAUUSD  buy 0.01", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = IceWhite)
                    Text("2650.00 → 2662.40", fontSize = 9.sp, color = MutedSlateText)
                }
                Text("+12.40 $", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = BullGreenBright)
            }
        }
    }
}

@Composable
private fun Mt5TabIcon(num: String, label: String, icon: ImageVector, active: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Box {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (active) TradeBlueBright else MutedSlateText,
                modifier = Modifier.size(18.dp)
            )
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .size(11.dp)
                    .clip(CircleShape)
                    .background(if (active) BullGreen else TradeBlue),
                contentAlignment = Alignment.Center
            ) {
                Text(num, fontSize = 7.sp, fontWeight = FontWeight.Bold, color = if (active) DeepObsidian else IceWhite)
            }
        }
        Text(
            text = label,
            fontSize = 8.sp,
            color = if (active) TradeBlueBright else MutedSlateText,
            fontWeight = if (active) FontWeight.Bold else FontWeight.Normal,
            maxLines = 1
        )
    }
}

@Composable
private fun Mt5Step4OrderTicketMockup() {
    PhoneFrameShell(
        appBarTitle = "XAUUSD • Nouvel ordre",
        accentColor = BearRed
    ) {
        // ① Type d'ordre
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(7.dp))
                .background(SlateElevated)
                .border(1.dp, TradeBlue, RoundedCornerShape(7.dp))
                .padding(horizontal = 8.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                CalloutNumBadge("1", TradeBlue)
                Text("Exécution au marché", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = IceWhite)
            }
            Text("▾", fontSize = 12.sp, color = TradeBlueBright)
        }

        // ② Volume exact
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(7.dp))
                .background(SlateSurface)
                .border(1.dp, TradeBlueBright, RoundedCornerShape(7.dp))
                .padding(horizontal = 6.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("-0.1  -0.01", fontSize = 9.sp, color = MutedSlateText)
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                CalloutNumBadge("2", TradeBlue)
                Text("0.01 LOT", fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, color = IceWhite)
            }
            Text("+0.01  +0.1", fontSize = 9.sp, color = MutedSlateText)
        }

        // Prix Live Bid / Ask
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            Text("2650.20", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = BearRedBright)
            Text("2650.45", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TradeBlueBright)
        }

        // ③ SL & ④ TP
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(7.dp))
                    .background(BearRedContainer.copy(alpha = 0.35f))
                    .border(1.4.dp, BearRedBright, RoundedCornerShape(7.dp))
                    .padding(horizontal = 7.dp, vertical = 5.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                    CalloutNumBadge("3", BearRed)
                    Text("SL", fontSize = 9.sp, color = BearRedBright, fontWeight = FontWeight.Bold)
                }
                Text("2645.00", fontSize = 11.sp, color = IceWhite, fontWeight = FontWeight.Bold)
            }
            Row(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(7.dp))
                    .background(BullGreenContainer.copy(alpha = 0.35f))
                    .border(1.4.dp, BullGreenBright, RoundedCornerShape(7.dp))
                    .padding(horizontal = 7.dp, vertical = 5.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                    CalloutNumBadge("4", BullGreen)
                    Text("TP", fontSize = 9.sp, color = BullGreenBright, fontWeight = FontWeight.Bold)
                }
                Text("2662.00", fontSize = 11.sp, color = IceWhite, fontWeight = FontWeight.Bold)
            }
        }

        // ⑤ Boutons SELL / BUY
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(8.dp))
                    .background(BearRed)
                    .padding(vertical = 7.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("SELL by Market", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = IceWhite)
            }
            Row(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(8.dp))
                    .background(TradeBlue)
                    .padding(vertical = 7.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                CalloutNumBadge("5", BullGreen)
                Spacer(modifier = Modifier.width(4.dp))
                Text("BUY by Market", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = IceWhite)
            }
        }
    }
}

@Composable
private fun Mt5Step5ManagePositionMockup() {
    PhoneFrameShell(
        appBarTitle = "Appui long sur la position",
        accentColor = BullGreen
    ) {
        Surface(
            color = BullGreenContainer.copy(alpha = 0.3f),
            shape = RoundedCornerShape(8.dp),
            border = BorderStroke(1.dp, BullGreen.copy(alpha = 0.6f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("XAUUSD  buy 0.02  @ 2650.00", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = IceWhite)
                Text("+14.80 $", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = BullGreenBright)
            }
        }

        // Menu contextuel MT5
        Surface(
            color = SlateElevated,
            shape = RoundedCornerShape(10.dp),
            border = BorderStroke(1.dp, BorderNavy),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        CalloutNumBadge("1", BearRed)
                        Text("Clôturer la position", fontSize = 11.sp, color = IceWhite, fontWeight = FontWeight.SemiBold)
                    }
                    MockupHintPill("Partiel: 0.02→0.01", BearRedBright)
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        CalloutNumBadge("2", BullGreen)
                        Icon(Icons.Default.Edit, contentDescription = null, tint = BullGreenBright, modifier = Modifier.size(13.dp))
                        Text("Modifier la position", fontSize = 11.sp, color = IceWhite, fontWeight = FontWeight.SemiBold)
                    }
                    MockupHintPill("SL → 2650 (BE)", BullGreenBright)
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(6.dp))
                        .background(DeepObsidian)
                        .padding(horizontal = 8.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Icon(Icons.Default.CheckCircle, contentDescription = null, tint = BullGreenBright, modifier = Modifier.size(13.dp))
                    Text("Trade sécurisé : Break-Even actif (0 $ de risque)", fontSize = 10.sp, color = BullGreenBright, fontWeight = FontWeight.Medium)
                }
            }
        }
    }
}

// =============================================================================
// FREE CHART (TRADINGVIEW) MOBILE MOCKUPS (5 ÉTAPES)
// =============================================================================

@Composable
private fun FreeChartStep1SetupMockup() {
    PhoneFrameShell(
        appBarTitle = "OANDA:XAUUSD • H1",
        accentColor = TradeBlue,
        trailing = {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                CalloutNumBadge("1", TradeBlue)
                Icon(Icons.Default.Search, contentDescription = null, tint = TradeBlueBright, modifier = Modifier.size(15.dp))
            }
        }
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(74.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(NightNavy)
                .border(1.dp, BorderNavy, RoundedCornerShape(10.dp))
                .padding(6.dp)
        ) {
            Canvas(modifier = Modifier.fillMaxWidth().height(62.dp)) {
                val w = size.width
                val h = size.height
                val pts = listOf(0.80f, 0.64f, 0.70f, 0.45f, 0.50f, 0.25f, 0.16f)
                pts.forEachIndexed { idx, y ->
                    val x = w * (0.10f + idx * 0.13f)
                    val prev = if (idx == 0) 0.88f else pts[idx - 1]
                    val isBull = y < prev
                    val c = if (isBull) BullGreen else BearRed
                    val top = minOf(prev, y) * h
                    val bot = maxOf(prev, y) * h
                    drawLine(c, Offset(x, (top - 6f).coerceAtLeast(1f)), Offset(x, (bot + 6f).coerceAtMost(h - 1f)), 2f)
                    drawRect(c, Offset(x - 7f, top), Size(14f, (bot - top).coerceAtLeast(4f)))
                }
            }
            MockupHintPill("Mode sombre • Sans grille", BullGreenBright)
        }

        // Watchlist minimale
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            listOf("XAUUSD" to "2650.4", "DXY" to "106.2 −", "US10Y" to "4.31%").forEachIndexed { idx, (sym, price) ->
                Surface(
                    color = SlateSurface,
                    shape = RoundedCornerShape(7.dp),
                    border = BorderStroke(1.dp, if (idx == 0) BullGreen else BorderNavy),
                    modifier = Modifier.weight(1f)
                ) {
                    Column(modifier = Modifier.padding(6.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(sym, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = IceWhite)
                        Text(price, fontSize = 9.sp, color = if (idx == 0) BullGreenBright else TradeBlueBright)
                    }
                }
            }
        }
    }
}

@Composable
private fun FreeChartStep2MtfMockup() {
    PhoneFrameShell(
        appBarTitle = "Sélecteur Multi-Timeframe",
        accentColor = BullGreen
    ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            listOf(
                Triple("1", "D1 / H4", "Biais global"),
                Triple("2", "H1", "Zone clé"),
                Triple("3", "M15 / M5", "Signal")
            ).forEachIndexed { idx, (n, tf, role) ->
                val color = when (idx) {
                    0 -> TradeBlue
                    1 -> BullGreen
                    else -> BearRed
                }
                Surface(
                    color = color.copy(alpha = 0.16f),
                    shape = RoundedCornerShape(9.dp),
                    border = BorderStroke(1.2.dp, color),
                    modifier = Modifier.weight(1f)
                ) {
                    Column(
                        modifier = Modifier.padding(vertical = 7.dp, horizontal = 4.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        CalloutNumBadge(n, color)
                        Text(tf, fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, color = IceWhite)
                        Text(role, fontSize = 9.sp, color = CoolSlateText)
                    }
                }
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .background(SlateSurface)
                .padding(horizontal = 9.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("H4 Haussier", fontSize = 10.sp, color = TradeBlueBright, fontWeight = FontWeight.Bold)
            Text("  →  ", fontSize = 10.sp, color = MutedSlateText)
            Text("Zone Demand H1", fontSize = 10.sp, color = BullGreenBright, fontWeight = FontWeight.Bold)
            Text("  →  ", fontSize = 10.sp, color = MutedSlateText)
            Text("CHoCH M5", fontSize = 10.sp, color = BearRedBright, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun FreeChartStep3DrawingToolsMockup() {
    PhoneFrameShell(
        appBarTitle = "Barre Favoris (4 outils clés)",
        accentColor = TradeBlue
    ) {
        // Barre d'outils flottante Favoris
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(10.dp))
                .background(SlateElevated)
                .border(1.dp, TradeBlue.copy(alpha = 0.6f), RoundedCornerShape(10.dp))
                .padding(horizontal = 6.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            ToolFavChip("1", "Zone", Icons.Default.CropSquare, BullGreen)
            ToolFavChip("2", "Oblique", Icons.Default.ShowChart, TradeBlue)
            ToolFavChip("3", "Fibo", Icons.Default.Straighten, TradeBlueBright)
            ToolFavChip("4", "Pos. L/C", Icons.Default.CandlestickChart, BearRed)
        }

        // Aperçu outil Position Longue sur le graphique
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(82.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(NightNavy)
                .border(1.dp, BorderNavy, RoundedCornerShape(10.dp))
                .padding(6.dp)
        ) {
            Canvas(modifier = Modifier.fillMaxWidth().height(70.dp)) {
                val w = size.width
                val h = size.height
                // Boîte TP verte + Boîte SL rouge
                drawRect(BullGreen.copy(alpha = 0.25f), Offset(w * 0.42f, h * 0.12f), Size(w * 0.50f, h * 0.48f))
                drawRect(BearRed.copy(alpha = 0.25f), Offset(w * 0.42f, h * 0.60f), Size(w * 0.50f, h * 0.24f))
                drawLine(IceWhite, Offset(w * 0.42f, h * 0.60f), Offset(w * 0.92f, h * 0.60f), 1.8f)
                // Zone Demand (Rectangle)
                drawRect(TradeBlue.copy(alpha = 0.22f), Offset(w * 0.06f, h * 0.58f), Size(w * 0.34f, h * 0.22f))
                val p = Path().apply {
                    moveTo(w * 0.08f, h * 0.86f)
                    lineTo(w * 0.24f, h * 0.64f)
                    lineTo(w * 0.44f, h * 0.60f)
                    lineTo(w * 0.84f, h * 0.14f)
                }
                drawPath(p, BullGreenBright, style = Stroke(3f, cap = StrokeCap.Round))
            }
            Row(
                modifier = Modifier.align(Alignment.TopEnd),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                MockupHintPill("R:R 1:3.0 ✓", BullGreenBright)
            }
        }
    }
}

@Composable
private fun ToolFavChip(num: String, label: String, icon: ImageVector, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Box {
            Surface(color = color.copy(alpha = 0.2f), shape = RoundedCornerShape(7.dp), border = BorderStroke(1.dp, color)) {
                Icon(icon, contentDescription = null, tint = IceWhite, modifier = Modifier.padding(5.dp).size(15.dp))
            }
            Box(
                modifier = Modifier.align(Alignment.TopEnd).size(11.dp).clip(CircleShape).background(color),
                contentAlignment = Alignment.Center
            ) {
                Text(num, fontSize = 7.sp, fontWeight = FontWeight.Bold, color = if (color == BullGreen) DeepObsidian else IceWhite)
            }
        }
        Text(label, fontSize = 8.sp, color = CoolSlateText, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun FreeChartStep4IndicatorsMockup() {
    PhoneFrameShell(
        appBarTitle = "Indicateurs gratuits (2 / 2)",
        accentColor = BullGreen
    ) {
        // Liste des 2 indicateurs actifs avec œil
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .background(SlateSurface)
                .border(1.dp, BullGreen.copy(alpha = 0.6f), RoundedCornerShape(8.dp))
                .padding(horizontal = 8.dp, vertical = 5.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                CalloutNumBadge("1", BullGreen)
                Text("Multi EMA (9 / 21 / 50)", fontSize = 11.sp, color = IceWhite, fontWeight = FontWeight.Bold)
            }
            Icon(Icons.Default.Visibility, contentDescription = null, tint = BullGreenBright, modifier = Modifier.size(16.dp))
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .background(SlateSurface)
                .border(1.dp, TradeBlue.copy(alpha = 0.6f), RoundedCornerShape(8.dp))
                .padding(horizontal = 8.dp, vertical = 5.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                CalloutNumBadge("2", TradeBlue)
                Text("RSI (14) — Surachat 70 / 30", fontSize = 11.sp, color = IceWhite, fontWeight = FontWeight.Bold)
            }
            Icon(Icons.Default.Visibility, contentDescription = null, tint = TradeBlueBright, modifier = Modifier.size(16.dp))
        }

        // Mini oscillateur RSI
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(NightNavy)
                .padding(6.dp)
        ) {
            Canvas(modifier = Modifier.fillMaxWidth().height(36.dp)) {
                val w = size.width
                val h = size.height
                val dash = PathEffect.dashPathEffect(floatArrayOf(5f, 4f))
                drawLine(BearRed.copy(alpha = 0.6f), Offset(0f, h * 0.25f), Offset(w, h * 0.25f), 1.2f, pathEffect = dash)
                drawLine(BullGreen.copy(alpha = 0.6f), Offset(0f, h * 0.78f), Offset(w, h * 0.78f), 1.2f, pathEffect = dash)
                val path = Path().apply {
                    moveTo(0f, h * 0.60f)
                    lineTo(w * 0.22f, h * 0.80f)
                    lineTo(w * 0.45f, h * 0.48f)
                    lineTo(w * 0.72f, h * 0.22f)
                    lineTo(w * 0.96f, h * 0.35f)
                }
                drawPath(path, TradeBlueBright, style = Stroke(2.4f, cap = StrokeCap.Round))
            }
        }
    }
}

@Composable
private fun FreeChartStep5BridgeMockup() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        // Téléphone gauche : Free Chart
        Surface(
            color = DeepObsidian,
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.3.dp, BullGreen),
            modifier = Modifier.weight(1f)
        ) {
            Column(modifier = Modifier.padding(8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("FREE CHART", fontSize = 9.sp, fontWeight = FontWeight.ExtraBold, color = BullGreenBright)
                Text("XAUUSD: 2650.40", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = IceWhite)
                Text("SL : 2645.40", fontSize = 9.sp, color = BearRedBright)
                Text("TP : 2665.40", fontSize = 9.sp, color = BullGreenBright)
                MockupHintPill("R:R = 1:3.0 ✓", BullGreenBright)
            }
        }

        // Flèche d'écart de prix
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = TradeBlueBright, modifier = Modifier.size(18.dp))
            Text("Δ +0.20$", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = TradeBlueBright)
        }

        // Téléphone droit : MT5
        Surface(
            color = DeepObsidian,
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.3.dp, TradeBlue),
            modifier = Modifier.weight(1f)
        ) {
            Column(modifier = Modifier.padding(8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("MT5 MOBILE", fontSize = 9.sp, fontWeight = FontWeight.ExtraBold, color = TradeBlueBright)
                Text("XAUUSD: 2650.60", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = IceWhite)
                Text("SL : 2645.60", fontSize = 9.sp, color = BearRedBright)
                Text("TP : 2665.60", fontSize = 9.sp, color = BullGreenBright)
                MockupHintPill("Lot 0.01 • BUY", TradeBlueBright)
            }
        }
    }
}

@Composable
fun PlatformMockupFullscreenDialog(
    isMt5: Boolean,
    step: GuideStep,
    onDismiss: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(DeepObsidian.copy(alpha = 0.98f))
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        AccentPill(
                            text = if (isMt5) "METATRADER 5 MOBILE • ÉTAPE ${step.number}" else "FREE CHART MOBILE • ÉTAPE ${step.number}",
                            tone = step.tone
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(step.title, style = MaterialTheme.typography.headlineSmall, color = IceWhite)
                    }
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(SlateSurface)
                            .border(1.dp, BorderNavy, CircleShape)
                            .testTag("close_guide_mockup_dialog")
                    ) {
                        Icon(Icons.Default.Close, contentDescription = "Fermer l'aperçu", tint = IceWhite)
                    }
                }

                PlatformStepMockup(
                    isMt5 = isMt5,
                    stepNumber = step.number,
                    onClick = null
                )

                Surface(
                    color = SlateSurface,
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, step.tone.primaryColor().copy(alpha = 0.45f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text("Actions exactes sur mobile :", style = MaterialTheme.typography.titleSmall, color = IceWhite)
                        step.actions.forEach { act ->
                            Text("› $act", style = MaterialTheme.typography.bodySmall, color = CoolSlateText)
                        }
                    }
                }
            }
        }
    }
}
