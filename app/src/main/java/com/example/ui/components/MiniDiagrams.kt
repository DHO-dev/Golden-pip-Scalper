package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.example.data.DiagramType
import com.example.data.PatternKind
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
fun StepMiniDiagram(
    type: DiagramType,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(118.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(DeepObsidian)
            .padding(10.dp)
    ) {
        Canvas(modifier = Modifier.fillMaxWidth().height(98.dp)) {
            val w = size.width
            val h = size.height

            // Subtle background grid
            for (i in 1..3) {
                val y = h * i / 4f
                drawLine(GridLineDark, Offset(0f, y), Offset(w, y), 1f)
            }

            when (type) {
                DiagramType.ORDER_TYPES -> {
                    val midY = h * 0.5f
                    drawLine(TradeBlueBright, Offset(0f, midY), Offset(w, midY), 2.4f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 6f)))
                    // Buy Stop & Sell Limit above
                    drawCircle(BullGreenBright, 9f, Offset(w * 0.28f, h * 0.2f))
                    drawCircle(BearRedBright, 9f, Offset(w * 0.72f, h * 0.2f))
                    // Buy Limit & Sell Stop below
                    drawCircle(BullGreen, 9f, Offset(w * 0.28f, h * 0.8f))
                    drawCircle(BearRed, 9f, Offset(w * 0.72f, h * 0.8f))
                    // Vertical connectors
                    drawLine(BullGreenBright.copy(alpha = 0.5f), Offset(w * 0.28f, h * 0.24f), Offset(w * 0.28f, midY), 2f)
                    drawLine(BearRedBright.copy(alpha = 0.5f), Offset(w * 0.72f, h * 0.24f), Offset(w * 0.72f, midY), 2f)
                    drawLine(BullGreen.copy(alpha = 0.5f), Offset(w * 0.28f, midY), Offset(w * 0.28f, h * 0.76f), 2f)
                    drawLine(BearRed.copy(alpha = 0.5f), Offset(w * 0.72f, midY), Offset(w * 0.72f, h * 0.76f), 2f)
                    // Current market dot
                    drawCircle(TradeBlue, 12f, Offset(w * 0.5f, midY))
                }

                DiagramType.CANDLE_ANATOMY -> {
                    // Bull candle left
                    val bx = w * 0.30f
                    drawLine(BullGreen, Offset(bx, h * 0.1f), Offset(bx, h * 0.9f), 3.5f)
                    drawRect(BullGreen, Offset(bx - 18f, h * 0.3f), Size(36f, h * 0.42f))
                    // Bear candle middle-right
                    val rx = w * 0.62f
                    drawLine(BearRed, Offset(rx, h * 0.14f), Offset(rx, h * 0.88f), 3.5f)
                    drawRect(BearRed, Offset(rx - 18f, h * 0.28f), Size(36f, h * 0.44f))
                    // Small Doji right
                    val dx = w * 0.84f
                    drawLine(TradeBlueBright, Offset(dx, h * 0.22f), Offset(dx, h * 0.78f), 3f)
                    drawLine(TradeBlueBright, Offset(dx - 16f, h * 0.5f), Offset(dx + 16f, h * 0.5f), 4f)
                }

                DiagramType.SUPPORT_RESISTANCE -> {
                    drawRect(BearRed.copy(alpha = 0.2f), Offset(0f, h * 0.1f), Size(w, h * 0.16f))
                    drawRect(BullGreen.copy(alpha = 0.2f), Offset(0f, h * 0.74f), Size(w, h * 0.16f))
                    val path = Path().apply {
                        moveTo(w * 0.05f, h * 0.75f)
                        lineTo(w * 0.22f, h * 0.24f)
                        lineTo(w * 0.40f, h * 0.76f)
                        lineTo(w * 0.58f, h * 0.20f)
                        lineTo(w * 0.76f, h * 0.74f)
                        lineTo(w * 0.95f, h * 0.14f)
                    }
                    drawPath(path, TradeBlueBright, style = Stroke(4f, cap = StrokeCap.Round))
                }

                DiagramType.RISK_BALANCE -> {
                    // Left bar: 1R Risk (red) vs Right bar: 2.5R Reward (green)
                    drawRect(BearRed, Offset(w * 0.20f, h * 0.58f), Size(w * 0.20f, h * 0.34f))
                    drawRect(BullGreen, Offset(w * 0.58f, h * 0.12f), Size(w * 0.20f, h * 0.80f))
                    drawLine(TradeBlueBright, Offset(w * 0.10f, h * 0.92f), Offset(w * 0.90f, h * 0.92f), 3f)
                    drawLine(TradeBlue, Offset(w * 0.40f, h * 0.58f), Offset(w * 0.58f, h * 0.12f), 2.5f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f)))
                }

                DiagramType.EMOTION_CYCLE -> {
                    val path = Path().apply {
                        moveTo(w * 0.04f, h * 0.66f)
                        cubicTo(w * 0.18f, h * 0.1f, w * 0.34f, h * 0.1f, w * 0.44f, h * 0.52f)
                        cubicTo(w * 0.56f, h * 0.95f, w * 0.72f, h * 0.82f, w * 0.96f, h * 0.30f)
                    }
                    drawPath(path, TradeBlueBright, style = Stroke(4f))
                    drawCircle(BearRedBright, 9f, Offset(w * 0.26f, h * 0.22f)) // FOMO
                    drawCircle(BearRed, 9f, Offset(w * 0.60f, h * 0.82f)) // Panique
                    drawCircle(BullGreenBright, 9f, Offset(w * 0.94f, h * 0.32f)) // Discipline
                }

                DiagramType.DISCIPLINE_GRID -> {
                    val cols = 10
                    val rows = 3
                    val cellW = (w - 36f) / cols
                    val cellH = (h - 16f) / rows
                    for (r in 0 until rows) {
                        for (c in 0 until cols) {
                            val idx = r * cols + c
                            val color = when {
                                idx < 18 -> BullGreen
                                idx < 22 -> TradeBlue
                                else -> BorderNavy
                            }
                            drawRoundRect(
                                color = color,
                                topLeft = Offset(18f + c * cellW + 3f, 8f + r * cellH + 3f),
                                size = Size(cellW - 6f, cellH - 6f),
                                cornerRadius = androidx.compose.ui.geometry.CornerRadius(6f, 6f)
                            )
                        }
                    }
                }

                DiagramType.EQUITY_CURVE -> {
                    val path = Path().apply {
                        moveTo(w * 0.04f, h * 0.82f)
                        lineTo(w * 0.16f, h * 0.68f)
                        lineTo(w * 0.26f, h * 0.76f)
                        lineTo(w * 0.40f, h * 0.50f)
                        lineTo(w * 0.50f, h * 0.58f)
                        lineTo(w * 0.66f, h * 0.32f)
                        lineTo(w * 0.76f, h * 0.39f)
                        lineTo(w * 0.96f, h * 0.12f)
                    }
                    drawPath(path, BullGreenBright, style = Stroke(4.5f, cap = StrokeCap.Round))
                    drawCircle(TradeBlueBright, 7f, Offset(w * 0.96f, h * 0.12f))
                }
            }
        }
    }
}

@Composable
fun PatternMiniIcon(
    kind: PatternKind,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(56.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(DeepObsidian)
            .padding(6.dp)
    ) {
        Canvas(modifier = Modifier.size(44.dp)) {
            val w = size.width
            val h = size.height
            when (kind) {
                PatternKind.HAMMER -> {
                    val x = w * 0.5f
                    drawLine(BullGreen, Offset(x, h * 0.15f), Offset(x, h * 0.92f), 2.5f)
                    drawRect(BullGreen, Offset(x - 7f, h * 0.20f), Size(14f, h * 0.22f))
                }
                PatternKind.SHOOTING_STAR -> {
                    val x = w * 0.5f
                    drawLine(BearRed, Offset(x, h * 0.08f), Offset(x, h * 0.85f), 2.5f)
                    drawRect(BearRed, Offset(x - 7f, h * 0.58f), Size(14f, h * 0.22f))
                }
                PatternKind.DOJI -> {
                    val x = w * 0.5f
                    drawLine(TradeBlueBright, Offset(x, h * 0.12f), Offset(x, h * 0.88f), 2.5f)
                    drawLine(TradeBlueBright, Offset(x - 10f, h * 0.5f), Offset(x + 10f, h * 0.5f), 3.5f)
                }
                PatternKind.BULLISH_ENGULFING -> {
                    drawLine(BearRed, Offset(w * 0.32f, h * 0.35f), Offset(w * 0.32f, h * 0.72f), 2f)
                    drawRect(BearRed, Offset(w * 0.22f, h * 0.42f), Size(w * 0.20f, h * 0.22f))
                    drawLine(BullGreen, Offset(w * 0.68f, h * 0.12f), Offset(w * 0.68f, h * 0.88f), 2.5f)
                    drawRect(BullGreen, Offset(w * 0.55f, h * 0.22f), Size(w * 0.26f, h * 0.56f))
                }
                PatternKind.BEARISH_ENGULFING -> {
                    drawLine(BullGreen, Offset(w * 0.32f, h * 0.32f), Offset(w * 0.32f, h * 0.68f), 2f)
                    drawRect(BullGreen, Offset(w * 0.22f, h * 0.40f), Size(w * 0.20f, h * 0.20f))
                    drawLine(BearRed, Offset(w * 0.68f, h * 0.12f), Offset(w * 0.68f, h * 0.88f), 2.5f)
                    drawRect(BearRed, Offset(w * 0.55f, h * 0.22f), Size(w * 0.26f, h * 0.56f))
                }
                PatternKind.MORNING_STAR -> {
                    drawRect(BearRed, Offset(w * 0.12f, h * 0.20f), Size(w * 0.18f, h * 0.46f))
                    drawRect(TradeBlueBright, Offset(w * 0.41f, h * 0.66f), Size(w * 0.18f, h * 0.14f))
                    drawRect(BullGreen, Offset(w * 0.70f, h * 0.18f), Size(w * 0.18f, h * 0.50f))
                }
                PatternKind.DOUBLE_TOP -> {
                    val path = Path().apply {
                        moveTo(w * 0.08f, h * 0.80f)
                        lineTo(w * 0.30f, h * 0.22f)
                        lineTo(w * 0.50f, h * 0.58f)
                        lineTo(w * 0.70f, h * 0.22f)
                        lineTo(w * 0.92f, h * 0.88f)
                    }
                    drawPath(path, BearRedBright, style = Stroke(3f, cap = StrokeCap.Round))
                    drawLine(BorderNavy, Offset(0f, h * 0.58f), Offset(w, h * 0.58f), 1.5f)
                }
                PatternKind.DOUBLE_BOTTOM -> {
                    val path = Path().apply {
                        moveTo(w * 0.08f, h * 0.20f)
                        lineTo(w * 0.30f, h * 0.78f)
                        lineTo(w * 0.50f, h * 0.42f)
                        lineTo(w * 0.70f, h * 0.78f)
                        lineTo(w * 0.92f, h * 0.12f)
                    }
                    drawPath(path, BullGreenBright, style = Stroke(3f, cap = StrokeCap.Round))
                    drawLine(BorderNavy, Offset(0f, h * 0.42f), Offset(w, h * 0.42f), 1.5f)
                }
                PatternKind.HEAD_AND_SHOULDERS -> {
                    val path = Path().apply {
                        moveTo(w * 0.05f, h * 0.72f)
                        lineTo(w * 0.22f, h * 0.42f)
                        lineTo(w * 0.36f, h * 0.68f)
                        lineTo(w * 0.50f, h * 0.16f)
                        lineTo(w * 0.64f, h * 0.68f)
                        lineTo(w * 0.78f, h * 0.42f)
                        lineTo(w * 0.95f, h * 0.86f)
                    }
                    drawPath(path, BearRedBright, style = Stroke(2.8f, cap = StrokeCap.Round))
                }
                PatternKind.ASCENDING_TRIANGLE -> {
                    drawLine(BearRed, Offset(w * 0.08f, h * 0.26f), Offset(w * 0.92f, h * 0.26f), 2.2f)
                    drawLine(BullGreen, Offset(w * 0.08f, h * 0.82f), Offset(w * 0.86f, h * 0.26f), 2.2f)
                    val path = Path().apply {
                        moveTo(w * 0.12f, h * 0.76f)
                        lineTo(w * 0.28f, h * 0.28f)
                        lineTo(w * 0.44f, h * 0.56f)
                        lineTo(w * 0.62f, h * 0.28f)
                        lineTo(w * 0.76f, h * 0.40f)
                        lineTo(w * 0.92f, h * 0.12f)
                    }
                    drawPath(path, TradeBlueBright, style = Stroke(2.4f, cap = StrokeCap.Round))
                }
            }
        }
    }
}

@Composable
fun XauSessionsTimeline(modifier: Modifier = Modifier) {
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(54.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(DeepObsidian)
    ) {
        val w = size.width
        val h = size.height
        fun xForHour(hr: Float) = (hr / 24f) * w

        // 0-7 Asie (bleu)
        drawRect(TradeBlue.copy(alpha = 0.55f), Offset(xForHour(0f), 8f), Size(xForHour(7f) - xForHour(0f), h - 22f))
        // 7-13 Londres (vert)
        drawRect(BullGreen.copy(alpha = 0.68f), Offset(xForHour(7f), 8f), Size(xForHour(13f) - xForHour(7f), h - 22f))
        // 13-16 Overlap Londres/NY (rouge peak)
        drawRect(BearRed.copy(alpha = 0.85f), Offset(xForHour(13f), 4f), Size(xForHour(16f) - xForHour(13f), h - 18f))
        // 16-21 NY (bleu)
        drawRect(TradeBlueBright.copy(alpha = 0.55f), Offset(xForHour(16f), 8f), Size(xForHour(21f) - xForHour(16f), h - 22f))
        // 21-24 Pause / Spread élevé
        drawRect(BorderNavy, Offset(xForHour(21f), 14f), Size(xForHour(24f) - xForHour(21f), h - 28f))

        // Vertical hour markers
        listOf(0f, 6f, 12f, 18f, 24f).forEach { hr ->
            drawLine(DeepObsidian, Offset(xForHour(hr), 0f), Offset(xForHour(hr), h), 1.5f)
        }
    }
}
