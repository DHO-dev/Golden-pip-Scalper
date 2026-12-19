package com.example.ui.components

import android.graphics.Paint
import android.graphics.Typeface
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.unit.dp
import com.example.data.SmcDiagramKind
import com.example.data.SndFormationKind
import com.example.ui.theme.BearRed
import com.example.ui.theme.BearRedBright
import com.example.ui.theme.BorderNavy
import com.example.ui.theme.BullGreen
import com.example.ui.theme.BullGreenBright
import com.example.ui.theme.DeepObsidian
import com.example.ui.theme.GridLineDark
import com.example.ui.theme.IceWhite
import com.example.ui.theme.TradeBlue
import com.example.ui.theme.TradeBlueBright

private fun DrawScope.stratLabel(
    text: String,
    x: Float,
    y: Float,
    color: Color,
    sizePx: Float = 19f
) {
    val paint = Paint().apply {
        this.color = color.toArgb()
        textSize = sizePx
        textAlign = Paint.Align.CENTER
        isAntiAlias = true
        typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
    }
    drawContext.canvas.nativeCanvas.drawText(text, x, y, paint)
}

@Composable
fun SmcConceptDiagram(
    kind: SmcDiagramKind,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(142.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(DeepObsidian)
            .padding(10.dp)
    ) {
        Canvas(modifier = Modifier.fillMaxWidth().height(122.dp)) {
            val w = size.width
            val h = size.height
            for (i in 1..3) {
                val y = h * i / 4f
                drawLine(GridLineDark, Offset(0f, y), Offset(w, y), 1f)
            }

            when (kind) {
                SmcDiagramKind.STRUCTURE_BOS_CHOCH -> {
                    val path = Path().apply {
                        moveTo(w * 0.04f, h * 0.80f)
                        lineTo(w * 0.18f, h * 0.45f)
                        lineTo(w * 0.28f, h * 0.65f)
                        lineTo(w * 0.45f, h * 0.25f)
                        lineTo(w * 0.56f, h * 0.48f)
                        lineTo(w * 0.66f, h * 0.22f)
                        lineTo(w * 0.80f, h * 0.72f)
                        lineTo(w * 0.96f, h * 0.86f)
                    }
                    drawPath(path, TradeBlueBright, style = Stroke(3.8f, cap = StrokeCap.Round))
                    drawLine(BullGreenBright, Offset(w * 0.18f, h * 0.45f), Offset(w * 0.42f, h * 0.45f), 2.5f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(7f, 5f)))
                    drawCircle(BullGreenBright, 6f, Offset(w * 0.36f, h * 0.45f))
                    stratLabel("BOS (suite)", w * 0.30f, h * 0.37f, BullGreenBright, 19f)

                    drawLine(BearRedBright, Offset(w * 0.56f, h * 0.48f), Offset(w * 0.84f, h * 0.48f), 2.5f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(7f, 5f)))
                    drawCircle(BearRedBright, 6f, Offset(w * 0.73f, h * 0.48f))
                    stratLabel("CHoCH (retournement)", w * 0.75f, h * 0.40f, BearRedBright, 18f)
                }

                SmcDiagramKind.LIQUIDITY_SWEEP -> {
                    drawLine(BearRed, Offset(w * 0.08f, h * 0.68f), Offset(w * 0.92f, h * 0.68f), 2.2f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f)))
                    drawRect(color = BearRed.copy(alpha = 0.16f), topLeft = Offset(w * 0.08f, h * 0.68f), size = Size(w * 0.84f, h * 0.24f))
                    val path = Path().apply {
                        moveTo(w * 0.06f, h * 0.35f)
                        lineTo(w * 0.20f, h * 0.68f)
                        lineTo(w * 0.32f, h * 0.42f)
                        lineTo(w * 0.44f, h * 0.68f)
                        lineTo(w * 0.54f, h * 0.46f)
                        lineTo(w * 0.64f, h * 0.88f)
                        lineTo(w * 0.76f, h * 0.32f)
                        lineTo(w * 0.92f, h * 0.14f)
                    }
                    drawPath(path, BullGreenBright, style = Stroke(3.6f, cap = StrokeCap.Round))
                    drawCircle(BearRedBright, 8f, Offset(w * 0.64f, h * 0.88f))
                    stratLabel("Equal Lows (SSL / Stops)", w * 0.30f, h * 0.82f, BearRedBright, 18f)
                    stratLabel("SWEEP !", w * 0.68f, h * 0.97f, BearRedBright, 19f)
                    stratLabel("Rebond violent", w * 0.83f, h * 0.12f, BullGreenBright, 18f)
                }

                SmcDiagramKind.ORDER_BLOCK_FVG -> {
                    val x1 = w * 0.22f
                    drawRect(BearRed.copy(alpha = 0.18f), Offset(x1 - 24f, h * 0.56f), Size(w * 0.68f, h * 0.28f))
                    drawLine(BearRed, Offset(x1, h * 0.52f), Offset(x1, h * 0.88f), 2.8f)
                    drawRect(BearRed, Offset(x1 - 12f, h * 0.58f), Size(24f, h * 0.24f))
                    val x2 = w * 0.40f
                    drawLine(BullGreen, Offset(x2, h * 0.14f), Offset(x2, h * 0.72f), 2.8f)
                    drawRect(BullGreen, Offset(x2 - 12f, h * 0.22f), Size(24f, h * 0.46f))
                    drawRect(TradeBlue.copy(alpha = 0.24f), Offset(w * 0.26f, h * 0.34f), Size(w * 0.64f, h * 0.18f))
                    val x3 = w * 0.58f
                    drawLine(BullGreen, Offset(x3, h * 0.08f), Offset(x3, h * 0.34f), 2.8f)
                    drawRect(BullGreen, Offset(x3 - 12f, h * 0.12f), Size(24f, h * 0.18f))
                    val retest = Path().apply {
                        moveTo(w * 0.65f, h * 0.16f)
                        lineTo(w * 0.76f, h * 0.52f)
                        lineTo(w * 0.90f, h * 0.10f)
                    }
                    drawPath(retest, TradeBlueBright, style = Stroke(3.2f, cap = StrokeCap.Round))
                    stratLabel("OB", x1, h * 0.97f, BearRedBright, 19f)
                    stratLabel("FVG (Imbalance)", w * 0.52f, h * 0.46f, IceWhite, 18f)
                    stratLabel("Retest", w * 0.77f, h * 0.66f, TradeBlueBright, 18f)
                }

                SmcDiagramKind.PREMIUM_DISCOUNT -> {
                    drawRect(BearRed.copy(alpha = 0.18f), Offset(w * 0.08f, h * 0.08f), Size(w * 0.84f, h * 0.42f))
                    drawRect(BullGreen.copy(alpha = 0.18f), Offset(w * 0.08f, h * 0.50f), Size(w * 0.84f, h * 0.42f))
                    drawLine(TradeBlueBright, Offset(w * 0.08f, h * 0.50f), Offset(w * 0.92f, h * 0.50f), 2.5f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(9f, 5f)))
                    drawRect(BullGreen.copy(alpha = 0.30f), Offset(w * 0.08f, h * 0.64f), Size(w * 0.84f, h * 0.14f))
                    val path = Path().apply {
                        moveTo(w * 0.12f, h * 0.90f)
                        lineTo(w * 0.48f, h * 0.10f)
                        lineTo(w * 0.72f, h * 0.71f)
                        lineTo(w * 0.90f, h * 0.14f)
                    }
                    drawPath(path, TradeBlueBright, style = Stroke(3.5f, cap = StrokeCap.Round))
                    drawCircle(BullGreenBright, 7f, Offset(w * 0.72f, h * 0.71f))
                    stratLabel("PREMIUM > 50% (Vente)", w * 0.29f, h * 0.22f, BearRedBright, 18f)
                    stratLabel("50% Équilibre", w * 0.24f, h * 0.46f, TradeBlueBright, 17f)
                    stratLabel("DISCOUNT < 50% (Achat)", w * 0.30f, h * 0.90f, BullGreenBright, 18f)
                    stratLabel("OTE 0.618–0.786", w * 0.74f, h * 0.84f, IceWhite, 17f)
                }
            }
        }
    }
}

@Composable
fun SndFormationDiagram(
    kind: SndFormationKind,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(132.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(DeepObsidian)
            .padding(10.dp)
    ) {
        Canvas(modifier = Modifier.fillMaxWidth().height(112.dp)) {
            val w = size.width
            val h = size.height
            for (i in 1..3) {
                val y = h * i / 4f
                drawLine(GridLineDark, Offset(0f, y), Offset(w, y), 1f)
            }

            when (kind) {
                SndFormationKind.DBR -> {
                    drawRect(BullGreen.copy(alpha = 0.22f), Offset(w * 0.34f, h * 0.60f), Size(w * 0.62f, h * 0.24f))
                    drawLine(BullGreen, Offset(w * 0.34f, h * 0.60f), Offset(w * 0.96f, h * 0.60f), 1.8f)
                    val path = Path().apply {
                        moveTo(w * 0.06f, h * 0.16f)
                        lineTo(w * 0.36f, h * 0.72f)
                        lineTo(w * 0.48f, h * 0.70f)
                        lineTo(w * 0.66f, h * 0.18f)
                        lineTo(w * 0.80f, h * 0.62f)
                        lineTo(w * 0.95f, h * 0.12f)
                    }
                    drawPath(path, BullGreenBright, style = Stroke(3.6f, cap = StrokeCap.Round))
                    drawCircle(TradeBlueBright, 6f, Offset(w * 0.80f, h * 0.62f))
                    stratLabel("DROP", w * 0.16f, h * 0.56f, BearRedBright, 17f)
                    stratLabel("BASE (Demande)", w * 0.48f, h * 0.93f, BullGreenBright, 17f)
                    stratLabel("RALLY", w * 0.56f, h * 0.22f, BullGreenBright, 17f)
                    stratLabel("1er Retest", w * 0.82f, h * 0.78f, TradeBlueBright, 17f)
                }

                SndFormationKind.RBR -> {
                    drawRect(BullGreen.copy(alpha = 0.22f), Offset(w * 0.36f, h * 0.44f), Size(w * 0.60f, h * 0.18f))
                    drawLine(BullGreen, Offset(w * 0.36f, h * 0.44f), Offset(w * 0.96f, h * 0.44f), 1.8f)
                    val path = Path().apply {
                        moveTo(w * 0.06f, h * 0.88f)
                        lineTo(w * 0.36f, h * 0.52f)
                        lineTo(w * 0.50f, h * 0.50f)
                        lineTo(w * 0.68f, h * 0.16f)
                        lineTo(w * 0.80f, h * 0.46f)
                        lineTo(w * 0.95f, h * 0.08f)
                    }
                    drawPath(path, BullGreenBright, style = Stroke(3.6f, cap = StrokeCap.Round))
                    drawCircle(TradeBlueBright, 6f, Offset(w * 0.80f, h * 0.46f))
                    stratLabel("RALLY", w * 0.18f, h * 0.62f, BullGreenBright, 17f)
                    stratLabel("BASE", w * 0.46f, h * 0.72f, IceWhite, 17f)
                    stratLabel("RALLY", w * 0.58f, h * 0.18f, BullGreenBright, 17f)
                    stratLabel("Retest", w * 0.83f, h * 0.62f, TradeBlueBright, 17f)
                }

                SndFormationKind.RBD -> {
                    drawRect(BearRed.copy(alpha = 0.22f), Offset(w * 0.34f, h * 0.16f), Size(w * 0.62f, h * 0.24f))
                    drawLine(BearRed, Offset(w * 0.34f, h * 0.40f), Offset(w * 0.96f, h * 0.40f), 1.8f)
                    val path = Path().apply {
                        moveTo(w * 0.06f, h * 0.84f)
                        lineTo(w * 0.36f, h * 0.28f)
                        lineTo(w * 0.48f, h * 0.30f)
                        lineTo(w * 0.66f, h * 0.82f)
                        lineTo(w * 0.80f, h * 0.38f)
                        lineTo(w * 0.95f, h * 0.88f)
                    }
                    drawPath(path, BearRedBright, style = Stroke(3.6f, cap = StrokeCap.Round))
                    drawCircle(TradeBlueBright, 6f, Offset(w * 0.80f, h * 0.38f))
                    stratLabel("RALLY", w * 0.16f, h * 0.48f, BullGreenBright, 17f)
                    stratLabel("BASE (Offre)", w * 0.48f, h * 0.13f, BearRedBright, 17f)
                    stratLabel("DROP", w * 0.56f, h * 0.88f, BearRedBright, 17f)
                    stratLabel("1er Retest", w * 0.82f, h * 0.28f, TradeBlueBright, 17f)
                }

                SndFormationKind.DBD -> {
                    drawRect(BearRed.copy(alpha = 0.22f), Offset(w * 0.36f, h * 0.38f), Size(w * 0.60f, h * 0.18f))
                    drawLine(BearRed, Offset(w * 0.36f, h * 0.56f), Offset(w * 0.96f, h * 0.56f), 1.8f)
                    val path = Path().apply {
                        moveTo(w * 0.06f, h * 0.12f)
                        lineTo(w * 0.36f, h * 0.48f)
                        lineTo(w * 0.50f, h * 0.50f)
                        lineTo(w * 0.68f, h * 0.84f)
                        lineTo(w * 0.80f, h * 0.54f)
                        lineTo(w * 0.95f, h * 0.92f)
                    }
                    drawPath(path, BearRedBright, style = Stroke(3.6f, cap = StrokeCap.Round))
                    drawCircle(TradeBlueBright, 6f, Offset(w * 0.80f, h * 0.54f))
                    stratLabel("DROP", w * 0.18f, h * 0.38f, BearRedBright, 17f)
                    stratLabel("BASE", w * 0.46f, h * 0.32f, IceWhite, 17f)
                    stratLabel("DROP", w * 0.58f, h * 0.92f, BearRedBright, 17f)
                    stratLabel("Retest", w * 0.83f, h * 0.46f, TradeBlueBright, 17f)
                }
            }
            drawLine(BorderNavy, Offset(0f, h), Offset(w, h), 1f)
        }
    }
}
