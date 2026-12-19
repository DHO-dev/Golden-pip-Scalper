package com.example.ui.components

import android.graphics.Paint
import android.graphics.Typeface
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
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
import com.example.ui.theme.IceWhite
import com.example.ui.theme.MutedSlateText
import com.example.ui.theme.TradeBlue
import com.example.ui.theme.TradeBlueBright

private fun DrawScope.miniLabel(
    text: String,
    x: Float,
    y: Float,
    color: Color,
    sizePx: Float = 20f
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
fun StepMiniDiagram(
    type: DiagramType,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(DeepObsidian)
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Canvas(modifier = Modifier.fillMaxWidth().height(118.dp)) {
            val w = size.width
            val h = size.height

            for (i in 1..3) {
                val y = h * i / 4f
                drawLine(GridLineDark, Offset(0f, y), Offset(w, y), 1f)
            }

            when (type) {
                DiagramType.ORDER_TYPES -> {
                    val midY = h * 0.50f
                    drawLine(TradeBlueBright, Offset(0f, midY), Offset(w, midY), 2.4f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 6f)))
                    drawCircle(BullGreenBright, 9f, Offset(w * 0.24f, h * 0.20f))
                    drawCircle(BearRedBright, 9f, Offset(w * 0.76f, h * 0.20f))
                    drawCircle(BullGreen, 9f, Offset(w * 0.24f, h * 0.80f))
                    drawCircle(BearRed, 9f, Offset(w * 0.76f, h * 0.80f))
                    drawLine(BullGreenBright.copy(alpha = 0.5f), Offset(w * 0.24f, h * 0.24f), Offset(w * 0.24f, midY), 2f)
                    drawLine(BearRedBright.copy(alpha = 0.5f), Offset(w * 0.76f, h * 0.24f), Offset(w * 0.76f, midY), 2f)
                    drawLine(BullGreen.copy(alpha = 0.5f), Offset(w * 0.24f, midY), Offset(w * 0.24f, h * 0.76f), 2f)
                    drawLine(BearRed.copy(alpha = 0.5f), Offset(w * 0.76f, midY), Offset(w * 0.76f, h * 0.76f), 2f)
                    drawCircle(TradeBlue, 11f, Offset(w * 0.50f, midY))

                    miniLabel("Buy Stop (cassure)", w * 0.24f, h * 0.11f, BullGreenBright, 18f)
                    miniLabel("Sell Limit (rebond)", w * 0.76f, h * 0.11f, BearRedBright, 18f)
                    miniLabel("Prix actuel", w * 0.50f, midY - 16f, IceWhite, 18f)
                    miniLabel("Buy Limit (repli)", w * 0.24f, h * 0.96f, BullGreenBright, 18f)
                    miniLabel("Sell Stop (cassure)", w * 0.76f, h * 0.96f, BearRedBright, 18f)
                }

                DiagramType.CANDLE_ANATOMY -> {
                    val bx = w * 0.24f
                    drawLine(BullGreen, Offset(bx, h * 0.14f), Offset(bx, h * 0.84f), 3.5f)
                    drawRect(BullGreen, Offset(bx - 18f, h * 0.30f), Size(36f, h * 0.38f))
                    miniLabel("Haussier", bx, h * 0.96f, BullGreenBright, 18f)
                    miniLabel("High", bx, h * 0.10f, IceWhite, 16f)

                    val rx = w * 0.56f
                    drawLine(BearRed, Offset(rx, h * 0.16f), Offset(rx, h * 0.84f), 3.5f)
                    drawRect(BearRed, Offset(rx - 18f, h * 0.28f), Size(36f, h * 0.40f))
                    miniLabel("Baissier", rx, h * 0.96f, BearRedBright, 18f)
                    miniLabel("Corps", rx, h * 0.52f, IceWhite, 15f)

                    val dx = w * 0.84f
                    drawLine(TradeBlueBright, Offset(dx, h * 0.22f), Offset(dx, h * 0.78f), 3f)
                    drawLine(TradeBlueBright, Offset(dx - 16f, h * 0.50f), Offset(dx + 16f, h * 0.50f), 4f)
                    miniLabel("Doji", dx, h * 0.96f, TradeBlueBright, 18f)
                    miniLabel("Indécision", dx, h * 0.14f, TradeBlueBright, 16f)
                }

                DiagramType.SUPPORT_RESISTANCE -> {
                    drawRect(BearRed.copy(alpha = 0.22f), Offset(0f, h * 0.10f), Size(w, h * 0.18f))
                    drawRect(BullGreen.copy(alpha = 0.22f), Offset(0f, h * 0.72f), Size(w, h * 0.18f))
                    val path = Path().apply {
                        moveTo(w * 0.05f, h * 0.74f)
                        lineTo(w * 0.22f, h * 0.24f)
                        lineTo(w * 0.40f, h * 0.75f)
                        lineTo(w * 0.58f, h * 0.22f)
                        lineTo(w * 0.76f, h * 0.72f)
                        lineTo(w * 0.94f, h * 0.14f)
                    }
                    drawPath(path, TradeBlueBright, style = Stroke(3.8f, cap = StrokeCap.Round))
                    miniLabel("RÉSISTANCE (Offre)", w * 0.50f, h * 0.22f, BearRedBright, 18f)
                    miniLabel("SUPPORT (Demande)", w * 0.50f, h * 0.84f, BullGreenBright, 18f)
                }

                DiagramType.RISK_BALANCE -> {
                    drawRect(BearRed, Offset(w * 0.18f, h * 0.54f), Size(w * 0.22f, h * 0.30f))
                    drawRect(BullGreen, Offset(w * 0.58f, h * 0.14f), Size(w * 0.22f, h * 0.70f))
                    drawLine(TradeBlueBright, Offset(w * 0.08f, h * 0.84f), Offset(w * 0.92f, h * 0.84f), 2.5f)
                    drawLine(TradeBlue, Offset(w * 0.40f, h * 0.54f), Offset(w * 0.58f, h * 0.14f), 2.4f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f)))
                    miniLabel("Risque 1R", w * 0.29f, h * 0.46f, BearRedBright, 19f)
                    miniLabel("Gain 2.5R", w * 0.69f, h * 0.09f, BullGreenBright, 19f)
                    miniLabel("SL (-1 % max)", w * 0.29f, h * 0.96f, BearRedBright, 17f)
                    miniLabel("TP (R:R ≥ 1:2)", w * 0.69f, h * 0.96f, BullGreenBright, 17f)
                }

                DiagramType.EMOTION_CYCLE -> {
                    val path = Path().apply {
                        moveTo(w * 0.04f, h * 0.62f)
                        cubicTo(w * 0.18f, h * 0.10f, w * 0.34f, h * 0.10f, w * 0.44f, h * 0.52f)
                        cubicTo(w * 0.56f, h * 0.92f, w * 0.72f, h * 0.78f, w * 0.94f, h * 0.28f)
                    }
                    drawPath(path, TradeBlueBright, style = Stroke(3.8f))
                    drawCircle(BearRedBright, 9f, Offset(w * 0.26f, h * 0.23f))
                    drawCircle(BearRed, 9f, Offset(w * 0.60f, h * 0.80f))
                    drawCircle(BullGreenBright, 9f, Offset(w * 0.93f, h * 0.30f))
                    miniLabel("FOMO", w * 0.26f, h * 0.11f, BearRedBright, 18f)
                    miniLabel("Panique / Revanche", w * 0.58f, h * 0.95f, BearRedBright, 17f)
                    miniLabel("Discipline", w * 0.84f, h * 0.17f, BullGreenBright, 18f)
                }

                DiagramType.DISCIPLINE_GRID -> {
                    val cols = 10
                    val rows = 3
                    val cellW = (w - 36f) / cols
                    val cellH = (h - 30f) / rows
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
                    miniLabel("Objectif : 30 trades consécutifs 100 % conformes au plan", w * 0.5f, h * 0.96f, IceWhite, 17f)
                }

                DiagramType.EQUITY_CURVE -> {
                    val path = Path().apply {
                        moveTo(w * 0.04f, h * 0.80f)
                        lineTo(w * 0.16f, h * 0.66f)
                        lineTo(w * 0.26f, h * 0.74f)
                        lineTo(w * 0.40f, h * 0.48f)
                        lineTo(w * 0.50f, h * 0.56f)
                        lineTo(w * 0.66f, h * 0.30f)
                        lineTo(w * 0.76f, h * 0.38f)
                        lineTo(w * 0.95f, h * 0.12f)
                    }
                    drawPath(path, BullGreenBright, style = Stroke(4.2f, cap = StrokeCap.Round))
                    drawCircle(TradeBlueBright, 7f, Offset(w * 0.95f, h * 0.12f))
                    miniLabel("Drawdown contrôlé", w * 0.28f, h * 0.92f, BearRedBright, 17f)
                    miniLabel("Scaling", w * 0.86f, h * 0.09f, BullGreenBright, 18f)
                }
            }
        }

        // Légende compacte sous le schéma
        val caption = when (type) {
            DiagramType.ORDER_TYPES -> "LIMIT = attendre un meilleur prix • STOP = entrer sur une cassure"
            DiagramType.CANDLE_ANATOMY -> "Les mèches montrent le rejet • Le corps montre la force du camp vainqueur"
            DiagramType.SUPPORT_RESISTANCE -> "Les zones clés fonctionnent comme des planchers (Support) et plafonds (Résistance)"
            DiagramType.RISK_BALANCE -> "Avec R:R 1:2.5, un seul gain efface plus de 2 pertes"
            DiagramType.EMOTION_CYCLE -> "Passer du trading émotionnel à l'exécution mécanique calme"
            DiagramType.DISCIPLINE_GRID -> "Vert : validé • Bleu : en cours • Gris : restant"
            DiagramType.EQUITY_CURVE -> "La rentabilité se mesure sur des mois, pas sur un seul trade"
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(6.dp)
                    .clip(RoundedCornerShape(3.dp))
                    .background(TradeBlueBright)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = caption,
                style = MaterialTheme.typography.labelSmall,
                color = MutedSlateText
            )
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

        drawRect(TradeBlue.copy(alpha = 0.55f), Offset(xForHour(0f), 8f), Size(xForHour(7f) - xForHour(0f), h - 22f))
        drawRect(BullGreen.copy(alpha = 0.68f), Offset(xForHour(7f), 8f), Size(xForHour(13f) - xForHour(7f), h - 22f))
        drawRect(BearRed.copy(alpha = 0.85f), Offset(xForHour(13f), 4f), Size(xForHour(16f) - xForHour(13f), h - 18f))
        drawRect(TradeBlueBright.copy(alpha = 0.55f), Offset(xForHour(16f), 8f), Size(xForHour(21f) - xForHour(16f), h - 22f))
        drawRect(BorderNavy, Offset(xForHour(21f), 14f), Size(xForHour(24f) - xForHour(21f), h - 28f))

        listOf(0f, 6f, 12f, 18f, 24f).forEach { hr ->
            drawLine(DeepObsidian, Offset(xForHour(hr), 0f), Offset(xForHour(hr), h), 1.5f)
        }
    }
}
