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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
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
import com.example.data.OrderBlockGuide
import com.example.data.OrderBlockType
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

private data class SimpleCandle(
    val xFrac: Float,
    val open: Float,   // 0f = top, 1f = bottom
    val high: Float,
    val low: Float,
    val close: Float
)

private fun DrawScope.drawLabel(
    text: String,
    x: Float,
    y: Float,
    color: Color,
    sizePx: Float = 24f,
    align: Paint.Align = Paint.Align.CENTER,
    bold: Boolean = true
) {
    val paint = Paint().apply {
        this.color = color.toArgb()
        textSize = sizePx
        textAlign = align
        isAntiAlias = true
        typeface = Typeface.create(Typeface.DEFAULT, if (bold) Typeface.BOLD else Typeface.NORMAL)
    }
    drawContext.canvas.nativeCanvas.drawText(text, x, y, paint)
}

private fun DrawScope.drawPillLabel(
    text: String,
    cx: Float,
    cy: Float,
    bgColor: Color,
    textColor: Color,
    sizePx: Float = 21f
) {
    val paint = Paint().apply {
        color = textColor.toArgb()
        textSize = sizePx
        textAlign = Paint.Align.CENTER
        isAntiAlias = true
        typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
    }
    val textW = paint.measureText(text)
    val padX = 12f
    val padY = 6f
    val halfW = textW / 2f + padX
    val rectH = sizePx + padY * 2f
    drawRoundRect(
        color = bgColor,
        topLeft = Offset(cx - halfW, cy - rectH / 2f),
        size = Size(halfW * 2f, rectH),
        cornerRadius = androidx.compose.ui.geometry.CornerRadius(10f, 10f)
    )
    drawContext.canvas.nativeCanvas.drawText(text, cx, cy + sizePx * 0.35f, paint)
}

private fun DrawScope.drawCandle(c: SimpleCandle, bodyWidthPx: Float, highlightColor: Color? = null) {
    val w = size.width
    val h = size.height
    val cx = c.xFrac * w
    val isBull = c.close < c.open // smaller Y = higher price
    val color = if (isBull) BullGreen else BearRed

    // Wick
    drawLine(
        color = color,
        start = Offset(cx, c.high * h),
        end = Offset(cx, c.low * h),
        strokeWidth = 3f,
        cap = StrokeCap.Round
    )
    // Body
    val top = min(c.open, c.close) * h
    val bottom = max(c.open, c.close) * h
    drawRect(
        color = color,
        topLeft = Offset(cx - bodyWidthPx / 2f, top),
        size = Size(bodyWidthPx, (bottom - top).coerceAtLeast(4f))
    )
    if (highlightColor != null) {
        drawRect(
            color = highlightColor,
            topLeft = Offset(cx - bodyWidthPx / 2f - 2f, top - 2f),
            size = Size(bodyWidthPx + 4f, (bottom - top).coerceAtLeast(4f) + 4f),
            style = Stroke(2.4f)
        )
    }
}

@Composable
fun OrderBlockDiagram(
    type: OrderBlockType,
    height: Dp = 212.dp,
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
            val dash = PathEffect.dashPathEffect(floatArrayOf(9f, 6f))
            val bw = (w / 24f).coerceIn(12f, 22f)

            // Grille discrète
            for (i in 1..4) {
                val y = h * i / 5f
                drawLine(GridLineDark, Offset(0f, y), Offset(w, y), 1f)
            }

            when (type) {
                OrderBlockType.BULLISH_OB -> {
                    // Ancien sommet à casser (BOS)
                    drawLine(TradeBlueBright.copy(alpha = 0.85f), Offset(w * 0.08f, h * 0.34f), Offset(w * 0.60f, h * 0.34f), 2.2f, pathEffect = dash)
                    drawPillLabel("BOS", w * 0.44f, h * 0.27f, TradeBlue.copy(alpha = 0.85f), IceWhite)

                    // Zone OB Haussier (prolongée à droite)
                    drawRect(BullGreen.copy(alpha = 0.20f), Offset(w * 0.26f, h * 0.60f), Size(w * 0.66f, h * 0.18f))
                    drawLine(BullGreenBright, Offset(w * 0.26f, h * 0.60f), Offset(w * 0.92f, h * 0.60f), 2f)
                    drawLine(BearRed, Offset(w * 0.26f, h * 0.78f), Offset(w * 0.92f, h * 0.78f), 2f, pathEffect = dash)

                    // Zone FVG entre bougie OB et bougie 3
                    drawRect(TradeBlue.copy(alpha = 0.20f), Offset(w * 0.36f, h * 0.42f), Size(w * 0.30f, h * 0.14f))
                    drawLabel("FVG", w * 0.56f, h * 0.51f, TradeBlueBright, 20f)

                    // Bougies
                    listOf(
                        SimpleCandle(0.10f, 0.52f, 0.44f, 0.58f, 0.48f),
                        SimpleCandle(0.18f, 0.48f, 0.34f, 0.52f, 0.38f), // Sommet initial
                        SimpleCandle(0.24f, 0.38f, 0.36f, 0.59f, 0.56f),
                        SimpleCandle(0.32f, 0.60f, 0.56f, 0.78f, 0.74f), // OB Rouge !
                        SimpleCandle(0.41f, 0.74f, 0.38f, 0.75f, 0.42f), // Impulsion verte
                        SimpleCandle(0.49f, 0.42f, 0.22f, 0.44f, 0.24f), // Casse BOS
                        SimpleCandle(0.57f, 0.24f, 0.20f, 0.39f, 0.35f),
                        SimpleCandle(0.65f, 0.35f, 0.33f, 0.52f, 0.48f),
                        SimpleCandle(0.73f, 0.48f, 0.46f, 0.66f, 0.61f), // Retest OB !
                        SimpleCandle(0.81f, 0.61f, 0.36f, 0.63f, 0.39f),
                        SimpleCandle(0.89f, 0.39f, 0.14f, 0.41f, 0.16f)  // TP BSL
                    ).forEachIndexed { idx, candle ->
                        drawCandle(candle, bw, if (idx == 3) BullGreenBright else null)
                    }

                    // Annotations numérotées claires
                    drawPillLabel("1. OB", w * 0.32f, h * 0.87f, BullGreen, DeepObsidian)
                    drawPillLabel("ENTRÉE", w * 0.73f, h * 0.72f, TradeBlue, IceWhite, 18f)
                    drawLabel("SL sous mèche", w * 0.54f, h * 0.89f, BearRedBright, 19f)
                    drawPillLabel("TP BSL", w * 0.88f, h * 0.08f, BullGreen, DeepObsidian, 18f)
                }

                OrderBlockType.BEARISH_OB -> {
                    // Ancien creux à casser (BOS)
                    drawLine(TradeBlueBright.copy(alpha = 0.85f), Offset(w * 0.08f, h * 0.64f), Offset(w * 0.60f, h * 0.64f), 2.2f, pathEffect = dash)
                    drawPillLabel("BOS", w * 0.44f, h * 0.71f, TradeBlue.copy(alpha = 0.85f), IceWhite)

                    // Zone OB Baissier (rouge)
                    drawRect(BearRed.copy(alpha = 0.22f), Offset(w * 0.26f, h * 0.20f), Size(w * 0.66f, h * 0.18f))
                    drawLine(BearRedBright, Offset(w * 0.26f, h * 0.38f), Offset(w * 0.92f, h * 0.38f), 2f)
                    drawLine(BearRed, Offset(w * 0.26f, h * 0.20f), Offset(w * 0.92f, h * 0.20f), 2f, pathEffect = dash)

                    // Zone FVG
                    drawRect(TradeBlue.copy(alpha = 0.20f), Offset(w * 0.36f, h * 0.42f), Size(w * 0.30f, h * 0.14f))
                    drawLabel("FVG", w * 0.56f, h * 0.51f, TradeBlueBright, 20f)

                    listOf(
                        SimpleCandle(0.10f, 0.44f, 0.40f, 0.54f, 0.50f),
                        SimpleCandle(0.18f, 0.50f, 0.46f, 0.64f, 0.60f), // Creux initial
                        SimpleCandle(0.24f, 0.60f, 0.40f, 0.62f, 0.44f),
                        SimpleCandle(0.32f, 0.38f, 0.20f, 0.40f, 0.24f), // OB Verte !
                        SimpleCandle(0.41f, 0.24f, 0.22f, 0.62f, 0.56f), // Chute rouge
                        SimpleCandle(0.49f, 0.56f, 0.54f, 0.78f, 0.74f), // Casse BOS
                        SimpleCandle(0.57f, 0.74f, 0.60f, 0.78f, 0.64f),
                        SimpleCandle(0.65f, 0.64f, 0.46f, 0.66f, 0.50f),
                        SimpleCandle(0.73f, 0.50f, 0.32f, 0.52f, 0.37f), // Retest OB !
                        SimpleCandle(0.81f, 0.37f, 0.35f, 0.64f, 0.60f),
                        SimpleCandle(0.89f, 0.60f, 0.58f, 0.86f, 0.82f)  // TP SSL
                    ).forEachIndexed { idx, candle ->
                        drawCandle(candle, bw, if (idx == 3) BearRedBright else null)
                    }

                    drawPillLabel("1. OB", w * 0.32f, h * 0.12f, BearRed, IceWhite)
                    drawLabel("SL au-dessus", w * 0.58f, h * 0.13f, BearRedBright, 19f)
                    drawPillLabel("ENTRÉE", w * 0.73f, h * 0.28f, TradeBlue, IceWhite, 18f)
                    drawPillLabel("TP SSL", w * 0.88f, h * 0.92f, BullGreen, DeepObsidian, 18f)
                }

                OrderBlockType.BREAKER_BLOCK -> {
                    // Ancien OB Haussier cassé -> devient Breaker Baissier
                    drawRect(TradeBlue.copy(alpha = 0.22f), Offset(w * 0.14f, h * 0.44f), Size(w * 0.78f, h * 0.16f))
                    drawLine(TradeBlueBright, Offset(w * 0.14f, h * 0.44f), Offset(w * 0.92f, h * 0.44f), 1.8f, pathEffect = dash)
                    drawLine(TradeBlueBright, Offset(w * 0.14f, h * 0.60f), Offset(w * 0.92f, h * 0.60f), 1.8f, pathEffect = dash)

                    // Ligne Liquidité haute (Sweep)
                    drawLine(BearRedBright.copy(alpha = 0.8f), Offset(w * 0.22f, h * 0.26f), Offset(w * 0.54f, h * 0.26f), 2f, pathEffect = dash)

                    // CHoCH ligne
                    drawLine(BearRed, Offset(w * 0.18f, h * 0.62f), Offset(w * 0.68f, h * 0.62f), 2f, pathEffect = dash)

                    listOf(
                        SimpleCandle(0.10f, 0.54f, 0.46f, 0.62f, 0.58f),
                        SimpleCandle(0.19f, 0.46f, 0.44f, 0.60f, 0.58f), // Ancien OB
                        SimpleCandle(0.27f, 0.58f, 0.26f, 0.58f, 0.29f), // Sommet 1
                        SimpleCandle(0.35f, 0.29f, 0.28f, 0.48f, 0.45f),
                        SimpleCandle(0.43f, 0.45f, 0.12f, 0.46f, 0.30f), // SWEEP liquidité !
                        SimpleCandle(0.52f, 0.30f, 0.28f, 0.68f, 0.64f), // Casse OB violente !
                        SimpleCandle(0.60f, 0.64f, 0.62f, 0.82f, 0.78f),
                        SimpleCandle(0.69f, 0.78f, 0.56f, 0.80f, 0.60f), // Retest Breaker !
                        SimpleCandle(0.77f, 0.60f, 0.58f, 0.78f, 0.75f),
                        SimpleCandle(0.86f, 0.75f, 0.72f, 0.90f, 0.88f)
                    ).forEachIndexed { idx, candle ->
                        drawCandle(candle, bw, if (idx == 1) TradeBlueBright else null)
                    }

                    drawPillLabel("2. SWEEP", w * 0.43f, h * 0.08f, BearRed, IceWhite, 18f)
                    drawLabel("1. OB initial", w * 0.19f, h * 0.72f, TradeBlueBright, 18f)
                    drawLabel("3. Cassé (CHoCH)", w * 0.52f, h * 0.88f, BearRedBright, 18f)
                    drawPillLabel("4. BREAKER", w * 0.74f, h * 0.40f, TradeBlue, IceWhite, 18f)
                }

                OrderBlockType.MITIGATION_BLOCK -> {
                    // Zone Mitigation
                    drawRect(TradeBlue.copy(alpha = 0.22f), Offset(w * 0.18f, h * 0.42f), Size(w * 0.74f, h * 0.16f))
                    drawLine(TradeBlueBright, Offset(w * 0.18f, h * 0.42f), Offset(w * 0.92f, h * 0.42f), 1.8f, pathEffect = dash)
                    drawLine(TradeBlueBright, Offset(w * 0.18f, h * 0.58f), Offset(w * 0.92f, h * 0.58f), 1.8f, pathEffect = dash)

                    // Ligne sommet 1 montrant PAS de sweep
                    drawLine(MutedSlateText, Offset(w * 0.24f, h * 0.20f), Offset(w * 0.56f, h * 0.20f), 1.8f, pathEffect = dash)

                    listOf(
                        SimpleCandle(0.11f, 0.62f, 0.54f, 0.68f, 0.56f),
                        SimpleCandle(0.20f, 0.44f, 0.42f, 0.58f, 0.55f), // Zone Mitigation
                        SimpleCandle(0.28f, 0.55f, 0.20f, 0.56f, 0.24f), // Sommet 1
                        SimpleCandle(0.36f, 0.24f, 0.22f, 0.50f, 0.47f),
                        SimpleCandle(0.45f, 0.47f, 0.30f, 0.48f, 0.36f), // Échec (pas de sweep!)
                        SimpleCandle(0.54f, 0.36f, 0.34f, 0.70f, 0.66f), // Cassure structure
                        SimpleCandle(0.62f, 0.66f, 0.64f, 0.84f, 0.80f),
                        SimpleCandle(0.71f, 0.80f, 0.54f, 0.82f, 0.59f), // Retest Mitigation
                        SimpleCandle(0.80f, 0.59f, 0.56f, 0.80f, 0.76f),
                        SimpleCandle(0.88f, 0.76f, 0.74f, 0.90f, 0.88f)
                    ).forEachIndexed { idx, candle ->
                        drawCandle(candle, bw, if (idx == 4) TradeBlueBright else null)
                    }

                    drawLabel("Sommet 1", w * 0.28f, h * 0.14f, IceWhite, 18f)
                    drawPillLabel("PAS DE SWEEP", w * 0.49f, h * 0.20f, SlateElevated, TradeBlueBright, 17f)
                    drawPillLabel("MITIGATION", w * 0.74f, h * 0.38f, TradeBlue, IceWhite, 18f)
                    drawLabel("3. Cassure", w * 0.56f, h * 0.90f, BearRedBright, 18f)
                }

                OrderBlockType.REJECTION_BLOCK -> {
                    // Niveau de liquidité balayé
                    drawLine(BearRed.copy(alpha = 0.75f), Offset(w * 0.08f, h * 0.64f), Offset(w * 0.92f, h * 0.64f), 2f, pathEffect = dash)
                    // Zone de mèche (Rejection Block)
                    drawRect(BearRed.copy(alpha = 0.22f), Offset(w * 0.34f, h * 0.58f), Size(w * 0.58f, h * 0.28f))
                    // Ligne 50% de la mèche
                    drawLine(BullGreenBright, Offset(w * 0.34f, h * 0.72f), Offset(w * 0.92f, h * 0.72f), 2f, pathEffect = dash)

                    listOf(
                        SimpleCandle(0.12f, 0.42f, 0.38f, 0.56f, 0.52f),
                        SimpleCandle(0.20f, 0.52f, 0.48f, 0.64f, 0.60f),
                        SimpleCandle(0.28f, 0.60f, 0.46f, 0.64f, 0.48f),
                        SimpleCandle(0.38f, 0.50f, 0.46f, 0.86f, 0.56f), // LONGUE MÈCHE Rejection!
                        SimpleCandle(0.49f, 0.56f, 0.30f, 0.58f, 0.34f),
                        SimpleCandle(0.58f, 0.34f, 0.28f, 0.52f, 0.48f),
                        SimpleCandle(0.67f, 0.48f, 0.46f, 0.73f, 0.60f), // Retest 50% mèche!
                        SimpleCandle(0.76f, 0.60f, 0.32f, 0.62f, 0.34f),
                        SimpleCandle(0.86f, 0.34f, 0.14f, 0.36f, 0.18f)
                    ).forEachIndexed { idx, candle ->
                        drawCandle(candle, bw, if (idx == 3) BearRedBright else null)
                    }

                    drawLabel("Zone Mèche", w * 0.24f, h * 0.77f, BearRedBright, 18f)
                    drawPillLabel("50% MÈCHE", w * 0.67f, h * 0.82f, BullGreen, DeepObsidian, 17f)
                    drawLabel("SL serré sous mèche", w * 0.52f, h * 0.94f, BearRedBright, 18f)
                    drawPillLabel("TP", w * 0.86f, h * 0.08f, BullGreen, DeepObsidian, 18f)
                }

                OrderBlockType.PROPULSION_BLOCK -> {
                    // OB 1 (base)
                    drawRect(TradeBlue.copy(alpha = 0.20f), Offset(w * 0.12f, h * 0.64f), Size(w * 0.56f, h * 0.18f))
                    // OB 2 (Propulsion!)
                    drawRect(BullGreen.copy(alpha = 0.24f), Offset(w * 0.44f, h * 0.46f), Size(w * 0.48f, h * 0.18f))
                    drawLine(BullGreenBright, Offset(w * 0.44f, h * 0.46f), Offset(w * 0.92f, h * 0.46f), 2f)

                    listOf(
                        SimpleCandle(0.14f, 0.66f, 0.64f, 0.82f, 0.78f), // OB 1 rouge
                        SimpleCandle(0.23f, 0.78f, 0.44f, 0.80f, 0.48f),
                        SimpleCandle(0.32f, 0.48f, 0.36f, 0.56f, 0.52f),
                        SimpleCandle(0.41f, 0.52f, 0.50f, 0.70f, 0.64f), // Retouche OB 1 = OB 2 !
                        SimpleCandle(0.50f, 0.48f, 0.46f, 0.64f, 0.62f), // OB 2 bougie propulsion
                        SimpleCandle(0.59f, 0.62f, 0.26f, 0.63f, 0.28f), // Décollage vertical
                        SimpleCandle(0.68f, 0.28f, 0.24f, 0.48f, 0.45f),
                        SimpleCandle(0.76f, 0.45f, 0.42f, 0.52f, 0.44f), // Micro-retest OB 2!
                        SimpleCandle(0.86f, 0.44f, 0.10f, 0.46f, 0.12f)  // Explosion !
                    ).forEachIndexed { idx, candle ->
                        val hi = when (idx) {
                            0 -> TradeBlueBright
                            4 -> BullGreenBright
                            else -> null
                        }
                        drawCandle(candle, bw, hi)
                    }

                    drawPillLabel("OB 1 (Base)", w * 0.22f, h * 0.90f, TradeBlue, IceWhite, 18f)
                    drawPillLabel("OB 2 (Propulsion)", w * 0.56f, h * 0.71f, BullGreen, DeepObsidian, 17f)
                    drawLabel("SL sous OB 2", w * 0.78f, h * 0.80f, BearRedBright, 18f)
                    drawPillLabel("ACCÉLÉRATION", w * 0.80f, h * 0.08f, BullGreen, DeepObsidian, 17f)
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
fun ValidVsFakeObDiagram(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Faux OB (Piège)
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
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Icon(Icons.Default.Cancel, contentDescription = null, tint = BearRedBright, modifier = Modifier.size(16.dp))
                    Text("FAUX OB (Piège)", style = MaterialTheme.typography.labelLarge, color = BearRedBright)
                }
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(106.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(DeepObsidian)
                ) {
                    val w = size.width
                    val h = size.height
                    drawLine(MutedSlateText, Offset(w * 0.08f, h * 0.22f), Offset(w * 0.92f, h * 0.22f), 1.8f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 5f)))
                    drawRect(BearRed.copy(alpha = 0.16f), Offset(w * 0.24f, h * 0.44f), Size(w * 0.68f, h * 0.20f))
                    val path = Path().apply {
                        moveTo(w * 0.08f, h * 0.36f)
                        lineTo(w * 0.26f, h * 0.58f)
                        lineTo(w * 0.42f, h * 0.30f) // Ne casse PAS !
                        lineTo(w * 0.58f, h * 0.54f)
                        lineTo(w * 0.72f, h * 0.42f)
                        lineTo(w * 0.90f, h * 0.90f) // Traverse le faux OB !
                    }
                    drawPath(path, BearRedBright, style = Stroke(3.2f, cap = StrokeCap.Round))
                    drawLabel("Pas de BOS", w * 0.50f, h * 0.16f, BearRedBright, 18f)
                    drawLabel("Cassé !", w * 0.80f, h * 0.86f, BearRedBright, 18f)
                }
                Text(
                    text = "Pas de sweep, pas de FVG, aucune cassure.",
                    style = MaterialTheme.typography.labelSmall,
                    color = MutedSlateText
                )
            }
        }

        // Vrai OB A+ (Valide)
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
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Icon(Icons.Default.CheckCircle, contentDescription = null, tint = BullGreenBright, modifier = Modifier.size(16.dp))
                    Text("OB A+ (Valide)", style = MaterialTheme.typography.labelLarge, color = BullGreenBright)
                }
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(106.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(DeepObsidian)
                ) {
                    val w = size.width
                    val h = size.height
                    drawLine(TradeBlueBright, Offset(w * 0.08f, h * 0.36f), Offset(w * 0.66f, h * 0.36f), 1.8f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 5f)))
                    drawRect(BullGreen.copy(alpha = 0.22f), Offset(w * 0.28f, h * 0.64f), Size(w * 0.64f, h * 0.22f))
                    val path = Path().apply {
                        moveTo(w * 0.08f, h * 0.44f)
                        lineTo(w * 0.22f, h * 0.66f)
                        lineTo(w * 0.32f, h * 0.84f) // Sweep !
                        lineTo(w * 0.54f, h * 0.16f) // BOS + FVG !
                        lineTo(w * 0.70f, h * 0.68f) // Retest propre
                        lineTo(w * 0.90f, h * 0.12f) // Boom !
                    }
                    drawPath(path, BullGreenBright, style = Stroke(3.2f, cap = StrokeCap.Round))
                    drawLabel("BOS + FVG", w * 0.50f, h * 0.14f, TradeBlueBright, 18f)
                    drawLabel("Sweep", w * 0.29f, h * 0.96f, BullGreenBright, 17f)
                }
                Text(
                    text = "Sweep + BOS + FVG en zone Discount.",
                    style = MaterialTheme.typography.labelSmall,
                    color = MutedSlateText
                )
            }
        }
    }
}

@Composable
fun OrderBlockFullscreenDialog(
    guide: OrderBlockGuide,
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
                        AccentPill(text = guide.badge, tone = guide.tone)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(guide.title, style = MaterialTheme.typography.headlineSmall, color = IceWhite)
                    }
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(SlateSurface)
                            .border(1.dp, BorderNavy, CircleShape)
                            .testTag("close_ob_dialog_button")
                    ) {
                        Icon(Icons.Default.Close, contentDescription = "Fermer le schéma", tint = IceWhite)
                    }
                }

                OrderBlockDiagram(type = guide.type, height = 270.dp)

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
