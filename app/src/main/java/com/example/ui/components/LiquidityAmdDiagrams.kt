package com.example.ui.components

import android.graphics.Paint
import android.graphics.Typeface
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Schedule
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
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.LiquidityAmdData
import com.example.data.LiquidityAmdDiagramType
import com.example.data.LiquidityAmdGuide
import com.example.ui.theme.BearRed
import com.example.ui.theme.BearRedBright
import com.example.ui.theme.BorderNavy
import com.example.ui.theme.BullGreen
import com.example.ui.theme.BullGreenBright
import com.example.ui.theme.DeepObsidian
import com.example.ui.theme.GridLineDark
import com.example.ui.theme.IceWhite
import com.example.ui.theme.MutedSlateText
import com.example.ui.theme.SlateElevated
import com.example.ui.theme.SlateSurface
import com.example.ui.theme.TradeBlue
import com.example.ui.theme.TradeBlueBright
import kotlin.math.max
import kotlin.math.min

private data class LiqCandle(
    val xFrac: Float,
    val open: Float,
    val high: Float,
    val low: Float,
    val close: Float
)

private fun DrawScope.liqText(
    text: String,
    x: Float,
    y: Float,
    color: Color,
    sizePx: Float = 18f,
    align: Paint.Align = Paint.Align.CENTER
) {
    val p = Paint().apply {
        this.color = color.toArgb()
        textSize = sizePx
        textAlign = align
        isAntiAlias = true
        typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
    }
    drawContext.canvas.nativeCanvas.drawText(text, x, y, p)
}

private fun DrawScope.liqPill(
    text: String,
    cx: Float,
    cy: Float,
    bg: Color,
    fg: Color,
    sizePx: Float = 15f
) {
    val p = Paint().apply {
        color = fg.toArgb()
        textSize = sizePx
        textAlign = Paint.Align.CENTER
        isAntiAlias = true
        typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
    }
    val tw = p.measureText(text)
    val hw = tw / 2f + 10f
    val rh = sizePx + 10f
    drawRoundRect(
        color = bg,
        topLeft = Offset(cx - hw, cy - rh / 2f),
        size = Size(hw * 2f, rh),
        cornerRadius = CornerRadius(9f, 9f)
    )
    drawContext.canvas.nativeCanvas.drawText(text, cx, cy + sizePx * 0.35f, p)
}

private fun DrawScope.liqCandle(c: LiqCandle, bw: Float, border: Color? = null) {
    val w = size.width
    val h = size.height
    val cx = c.xFrac * w
    val isBull = c.close < c.open
    val color = if (isBull) BullGreen else BearRed
    drawLine(color, Offset(cx, c.high * h), Offset(cx, c.low * h), 3f, cap = StrokeCap.Round)
    val top = min(c.open, c.close) * h
    val bottom = max(c.open, c.close) * h
    drawRect(color, Offset(cx - bw / 2f, top), Size(bw, (bottom - top).coerceAtLeast(4f)))
    if (border != null) {
        drawRect(
            border,
            Offset(cx - bw / 2f - 2f, top - 2f),
            Size(bw + 4f, (bottom - top).coerceAtLeast(4f) + 4f),
            style = Stroke(2.2f)
        )
    }
}

@Composable
fun LiquidityAmdDiagram(
    type: LiquidityAmdDiagramType,
    height: Dp = 218.dp,
    onClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .clip(RoundedCornerShape(16.dp))
            .background(DeepObsidian)
            .border(1.dp, BorderNavy, RoundedCornerShape(16.dp))
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
            .padding(horizontal = 8.dp, vertical = 6.dp)
    ) {
        Canvas(modifier = Modifier.fillMaxWidth().height(height - 12.dp)) {
            val w = size.width
            val h = size.height
            val dash = PathEffect.dashPathEffect(floatArrayOf(8f, 5f))
            val bw = (w / 24f).coerceIn(12f, 22f)

            for (i in 1..4) {
                val y = h * i / 5f
                drawLine(GridLineDark, Offset(0f, y), Offset(w, y), 1f)
            }

            when (type) {
                LiquidityAmdDiagramType.BSL_SSL_EQUAL -> {
                    // BSL (EQH) en haut & SSL (EQL) en bas
                    drawLine(BearRedBright, Offset(w * 0.08f, h * 0.25f), Offset(w * 0.92f, h * 0.25f), 2f, pathEffect = dash)
                    drawLine(BullGreenBright, Offset(w * 0.08f, h * 0.72f), Offset(w * 0.92f, h * 0.72f), 2f, pathEffect = dash)
                    drawRect(BearRed.copy(alpha = 0.14f), Offset(w * 0.08f, h * 0.10f), Size(w * 0.84f, h * 0.15f))
                    drawRect(BullGreen.copy(alpha = 0.14f), Offset(w * 0.08f, h * 0.72f), Size(w * 0.84f, h * 0.16f))

                    listOf(
                        LiqCandle(0.14f, 0.56f, 0.25f, 0.60f, 0.30f), // EQH 1
                        LiqCandle(0.24f, 0.30f, 0.28f, 0.72f, 0.68f), // EQL 1
                        LiqCandle(0.35f, 0.68f, 0.25f, 0.70f, 0.32f), // EQH 2
                        LiqCandle(0.46f, 0.32f, 0.30f, 0.72f, 0.66f), // EQL 2
                        LiqCandle(0.58f, 0.66f, 0.62f, 0.88f, 0.69f), // SWEEP SSL !
                        LiqCandle(0.70f, 0.69f, 0.38f, 0.71f, 0.40f),
                        LiqCandle(0.82f, 0.40f, 0.16f, 0.42f, 0.20f)  // Cible BSL !
                    ).forEachIndexed { idx, c ->
                        liqCandle(c, bw, if (idx == 4) TradeBlueBright else null)
                    }

                    liqPill("BSL $$$ (EQH)", w * 0.26f, h * 0.14f, BearRed, IceWhite, 15f)
                    liqPill("SSL $$$ (EQL)", w * 0.26f, h * 0.82f, BullGreen, DeepObsidian, 15f)
                    liqPill("SWEEP !", w * 0.58f, h * 0.93f, TradeBlue, IceWhite, 15f)
                    liqPill("TP BSL", w * 0.82f, h * 0.10f, BullGreen, DeepObsidian, 15f)
                }

                LiquidityAmdDiagramType.INDUCEMENT_IDM -> {
                    // Vrai OB tout en bas (0.72 - 0.86)
                    drawRect(BullGreen.copy(alpha = 0.24f), Offset(w * 0.12f, h * 0.72f), Size(w * 0.82f, h * 0.14f))
                    // Ligne IDM (appât) à 0.46
                    drawLine(BearRedBright, Offset(w * 0.38f, h * 0.46f), Offset(w * 0.68f, h * 0.46f), 2f, pathEffect = dash)
                    // Ligne BOS en haut
                    drawLine(TradeBlueBright, Offset(w * 0.16f, h * 0.24f), Offset(w * 0.42f, h * 0.24f), 1.8f, pathEffect = dash)

                    listOf(
                        LiqCandle(0.14f, 0.76f, 0.72f, 0.86f, 0.82f), // Vrai OB !
                        LiqCandle(0.24f, 0.82f, 0.30f, 0.84f, 0.32f),
                        LiqCandle(0.34f, 0.32f, 0.20f, 0.36f, 0.22f), // BOS
                        LiqCandle(0.44f, 0.22f, 0.20f, 0.46f, 0.42f), // Creux IDM (appât)
                        LiqCandle(0.54f, 0.42f, 0.28f, 0.44f, 0.32f), // Faux rebond
                        LiqCandle(0.64f, 0.32f, 0.30f, 0.62f, 0.58f), // Casse l'IDM !
                        LiqCandle(0.73f, 0.58f, 0.55f, 0.78f, 0.73f), // Touche le VRAI OB !
                        LiqCandle(0.83f, 0.73f, 0.30f, 0.75f, 0.34f), // Explosion
                        LiqCandle(0.92f, 0.34f, 0.10f, 0.36f, 0.12f)
                    ).forEachIndexed { idx, c ->
                        liqCandle(c, bw, if (idx == 0 || idx == 6) BullGreenBright else null)
                    }

                    liqText("BOS", w * 0.28f, h * 0.18f, TradeBlueBright, 16f)
                    liqPill("IDM $$$ (Appât)", w * 0.49f, h * 0.54f, BearRed, IceWhite, 14f)
                    liqPill("VRAI OB", w * 0.22f, h * 0.92f, BullGreen, DeepObsidian, 15f)
                    liqPill("ENTRÉE", w * 0.74f, h * 0.88f, TradeBlue, IceWhite, 15f)
                }

                LiquidityAmdDiagramType.TRENDLINE_LIQUIDITY -> {
                    // Zone OB sous la trendline
                    drawRect(BullGreen.copy(alpha = 0.22f), Offset(w * 0.10f, h * 0.78f), Size(w * 0.84f, h * 0.14f))
                    // Trendline diagonale avec 3 touches
                    drawLine(BearRedBright, Offset(w * 0.12f, h * 0.76f), Offset(w * 0.66f, h * 0.26f), 2.6f, pathEffect = dash)

                    listOf(
                        LiqCandle(0.14f, 0.78f, 0.68f, 0.86f, 0.70f),
                        LiqCandle(0.25f, 0.62f, 0.46f, 0.66f, 0.48f), // Touche 1
                        LiqCandle(0.36f, 0.52f, 0.34f, 0.55f, 0.36f), // Touche 2
                        LiqCandle(0.47f, 0.41f, 0.24f, 0.44f, 0.27f), // Touche 3
                        LiqCandle(0.58f, 0.27f, 0.25f, 0.56f, 0.52f), // Cassure stops !
                        LiqCandle(0.68f, 0.52f, 0.49f, 0.83f, 0.78f), // Sweep OB !
                        LiqCandle(0.79f, 0.78f, 0.36f, 0.80f, 0.38f), // Explosion
                        LiqCandle(0.90f, 0.38f, 0.10f, 0.40f, 0.14f)
                    ).forEachIndexed { idx, c ->
                        liqCandle(c, bw, if (idx == 5) BullGreenBright else null)
                    }

                    liqText("1", w * 0.25f, h * 0.74f, BearRedBright, 16f)
                    liqText("2", w * 0.36f, h * 0.63f, BearRedBright, 16f)
                    liqText("3 ($$$)", w * 0.47f, h * 0.53f, BearRedBright, 16f)
                    liqPill("SWEEP OBLIQUE", w * 0.66f, h * 0.92f, BearRed, IceWhite, 14f)
                    liqPill("TP", w * 0.90f, h * 0.08f, BullGreen, DeepObsidian, 15f)
                }

                LiquidityAmdDiagramType.SESSION_ASIAN_PDH -> {
                    // Boîte session asiatique (00h–07h)
                    drawRect(TradeBlue.copy(alpha = 0.20f), Offset(w * 0.06f, h * 0.36f), Size(w * 0.36f, h * 0.28f))
                    drawRect(TradeBlueBright, Offset(w * 0.06f, h * 0.36f), Size(w * 0.36f, h * 0.28f), style = Stroke(1.8f))
                    // Prolongation Asian High / Low
                    drawLine(BearRedBright, Offset(w * 0.42f, h * 0.36f), Offset(w * 0.94f, h * 0.36f), 1.6f, pathEffect = dash)
                    drawLine(BullGreenBright, Offset(w * 0.42f, h * 0.64f), Offset(w * 0.94f, h * 0.64f), 1.6f, pathEffect = dash)

                    listOf(
                        LiqCandle(0.12f, 0.50f, 0.40f, 0.60f, 0.46f),
                        LiqCandle(0.20f, 0.46f, 0.36f, 0.56f, 0.54f),
                        LiqCandle(0.28f, 0.54f, 0.42f, 0.64f, 0.48f),
                        LiqCandle(0.36f, 0.48f, 0.38f, 0.58f, 0.52f),
                        // Londres : Sweep Asian Low !
                        LiqCandle(0.49f, 0.52f, 0.50f, 0.84f, 0.60f),
                        LiqCandle(0.60f, 0.60f, 0.44f, 0.63f, 0.46f), // Réintégration
                        LiqCandle(0.71f, 0.46f, 0.28f, 0.48f, 0.30f),
                        LiqCandle(0.83f, 0.30f, 0.14f, 0.32f, 0.18f)  // Cible Asian High + PDH
                    ).forEachIndexed { idx, c ->
                        liqCandle(c, bw, if (idx == 4) BearRedBright else null)
                    }

                    liqPill("ASIE 00h–07h", w * 0.24f, h * 0.27f, TradeBlue, IceWhite, 14f)
                    liqText("Asian High (TP)", w * 0.72f, h * 0.44f, BullGreenBright, 15f)
                    liqText("Asian Low", w * 0.70f, h * 0.73f, MutedSlateText, 15f)
                    liqPill("LDN SWEEP", w * 0.49f, h * 0.92f, BearRed, IceWhite, 14f)
                }

                LiquidityAmdDiagramType.INTERNAL_EXTERNAL -> {
                    // ERL High / Low externes
                    drawLine(BearRedBright, Offset(w * 0.08f, h * 0.16f), Offset(w * 0.94f, h * 0.16f), 2f, pathEffect = dash)
                    drawLine(BullGreenBright, Offset(w * 0.08f, h * 0.84f), Offset(w * 0.94f, h * 0.84f), 2f, pathEffect = dash)
                    // Zone IRL (FVG interne)
                    drawRect(TradeBlue.copy(alpha = 0.26f), Offset(w * 0.32f, h * 0.48f), Size(w * 0.50f, h * 0.16f))

                    val path = Path().apply {
                        moveTo(w * 0.12f, h * 0.84f)
                        lineTo(w * 0.36f, h * 0.16f) // ERL 1
                        lineTo(w * 0.58f, h * 0.56f) // IRL (FVG)
                        lineTo(w * 0.86f, h * 0.14f) // ERL 2
                    }
                    drawPath(path, BullGreenBright, style = Stroke(4f, cap = StrokeCap.Round))
                    drawCircle(BearRedBright, 8f, Offset(w * 0.36f, h * 0.16f))
                    drawCircle(TradeBlueBright, 8f, Offset(w * 0.58f, h * 0.56f))
                    drawCircle(BullGreenBright, 8f, Offset(w * 0.86f, h * 0.14f))

                    liqPill("ERL (Swing High)", w * 0.36f, h * 0.08f, BearRed, IceWhite, 14f)
                    liqPill("IRL (FVG / OB)", w * 0.58f, h * 0.69f, TradeBlue, IceWhite, 14f)
                    liqPill("ERL (Cible)", w * 0.84f, h * 0.08f, BullGreen, DeepObsidian, 14f)
                    liqText("ERL (Swing Low)", w * 0.24f, h * 0.93f, BullGreenBright, 15f)
                    liqText("IRL → ERL → IRL → ERL", w * 0.72f, h * 0.93f, IceWhite, 15f)
                }

                LiquidityAmdDiagramType.AMD_BULLISH -> {
                    // A = Accumulation
                    drawRect(TradeBlue.copy(alpha = 0.20f), Offset(w * 0.05f, h * 0.44f), Size(w * 0.28f, h * 0.20f))
                    drawRect(TradeBlueBright, Offset(w * 0.05f, h * 0.44f), Size(w * 0.28f, h * 0.20f), style = Stroke(1.6f))
                    // M = Manipulation (Judas Swing baissier)
                    drawRect(BearRed.copy(alpha = 0.16f), Offset(w * 0.33f, h * 0.64f), Size(w * 0.20f, h * 0.24f))
                    // D = Distribution (forte hausse)
                    drawRect(BullGreen.copy(alpha = 0.14f), Offset(w * 0.53f, h * 0.10f), Size(w * 0.42f, h * 0.54f))

                    listOf(
                        LiqCandle(0.11f, 0.54f, 0.46f, 0.60f, 0.50f),
                        LiqCandle(0.19f, 0.50f, 0.44f, 0.62f, 0.58f),
                        LiqCandle(0.27f, 0.58f, 0.48f, 0.63f, 0.52f),
                        // Manipulation !
                        LiqCandle(0.39f, 0.52f, 0.50f, 0.84f, 0.80f),
                        LiqCandle(0.48f, 0.80f, 0.60f, 0.86f, 0.62f), // Rejet bas !
                        // Distribution !
                        LiqCandle(0.58f, 0.62f, 0.36f, 0.64f, 0.38f),
                        LiqCandle(0.69f, 0.38f, 0.24f, 0.40f, 0.26f),
                        LiqCandle(0.80f, 0.26f, 0.14f, 0.28f, 0.18f),
                        LiqCandle(0.90f, 0.18f, 0.08f, 0.20f, 0.10f)
                    ).forEachIndexed { idx, c ->
                        liqCandle(c, bw, if (idx == 4) BearRedBright else if (idx == 5) BullGreenBright else null)
                    }

                    liqPill("A: ACCUMULATION", w * 0.19f, h * 0.36f, TradeBlue, IceWhite, 13f)
                    liqPill("M: JUDAS SWING", w * 0.43f, h * 0.93f, BearRed, IceWhite, 13f)
                    liqPill("D: DISTRIBUTION", w * 0.74f, h * 0.08f, BullGreen, DeepObsidian, 14f)
                    liqText("SL", w * 0.48f, h * 0.78f, BearRedBright, 15f)
                }

                LiquidityAmdDiagramType.AMD_BEARISH -> {
                    // A = Accumulation
                    drawRect(TradeBlue.copy(alpha = 0.20f), Offset(w * 0.05f, h * 0.36f), Size(w * 0.28f, h * 0.20f))
                    drawRect(TradeBlueBright, Offset(w * 0.05f, h * 0.36f), Size(w * 0.28f, h * 0.20f), style = Stroke(1.6f))
                    // M = Manipulation (Judas Swing haussier)
                    drawRect(BearRed.copy(alpha = 0.16f), Offset(w * 0.33f, h * 0.12f), Size(w * 0.20f, h * 0.24f))
                    // D = Distribution (forte baisse)
                    drawRect(BearRed.copy(alpha = 0.12f), Offset(w * 0.53f, h * 0.36f), Size(w * 0.42f, h * 0.54f))

                    listOf(
                        LiqCandle(0.11f, 0.46f, 0.40f, 0.54f, 0.50f),
                        LiqCandle(0.19f, 0.50f, 0.38f, 0.56f, 0.42f),
                        LiqCandle(0.27f, 0.42f, 0.37f, 0.52f, 0.48f),
                        // Manipulation !
                        LiqCandle(0.39f, 0.48f, 0.16f, 0.50f, 0.20f),
                        LiqCandle(0.48f, 0.20f, 0.14f, 0.40f, 0.38f), // Rejet haut !
                        // Distribution !
                        LiqCandle(0.58f, 0.38f, 0.36f, 0.64f, 0.62f),
                        LiqCandle(0.69f, 0.62f, 0.60f, 0.76f, 0.74f),
                        LiqCandle(0.80f, 0.74f, 0.72f, 0.86f, 0.82f),
                        LiqCandle(0.90f, 0.82f, 0.80f, 0.92f, 0.90f)
                    ).forEachIndexed { idx, c ->
                        liqCandle(c, bw, if (idx == 4) BearRedBright else null)
                    }

                    liqPill("A: ACCUMULATION", w * 0.19f, h * 0.65f, TradeBlue, IceWhite, 13f)
                    liqPill("M: JUDAS SWING", w * 0.43f, h * 0.08f, BearRed, IceWhite, 13f)
                    liqPill("D: DISTRIBUTION", w * 0.74f, h * 0.93f, BearRed, IceWhite, 14f)
                }
            }
        }

        if (onClick != null) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(4.dp)
                    .clip(CircleShape)
                    .background(SlateSurface.copy(alpha = 0.85f))
                    .border(1.dp, BorderNavy, CircleShape)
                    .padding(5.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.ZoomIn,
                    contentDescription = "Agrandir le schéma",
                    tint = TradeBlueBright,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

@Composable
fun AmdSessionTimelineCard(modifier: Modifier = Modifier) {
    TerminalCard(
        modifier = modifier,
        borderColor = TradeBlue.copy(alpha = 0.55f)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(Icons.Default.Schedule, contentDescription = null, tint = TradeBlueBright)
                Column {
                    Text("Horaires AMD sur XAUUSD (GMT)", style = MaterialTheme.typography.titleMedium, color = IceWhite)
                    Text("Où se déroulent Accumulation, Manipulation et Distribution", style = MaterialTheme.typography.labelSmall, color = MutedSlateText)
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                LiquidityAmdData.amdSessionsTimeline.forEach { phase ->
                    Surface(
                        color = phase.tone.containerColor().copy(alpha = 0.42f),
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, phase.tone.primaryColor().copy(alpha = 0.45f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(10.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(phase.tone.primaryColor()),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = phase.letter,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = if (phase.letter == "D") DeepObsidian else IceWhite,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(phase.title, style = MaterialTheme.typography.titleSmall, color = IceWhite)
                                    Text(phase.gmtWindow, style = MaterialTheme.typography.labelSmall, color = phase.tone.brightColor())
                                }
                                Text(phase.detail, style = MaterialTheme.typography.bodySmall, color = IceWhite.copy(alpha = 0.9f))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SweepVsRealBreakoutDiagram(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Surface(
            color = BearRed.copy(alpha = 0.10f),
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, BearRed.copy(alpha = 0.55f)),
            modifier = Modifier.weight(1f)
        ) {
            Column(
                modifier = Modifier.padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                    Icon(Icons.Default.Cancel, contentDescription = null, tint = BearRedBright, modifier = Modifier.size(16.dp))
                    Text("VRAIE CASSURE", style = MaterialTheme.typography.labelLarge, color = BearRedBright)
                }
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(92.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(DeepObsidian)
                ) {
                    val w = size.width
                    val h = size.height
                    val dash = PathEffect.dashPathEffect(floatArrayOf(6f, 4f))
                    drawLine(TradeBlueBright, Offset(w * 0.08f, h * 0.50f), Offset(w * 0.92f, h * 0.50f), 1.8f, pathEffect = dash)
                    liqCandle(LiqCandle(0.22f, 0.34f, 0.30f, 0.50f, 0.44f), 13f)
                    liqCandle(LiqCandle(0.42f, 0.44f, 0.42f, 0.72f, 0.68f), 13f)
                    liqCandle(LiqCandle(0.62f, 0.68f, 0.54f, 0.72f, 0.66f), 13f)
                    liqCandle(LiqCandle(0.82f, 0.66f, 0.64f, 0.90f, 0.86f), 13f)
                    liqText("Clôture loin", w * 0.56f, h * 0.93f, BearRedBright, 14f)
                }
                Text("Corps clôture sous le niveau, continue.", style = MaterialTheme.typography.labelSmall, color = MutedSlateText)
            }
        }

        Surface(
            color = BullGreen.copy(alpha = 0.10f),
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, BullGreen.copy(alpha = 0.55f)),
            modifier = Modifier.weight(1f)
        ) {
            Column(
                modifier = Modifier.padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                    Icon(Icons.Default.CheckCircle, contentDescription = null, tint = BullGreenBright, modifier = Modifier.size(16.dp))
                    Text("SWEEP (PIÈGE)", style = MaterialTheme.typography.labelLarge, color = BullGreenBright)
                }
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(92.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(DeepObsidian)
                ) {
                    val w = size.width
                    val h = size.height
                    val dash = PathEffect.dashPathEffect(floatArrayOf(6f, 4f))
                    drawLine(TradeBlueBright, Offset(w * 0.08f, h * 0.58f), Offset(w * 0.92f, h * 0.58f), 1.8f, pathEffect = dash)
                    liqCandle(LiqCandle(0.22f, 0.42f, 0.36f, 0.58f, 0.48f), 13f)
                    liqCandle(LiqCandle(0.45f, 0.48f, 0.44f, 0.88f, 0.46f), 13f, BullGreenBright)
                    liqCandle(LiqCandle(0.66f, 0.46f, 0.24f, 0.48f, 0.28f), 13f)
                    liqCandle(LiqCandle(0.84f, 0.28f, 0.12f, 0.30f, 0.16f), 13f)
                    liqText("Mèche + rejet", w * 0.58f, h * 0.93f, BullGreenBright, 14f)
                }
                Text("Balaye les stops puis réintègre vite.", style = MaterialTheme.typography.labelSmall, color = MutedSlateText)
            }
        }
    }
}

@Composable
fun LiquidityAmdFullscreenDialog(
    guide: LiquidityAmdGuide,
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
                        AccentPill(text = "${guide.category} • ${guide.badge}", tone = guide.tone)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(guide.title, style = MaterialTheme.typography.headlineSmall, color = IceWhite)
                    }
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(SlateSurface)
                            .border(1.dp, BorderNavy, CircleShape)
                            .testTag("close_liq_dialog_button")
                    ) {
                        Icon(Icons.Default.Close, contentDescription = "Fermer le schéma", tint = IceWhite)
                    }
                }

                LiquidityAmdDiagram(type = guide.type, height = 272.dp)

                Surface(
                    color = SlateElevated,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = guide.diagramLegend,
                        style = MaterialTheme.typography.labelMedium,
                        color = guide.tone.brightColor(),
                        modifier = Modifier.padding(12.dp)
                    )
                }

                Surface(
                    color = SlateSurface,
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, guide.tone.primaryColor().copy(alpha = 0.45f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text("En résumé simple", style = MaterialTheme.typography.titleSmall, color = IceWhite)
                        Text(guide.simpleAnalogy, style = MaterialTheme.typography.bodySmall, color = MutedSlateText)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text("Entrée : ${guide.entryRule}", style = MaterialTheme.typography.bodySmall, color = TradeBlueBright)
                        Text("Stop-Loss : ${guide.stopLossRule}", style = MaterialTheme.typography.bodySmall, color = BearRedBright)
                        Text("Take-Profit : ${guide.takeProfitRule} (R:R ${guide.typicalRr})", style = MaterialTheme.typography.bodySmall, color = BullGreenBright)
                    }
                }
            }
        }
    }
}
