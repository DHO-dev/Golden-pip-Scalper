package com.example.ui.components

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
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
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
import com.example.ui.theme.TradeBlue
import com.example.ui.theme.TradeBlueBright

@Composable
fun SmcConceptDiagram(
    kind: SmcDiagramKind,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(126.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(DeepObsidian)
            .padding(10.dp)
    ) {
        Canvas(modifier = Modifier.fillMaxWidth().height(106.dp)) {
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
                        lineTo(w * 0.45f, h * 0.25f) // BOS up
                        lineTo(w * 0.56f, h * 0.48f)
                        lineTo(w * 0.66f, h * 0.22f)
                        lineTo(w * 0.80f, h * 0.72f) // CHoCH down
                        lineTo(w * 0.96f, h * 0.86f)
                    }
                    drawPath(path, TradeBlueBright, style = Stroke(3.8f, cap = StrokeCap.Round))
                    // BOS horizontal line (green)
                    drawLine(
                        BullGreenBright,
                        Offset(w * 0.18f, h * 0.45f),
                        Offset(w * 0.40f, h * 0.45f),
                        2.5f,
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(7f, 5f))
                    )
                    drawCircle(BullGreenBright, 6f, Offset(w * 0.36f, h * 0.45f))
                    // CHoCH horizontal line (red)
                    drawLine(
                        BearRedBright,
                        Offset(w * 0.56f, h * 0.48f),
                        Offset(w * 0.82f, h * 0.48f),
                        2.5f,
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(7f, 5f))
                    )
                    drawCircle(BearRedBright, 6f, Offset(w * 0.73f, h * 0.48f))
                }

                SmcDiagramKind.LIQUIDITY_SWEEP -> {
                    // Equal Lows line (Sell-side Liquidity)
                    drawLine(
                        BearRed,
                        Offset(w * 0.08f, h * 0.68f),
                        Offset(w * 0.92f, h * 0.68f),
                        2.2f,
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f))
                    )
                    drawRect(
                        color = BearRed.copy(alpha = 0.16f),
                        topLeft = Offset(w * 0.08f, h * 0.68f),
                        size = Size(w * 0.84f, h * 0.24f)
                    )
                    val path = Path().apply {
                        moveTo(w * 0.06f, h * 0.35f)
                        lineTo(w * 0.20f, h * 0.68f)
                        lineTo(w * 0.32f, h * 0.42f)
                        lineTo(w * 0.44f, h * 0.68f)
                        lineTo(w * 0.54f, h * 0.46f)
                        lineTo(w * 0.64f, h * 0.88f) // SWEEP below SSL!
                        lineTo(w * 0.76f, h * 0.32f)
                        lineTo(w * 0.92f, h * 0.14f)
                    }
                    drawPath(path, BullGreenBright, style = Stroke(3.6f, cap = StrokeCap.Round))
                    drawCircle(BearRedBright, 8f, Offset(w * 0.64f, h * 0.88f))
                }

                SmcDiagramKind.ORDER_BLOCK_FVG -> {
                    // Candle 1: red Order Block
                    val x1 = w * 0.22f
                    drawRect(BearRed.copy(alpha = 0.18f), Offset(x1 - 24f, h * 0.56f), Size(w * 0.68f, h * 0.28f))
                    drawLine(BearRed, Offset(x1, h * 0.52f), Offset(x1, h * 0.88f), 2.8f)
                    drawRect(BearRed, Offset(x1 - 12f, h * 0.58f), Size(24f, h * 0.24f))
                    // Candle 2: huge impulsive green displacement
                    val x2 = w * 0.40f
                    drawLine(BullGreen, Offset(x2, h * 0.14f), Offset(x2, h * 0.72f), 2.8f)
                    drawRect(BullGreen, Offset(x2 - 12f, h * 0.22f), Size(24f, h * 0.46f))
                    // FVG band between candle 1 high and candle 3 low
                    drawRect(TradeBlue.copy(alpha = 0.22f), Offset(w * 0.26f, h * 0.34f), Size(w * 0.64f, h * 0.18f))
                    // Candle 3: green high
                    val x3 = w * 0.58f
                    drawLine(BullGreen, Offset(x3, h * 0.08f), Offset(x3, h * 0.34f), 2.8f)
                    drawRect(BullGreen, Offset(x3 - 12f, h * 0.12f), Size(24f, h * 0.18f))
                    // Mitigation retest arrow path
                    val retest = Path().apply {
                        moveTo(w * 0.65f, h * 0.16f)
                        lineTo(w * 0.76f, h * 0.52f)
                        lineTo(w * 0.90f, h * 0.10f)
                    }
                    drawPath(retest, TradeBlueBright, style = Stroke(3.2f, cap = StrokeCap.Round))
                }

                SmcDiagramKind.PREMIUM_DISCOUNT -> {
                    // Upper half Premium (Red)
                    drawRect(BearRed.copy(alpha = 0.18f), Offset(w * 0.08f, h * 0.08f), Size(w * 0.84f, h * 0.42f))
                    // Lower half Discount (Green)
                    drawRect(BullGreen.copy(alpha = 0.18f), Offset(w * 0.08f, h * 0.50f), Size(w * 0.84f, h * 0.42f))
                    // 50% Equilibrium line
                    drawLine(
                        TradeBlueBright,
                        Offset(w * 0.08f, h * 0.50f),
                        Offset(w * 0.92f, h * 0.50f),
                        2.5f,
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(9f, 5f))
                    )
                    // OTE band (0.618 - 0.786)
                    drawRect(BullGreen.copy(alpha = 0.28f), Offset(w * 0.08f, h * 0.64f), Size(w * 0.84f, h * 0.14f))
                    val path = Path().apply {
                        moveTo(w * 0.12f, h * 0.90f)
                        lineTo(w * 0.48f, h * 0.10f)
                        lineTo(w * 0.72f, h * 0.71f)
                        lineTo(w * 0.90f, h * 0.14f)
                    }
                    drawPath(path, TradeBlueBright, style = Stroke(3.5f, cap = StrokeCap.Round))
                    drawCircle(BullGreenBright, 7f, Offset(w * 0.72f, h * 0.71f))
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
            .height(114.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(DeepObsidian)
            .padding(10.dp)
    ) {
        Canvas(modifier = Modifier.fillMaxWidth().height(94.dp)) {
            val w = size.width
            val h = size.height
            for (i in 1..3) {
                val y = h * i / 4f
                drawLine(GridLineDark, Offset(0f, y), Offset(w, y), 1f)
            }

            when (kind) {
                SndFormationKind.DBR -> {
                    // Demand zone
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
                }
            }
            // Border guide
            drawLine(BorderNavy, Offset(0f, h), Offset(w, h), 1f)
        }
    }
}
