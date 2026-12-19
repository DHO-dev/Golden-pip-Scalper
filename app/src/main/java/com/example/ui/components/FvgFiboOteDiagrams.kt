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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ZoomIn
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.AccentTone
import com.example.data.FvgFiboDiagramType
import com.example.data.VisualConceptGuide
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

private data class FfCandle(
    val xFrac: Float,
    val open: Float,
    val high: Float,
    val low: Float,
    val close: Float
)

private fun DrawScope.ffText(
    text: String,
    x: Float,
    y: Float,
    color: Color,
    sizePx: Float = 20f,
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

private fun DrawScope.ffPill(
    text: String,
    cx: Float,
    cy: Float,
    bg: Color,
    fg: Color,
    sizePx: Float = 18f
) {
    val p = Paint().apply {
        color = fg.toArgb()
        textSize = sizePx
        textAlign = Paint.Align.CENTER
        isAntiAlias = true
        typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
    }
    val tw = p.measureText(text)
    val hw = tw / 2f + 11f
    val rh = sizePx + 11f
    drawRoundRect(
        color = bg,
        topLeft = Offset(cx - hw, cy - rh / 2f),
        size = Size(hw * 2f, rh),
        cornerRadius = androidx.compose.ui.geometry.CornerRadius(9f, 9f)
    )
    drawContext.canvas.nativeCanvas.drawText(text, cx, cy + sizePx * 0.35f, p)
}

private fun DrawScope.ffCandle(c: FfCandle, bw: Float, border: Color? = null) {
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
        drawRect(border, Offset(cx - bw / 2f - 2f, top - 2f), Size(bw + 4f, (bottom - top).coerceAtLeast(4f) + 4f), style = Stroke(2.2f))
    }
}

@Composable
fun FvgFiboDiagram(
    type: FvgFiboDiagramType,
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
            val bw = (w / 22f).coerceIn(13f, 24f)

            for (i in 1..4) {
                val y = h * i / 5f
                drawLine(GridLineDark, Offset(0f, y), Offset(w, y), 1f)
            }

            when (type) {
                FvgFiboDiagramType.BULLISH_FVG -> {
                    // Zone FVG entre High de bougie 1 (0.64) et Low de bougie 3 (0.36)
                    drawRect(BullGreen.copy(alpha = 0.22f), Offset(w * 0.18f, h * 0.36f), Size(w * 0.74f, h * 0.28f))
                    drawLine(BullGreenBright, Offset(w * 0.18f, h * 0.36f), Offset(w * 0.92f, h * 0.36f), 1.8f)
                    drawLine(BullGreenBright, Offset(w * 0.18f, h * 0.64f), Offset(w * 0.92f, h * 0.64f), 1.8f)
                    // 50% Consequent Encroachment
                    drawLine(TradeBlueBright, Offset(w * 0.18f, h * 0.50f), Offset(w * 0.92f, h * 0.50f), 2f, pathEffect = dash)

                    listOf(
                        FfCandle(0.18f, 0.78f, 0.64f, 0.84f, 0.68f), // Bougie 1
                        FfCandle(0.32f, 0.68f, 0.26f, 0.70f, 0.29f), // Bougie 2 impulsive !
                        FfCandle(0.46f, 0.29f, 0.20f, 0.36f, 0.22f), // Bougie 3
                        FfCandle(0.58f, 0.22f, 0.20f, 0.38f, 0.35f),
                        FfCandle(0.70f, 0.35f, 0.33f, 0.52f, 0.46f), // Retest 50% CE !
                        FfCandle(0.80f, 0.46f, 0.24f, 0.48f, 0.26f),
                        FfCandle(0.89f, 0.26f, 0.10f, 0.28f, 0.12f)
                    ).forEachIndexed { idx, c ->
                        ffCandle(c, bw, if (idx == 1) BullGreenBright else null)
                    }

                    ffText("B1", w * 0.18f, h * 0.92f, IceWhite, 18f)
                    ffText("B2", w * 0.32f, h * 0.92f, BullGreenBright, 18f)
                    ffText("B3", w * 0.46f, h * 0.14f, IceWhite, 18f)
                    ffPill("50% CE", w * 0.53f, h * 0.50f, TradeBlue, IceWhite, 16f)
                    ffPill("ENTRÉE", w * 0.70f, h * 0.61f, BullGreen, DeepObsidian, 16f)
                    ffText("SL sous B1", w * 0.36f, h * 0.84f, BearRedBright, 17f)
                    ffPill("TP", w * 0.89f, h * 0.06f, BullGreen, DeepObsidian, 16f)
                }

                FvgFiboDiagramType.BEARISH_FVG -> {
                    drawRect(BearRed.copy(alpha = 0.22f), Offset(w * 0.18f, h * 0.36f), Size(w * 0.74f, h * 0.28f))
                    drawLine(BearRedBright, Offset(w * 0.18f, h * 0.36f), Offset(w * 0.92f, h * 0.36f), 1.8f)
                    drawLine(BearRedBright, Offset(w * 0.18f, h * 0.64f), Offset(w * 0.92f, h * 0.64f), 1.8f)
                    drawLine(TradeBlueBright, Offset(w * 0.18f, h * 0.50f), Offset(w * 0.92f, h * 0.50f), 2f, pathEffect = dash)

                    listOf(
                        FfCandle(0.18f, 0.22f, 0.16f, 0.36f, 0.32f), // B1
                        FfCandle(0.32f, 0.32f, 0.30f, 0.74f, 0.71f), // B2 chute !
                        FfCandle(0.46f, 0.71f, 0.64f, 0.80f, 0.78f), // B3
                        FfCandle(0.58f, 0.78f, 0.60f, 0.80f, 0.65f),
                        FfCandle(0.70f, 0.65f, 0.48f, 0.67f, 0.54f), // Retest 50% CE !
                        FfCandle(0.80f, 0.54f, 0.52f, 0.76f, 0.74f),
                        FfCandle(0.89f, 0.74f, 0.72f, 0.90f, 0.88f)
                    ).forEachIndexed { idx, c ->
                        ffCandle(c, bw, if (idx == 1) BearRedBright else null)
                    }

                    ffText("B1", w * 0.18f, h * 0.11f, IceWhite, 18f)
                    ffText("B2", w * 0.32f, h * 0.11f, BearRedBright, 18f)
                    ffText("B3", w * 0.46f, h * 0.88f, IceWhite, 18f)
                    ffPill("50% CE", w * 0.53f, h * 0.50f, TradeBlue, IceWhite, 16f)
                    ffPill("VENTE", w * 0.70f, h * 0.39f, BearRed, IceWhite, 16f)
                    ffText("SL au-dessus B1", w * 0.42f, h * 0.21f, BearRedBright, 17f)
                    ffPill("TP SSL", w * 0.88f, h * 0.94f, BullGreen, DeepObsidian, 16f)
                }

                FvgFiboDiagramType.INVERSION_FVG -> {
                    // Ancien FVG baissier -> cassé -> devient IFVG haussier
                    drawRect(BearRed.copy(alpha = 0.20f), Offset(w * 0.12f, h * 0.42f), Size(w * 0.38f, h * 0.20f))
                    drawRect(TradeBlue.copy(alpha = 0.24f), Offset(w * 0.50f, h * 0.42f), Size(w * 0.42f, h * 0.20f))
                    drawLine(TradeBlueBright, Offset(w * 0.12f, h * 0.42f), Offset(w * 0.92f, h * 0.42f), 1.8f, pathEffect = dash)
                    drawLine(TradeBlueBright, Offset(w * 0.12f, h * 0.62f), Offset(w * 0.92f, h * 0.62f), 1.8f, pathEffect = dash)

                    listOf(
                        FfCandle(0.14f, 0.26f, 0.22f, 0.42f, 0.38f),
                        FfCandle(0.24f, 0.38f, 0.36f, 0.72f, 0.68f), // Crée FVG rouge
                        FfCandle(0.34f, 0.68f, 0.62f, 0.80f, 0.76f),
                        FfCandle(0.45f, 0.76f, 0.50f, 0.78f, 0.52f),
                        FfCandle(0.55f, 0.52f, 0.26f, 0.54f, 0.28f), // CLÔTURE au-dessus !
                        FfCandle(0.65f, 0.28f, 0.24f, 0.45f, 0.40f),
                        FfCandle(0.75f, 0.40f, 0.38f, 0.52f, 0.41f), // Retest IFVG !
                        FfCandle(0.86f, 0.41f, 0.12f, 0.43f, 0.15f)
                    ).forEachIndexed { idx, c ->
                        ffCandle(c, bw, if (idx == 4) TradeBlueBright else null)
                    }

                    ffText("1. FVG rouge", w * 0.28f, h * 0.55f, BearRedBright, 17f)
                    ffPill("2. CLÔTURE", w * 0.55f, h * 0.18f, TradeBlue, IceWhite, 16f)
                    ffPill("3. IFVG SUPPORT", w * 0.74f, h * 0.69f, BullGreen, DeepObsidian, 16f)
                    ffPill("TP", w * 0.86f, h * 0.06f, BullGreen, DeepObsidian, 16f)
                }

                FvgFiboDiagramType.BALANCED_PRICE_RANGE -> {
                    // FVG rouge descend + FVG vert monte -> Chevauchement = BPR !
                    drawRect(BearRed.copy(alpha = 0.16f), Offset(w * 0.14f, h * 0.32f), Size(w * 0.36f, h * 0.34f))
                    drawRect(BullGreen.copy(alpha = 0.16f), Offset(w * 0.38f, h * 0.36f), Size(w * 0.54f, h * 0.30f))
                    // Chevauchement BPR surligné en bleu lumineux
                    drawRect(TradeBlue.copy(alpha = 0.30f), Offset(w * 0.38f, h * 0.38f), Size(w * 0.54f, h * 0.24f))
                    drawLine(TradeBlueBright, Offset(w * 0.38f, h * 0.38f), Offset(w * 0.92f, h * 0.38f), 2.2f)
                    drawLine(TradeBlueBright, Offset(w * 0.38f, h * 0.62f), Offset(w * 0.92f, h * 0.62f), 2.2f)

                    listOf(
                        FfCandle(0.16f, 0.20f, 0.14f, 0.32f, 0.28f),
                        FfCandle(0.25f, 0.28f, 0.26f, 0.72f, 0.68f), // Chute FVG rouge
                        FfCandle(0.35f, 0.68f, 0.66f, 0.86f, 0.80f), // Creux en V
                        FfCandle(0.45f, 0.80f, 0.26f, 0.82f, 0.28f), // Remontée FVG vert
                        FfCandle(0.55f, 0.28f, 0.16f, 0.36f, 0.19f),
                        FfCandle(0.65f, 0.19f, 0.17f, 0.44f, 0.40f),
                        FfCandle(0.75f, 0.40f, 0.38f, 0.52f, 0.41f), // Retest BPR !
                        FfCandle(0.86f, 0.41f, 0.10f, 0.43f, 0.12f)
                    ).forEach { ffCandle(it, bw) }

                    ffText("FVG −", w * 0.25f, h * 0.49f, BearRedBright, 17f)
                    ffPill("BPR (Double FVG)", w * 0.66f, h * 0.50f, TradeBlue, IceWhite, 16f)
                    ffText("Retest ultra précis", w * 0.75f, h * 0.72f, BullGreenBright, 17f)
                }

                FvgFiboDiagramType.FIBO_RETRACEMENT_BUY -> {
                    val levels = listOf(
                        Triple("0.00 (High)", 0.14f, IceWhite),
                        Triple("0.382", 0.40f, MutedSlateText),
                        Triple("0.50 (Équil.)", 0.49f, TradeBlueBright),
                        Triple("0.618", 0.58f, BullGreenBright),
                        Triple("0.786", 0.72f, BullGreenBright),
                        Triple("1.00 (Low)", 0.86f, BearRedBright)
                    )
                    // Zone Discount < 0.50
                    drawRect(BullGreen.copy(alpha = 0.10f), Offset(w * 0.14f, h * 0.49f), Size(w * 0.78f, h * 0.37f))
                    // Zone OTE
                    drawRect(BullGreen.copy(alpha = 0.22f), Offset(w * 0.14f, h * 0.58f), Size(w * 0.78f, h * 0.14f))

                    levels.forEach { (label, yFrac, color) ->
                        val y = yFrac * h
                        drawLine(color.copy(alpha = 0.75f), Offset(w * 0.22f, y), Offset(w * 0.94f, y), if (label.startsWith("0.50")) 2.2f else 1.5f, pathEffect = dash)
                        ffText(label, w * 0.02f, y + 5f, color, 16f, Paint.Align.LEFT)
                    }

                    val path = Path().apply {
                        moveTo(w * 0.26f, h * 0.86f)
                        lineTo(w * 0.44f, h * 0.14f)
                        lineTo(w * 0.62f, h * 0.64f) // Retrace dans 0.618–0.786
                        lineTo(w * 0.88f, h * 0.12f)
                    }
                    drawPath(path, TradeBlueBright, style = Stroke(4f, cap = StrokeCap.Round))
                    drawCircle(BullGreenBright, 8f, Offset(w * 0.62f, h * 0.64f))
                    drawCircle(BearRedBright, 6f, Offset(w * 0.26f, h * 0.86f))
                    drawCircle(IceWhite, 6f, Offset(w * 0.44f, h * 0.14f))
                    ffPill("DISCOUNT / OTE", w * 0.78f, h * 0.65f, BullGreen, DeepObsidian, 15f)
                }

                FvgFiboDiagramType.FIBO_EXTENSIONS_TP -> {
                    val levels = listOf(
                        Triple("-0.618 (TP3)", 0.10f, BullGreenBright),
                        Triple("-0.272 (TP2)", 0.24f, BullGreenBright),
                        Triple("0.00 (TP1)", 0.40f, TradeBlueBright),
                        Triple("0.705 (OTE)", 0.72f, BullGreen),
                        Triple("1.00 (SL)", 0.88f, BearRedBright)
                    )
                    levels.forEach { (label, yFrac, color) ->
                        val y = yFrac * h
                        drawLine(color.copy(alpha = 0.75f), Offset(w * 0.26f, y), Offset(w * 0.94f, y), 1.8f, pathEffect = dash)
                        ffText(label, w * 0.02f, y + 5f, color, 16f, Paint.Align.LEFT)
                    }
                    val path = Path().apply {
                        moveTo(w * 0.30f, h * 0.88f)
                        lineTo(w * 0.46f, h * 0.40f)
                        lineTo(w * 0.60f, h * 0.72f) // Entrée OTE
                        lineTo(w * 0.72f, h * 0.40f) // TP1
                        lineTo(w * 0.82f, h * 0.24f) // TP2
                        lineTo(w * 0.91f, h * 0.10f) // TP3
                    }
                    drawPath(path, BullGreenBright, style = Stroke(3.8f, cap = StrokeCap.Round))
                    drawCircle(TradeBlueBright, 7f, Offset(w * 0.60f, h * 0.72f))
                    drawCircle(BullGreenBright, 7f, Offset(w * 0.72f, h * 0.40f))
                    drawCircle(BullGreenBright, 7f, Offset(w * 0.82f, h * 0.24f))
                    drawCircle(BullGreenBright, 7f, Offset(w * 0.91f, h * 0.10f))
                }

                FvgFiboDiagramType.OTE_BULLISH -> {
                    // Zone Premium (rouge léger) & Discount (vert léger)
                    drawRect(BearRed.copy(alpha = 0.10f), Offset(w * 0.16f, h * 0.22f), Size(w * 0.78f, h * 0.28f))
                    drawRect(BullGreen.copy(alpha = 0.24f), Offset(w * 0.16f, h * 0.56f), Size(w * 0.78f, h * 0.18f)) // OTE 0.618-0.786
                    drawLine(BullGreenBright, Offset(w * 0.16f, h * 0.65f), Offset(w * 0.94f, h * 0.65f), 2.4f, pathEffect = dash) // 0.705
                    drawLine(TradeBlueBright, Offset(w * 0.16f, h * 0.22f), Offset(w * 0.94f, h * 0.22f), 1.6f, pathEffect = dash)
                    drawLine(BearRedBright, Offset(w * 0.16f, h * 0.86f), Offset(w * 0.94f, h * 0.86f), 1.8f, pathEffect = dash)

                    listOf(
                        FfCandle(0.22f, 0.84f, 0.74f, 0.86f, 0.76f),
                        FfCandle(0.30f, 0.76f, 0.46f, 0.78f, 0.48f),
                        FfCandle(0.38f, 0.48f, 0.22f, 0.50f, 0.24f), // BOS High
                        FfCandle(0.46f, 0.24f, 0.20f, 0.38f, 0.35f),
                        FfCandle(0.54f, 0.35f, 0.33f, 0.54f, 0.50f),
                        FfCandle(0.62f, 0.50f, 0.48f, 0.67f, 0.63f), // Entre dans OTE 0.705 !
                        FfCandle(0.71f, 0.63f, 0.38f, 0.66f, 0.40f),
                        FfCandle(0.80f, 0.40f, 0.18f, 0.42f, 0.20f),
                        FfCandle(0.89f, 0.20f, 0.08f, 0.22f, 0.10f)  // TP -0.272
                    ).forEachIndexed { idx, c ->
                        ffCandle(c, bw, if (idx == 5) BullGreenBright else null)
                    }

                    ffText("0.00", w * 0.08f, h * 0.24f, TradeBlueBright, 16f)
                    ffText("0.618", w * 0.08f, h * 0.56f, BullGreenBright, 15f)
                    ffText("0.705", w * 0.08f, h * 0.66f, IceWhite, 16f)
                    ffText("0.786", w * 0.08f, h * 0.76f, BullGreenBright, 15f)
                    ffText("SL 1.00", w * 0.08f, h * 0.90f, BearRedBright, 15f)
                    ffPill("OTE BUY", w * 0.62f, h * 0.77f, BullGreen, DeepObsidian, 16f)
                    ffPill("TP -0.272", w * 0.85f, h * 0.07f, BullGreen, DeepObsidian, 15f)
                }

                FvgFiboDiagramType.OTE_BEARISH -> {
                    drawRect(BearRed.copy(alpha = 0.24f), Offset(w * 0.16f, h * 0.26f), Size(w * 0.78f, h * 0.18f)) // OTE 0.618-0.786
                    drawLine(BearRedBright, Offset(w * 0.16f, h * 0.35f), Offset(w * 0.94f, h * 0.35f), 2.4f, pathEffect = dash) // 0.705
                    drawLine(TradeBlueBright, Offset(w * 0.16f, h * 0.78f), Offset(w * 0.94f, h * 0.78f), 1.6f, pathEffect = dash)
                    drawLine(BearRedBright, Offset(w * 0.16f, h * 0.14f), Offset(w * 0.94f, h * 0.14f), 1.8f, pathEffect = dash)

                    listOf(
                        FfCandle(0.22f, 0.16f, 0.14f, 0.28f, 0.26f),
                        FfCandle(0.30f, 0.26f, 0.24f, 0.56f, 0.54f),
                        FfCandle(0.38f, 0.54f, 0.52f, 0.78f, 0.76f), // BOS Low
                        FfCandle(0.46f, 0.76f, 0.62f, 0.80f, 0.65f),
                        FfCandle(0.54f, 0.65f, 0.46f, 0.67f, 0.50f),
                        FfCandle(0.62f, 0.50f, 0.33f, 0.52f, 0.37f), // Repli OTE 0.705 !
                        FfCandle(0.71f, 0.37f, 0.35f, 0.62f, 0.60f),
                        FfCandle(0.80f, 0.60f, 0.58f, 0.82f, 0.80f),
                        FfCandle(0.89f, 0.80f, 0.78f, 0.92f, 0.90f)  // TP -0.272
                    ).forEachIndexed { idx, c ->
                        ffCandle(c, bw, if (idx == 5) BearRedBright else null)
                    }

                    ffText("SL 1.00", w * 0.08f, h * 0.15f, BearRedBright, 15f)
                    ffText("0.786", w * 0.08f, h * 0.26f, BearRedBright, 15f)
                    ffText("0.705", w * 0.08f, h * 0.36f, IceWhite, 16f)
                    ffText("0.618", w * 0.08f, h * 0.46f, BearRedBright, 15f)
                    ffText("0.00", w * 0.08f, h * 0.79f, TradeBlueBright, 16f)
                    ffPill("OTE SELL", w * 0.62f, h * 0.22f, BearRed, IceWhite, 16f)
                    ffPill("TP -0.272", w * 0.84f, h * 0.94f, BullGreen, DeepObsidian, 15f)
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
fun ValidVsFakeFvgDiagram(modifier: Modifier = Modifier) {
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
                    Text("FAUX FVG", style = MaterialTheme.typography.labelLarge, color = BearRedBright)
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
                    drawRect(BearRed.copy(alpha = 0.16f), Offset(w * 0.25f, h * 0.44f), Size(w * 0.65f, h * 0.14f))
                    ffCandle(FfCandle(0.28f, 0.62f, 0.58f, 0.72f, 0.60f), 14f)
                    ffCandle(FfCandle(0.45f, 0.60f, 0.36f, 0.62f, 0.40f), 14f)
                    ffCandle(FfCandle(0.62f, 0.40f, 0.38f, 0.44f, 0.42f), 14f)
                    ffCandle(FfCandle(0.79f, 0.42f, 0.40f, 0.86f, 0.82f), 14f)
                    ffText("Traversé !", w * 0.74f, h * 0.94f, BearRedBright, 16f)
                }
                Text("Petit vide sans BOS, ni liquidité.", style = MaterialTheme.typography.labelSmall, color = MutedSlateText)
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
                    Text("VRAI FVG A+", style = MaterialTheme.typography.labelLarge, color = BullGreenBright)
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
                    drawRect(BullGreen.copy(alpha = 0.22f), Offset(w * 0.25f, h * 0.36f), Size(w * 0.65f, h * 0.28f))
                    ffCandle(FfCandle(0.28f, 0.78f, 0.64f, 0.84f, 0.66f), 14f)
                    ffCandle(FfCandle(0.45f, 0.66f, 0.24f, 0.68f, 0.26f), 14f)
                    ffCandle(FfCandle(0.62f, 0.26f, 0.20f, 0.36f, 0.22f), 14f)
                    ffCandle(FfCandle(0.79f, 0.22f, 0.12f, 0.50f, 0.14f), 14f)
                    ffText("Rebond 50%", w * 0.74f, h * 0.94f, BullGreenBright, 16f)
                }
                Text("Forte impulsion + BOS + zone OTE.", style = MaterialTheme.typography.labelSmall, color = MutedSlateText)
            }
        }
    }
}

@Composable
fun FibonacciOteCalculatorCard(modifier: Modifier = Modifier) {
    var swingLowText by remember { mutableStateOf("2620.00") }
    var swingHighText by remember { mutableStateOf("2670.00") }
    var isBuy by remember { mutableStateOf(true) }

    val lowVal = swingLowText.replace(',', '.').toDoubleOrNull() ?: 2620.0
    val highVal = swingHighText.replace(',', '.').toDoubleOrNull() ?: 2670.0
    val safeLow = min(lowVal, highVal)
    val safeHigh = max(lowVal, highVal)
    val range = (safeHigh - safeLow).coerceAtLeast(1.0)

    fun fibPrice(ratio: Double): Double =
        if (isBuy) safeHigh - (range * ratio) else safeLow + (range * ratio)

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

    TerminalCard(
        modifier = modifier,
        borderColor = TradeBlue.copy(alpha = 0.6f)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(Icons.Default.Calculate, contentDescription = null, tint = TradeBlueBright)
                Column {
                    Text("Calculateur Fibonacci & OTE", style = MaterialTheme.typography.titleMedium, color = IceWhite)
                    Text("Entrez une impulsion XAUUSD pour obtenir les niveaux exacts", style = MaterialTheme.typography.labelSmall, color = MutedSlateText)
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(
                    onClick = { isBuy = true },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isBuy) BullGreen else SlateElevated,
                        contentColor = if (isBuy) DeepObsidian else MutedSlateText
                    ),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.weight(1f).height(48.dp).testTag("fibo_buy_button")
                ) {
                    Text("ACHAT (Hausse)", style = MaterialTheme.typography.labelLarge)
                }
                Button(
                    onClick = { isBuy = false },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (!isBuy) BearRed else SlateElevated,
                        contentColor = if (!isBuy) IceWhite else MutedSlateText
                    ),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.weight(1f).height(48.dp).testTag("fibo_sell_button")
                ) {
                    Text("VENTE (Baisse)", style = MaterialTheme.typography.labelLarge)
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = swingLowText,
                    onValueChange = { swingLowText = it },
                    label = { Text("Swing Low ($)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    colors = fieldColors,
                    modifier = Modifier.weight(1f).testTag("fibo_low_input")
                )
                OutlinedTextField(
                    value = swingHighText,
                    onValueChange = { swingHighText = it },
                    label = { Text("Swing High ($)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    colors = fieldColors,
                    modifier = Modifier.weight(1f).testTag("fibo_high_input")
                )
            }

            // Niveaux calculés
            Surface(
                color = DeepObsidian,
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, BorderNavy),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    FiboResultRow("TP3  (-0.618)", fibPrice(-0.618), BullGreenBright)
                    FiboResultRow("TP2  (-0.272)", fibPrice(-0.272), BullGreenBright)
                    FiboResultRow("TP1  (0.00)", fibPrice(0.0), TradeBlueBright)
                    FiboResultRow("0.382 (Repli léger)", fibPrice(0.382), MutedSlateText)
                    FiboResultRow("0.500 (Équilibre)", fibPrice(0.50), TradeBlueBright)
                    Surface(
                        color = if (isBuy) BullGreen.copy(alpha = 0.16f) else BearRed.copy(alpha = 0.16f),
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, if (isBuy) BullGreen else BearRed)
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            FiboResultRow("0.618 (Début OTE)", fibPrice(0.618), if (isBuy) BullGreenBright else BearRedBright)
                            FiboResultRow("0.705 (SWEET SPOT)", fibPrice(0.705), IceWhite, bold = true)
                            FiboResultRow("0.786 (Fin OTE)", fibPrice(0.786), if (isBuy) BullGreenBright else BearRedBright)
                        }
                    }
                    FiboResultRow("SL invalidation (1.00)", fibPrice(1.0), BearRedBright)
                }
            }
        }
    }
}

@Composable
private fun FiboResultRow(
    label: String,
    price: Double,
    color: Color,
    bold: Boolean = false
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = if (bold) color else color.copy(alpha = 0.92f),
            fontWeight = if (bold) FontWeight.Bold else FontWeight.Medium
        )
        Text(
            text = "${"%.2f".format(price)} $",
            style = MaterialTheme.typography.labelLarge,
            color = color,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun FvgFiboFullscreenDialog(
    guide: VisualConceptGuide,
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
                            .testTag("close_fvg_dialog_button")
                    ) {
                        Icon(Icons.Default.Close, contentDescription = "Fermer le schéma", tint = IceWhite)
                    }
                }

                FvgFiboDiagram(type = guide.type, height = 272.dp)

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
