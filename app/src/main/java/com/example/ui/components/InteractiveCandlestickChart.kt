package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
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
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.Candle
import com.example.data.ChartScenario
import com.example.data.TechnicalIndicators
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
import com.example.ui.theme.TradeBlue
import com.example.ui.theme.TradeBlueBright
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt

@Composable
fun InteractiveCandlestickChart(
    scenario: ChartScenario,
    indicators: TechnicalIndicators,
    visibleCount: Int,
    startOffset: Int,
    showZones: Boolean,
    showEma: Boolean,
    showTradePlan: Boolean,
    showRsi: Boolean,
    showMacd: Boolean,
    selectedCandleIndex: Int?,
    onSelectCandle: (Int?) -> Unit,
    onShiftOffset: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val safeStart = startOffset.coerceIn(0, (scenario.candles.size - visibleCount).coerceAtLeast(0))
    val safeEnd = (safeStart + visibleCount).coerceAtMost(scenario.candles.size)
    val slice = scenario.candles.subList(safeStart, safeEnd)
    val activeCandle: Candle? = selectedCandleIndex?.let { scenario.candles.getOrNull(it) } ?: slice.lastOrNull()

    var dragAccumulator by remember { mutableFloatStateOf(0f) }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(DeepObsidian)
            .padding(12.dp)
    ) {
        // Bandeau d'inspection OHLC en direct
        if (activeCandle != null) {
            val isBull = activeCandle.close >= activeCandle.open
            val candleColor = if (isBull) BullGreenBright else BearRedBright
            val diff = activeCandle.close - activeCandle.open
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = SlateElevated,
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, BorderNavy)
            ) {
                Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${scenario.timeframe} • ${activeCandle.timeLabel} GMT",
                            style = MaterialTheme.typography.labelMedium,
                            color = TradeBlueBright,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${if (diff >= 0) "+" else ""}${"%.2f".format(diff)} $",
                            style = MaterialTheme.typography.labelMedium,
                            color = candleColor,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        OhlcChip("O", activeCandle.open, IceWhite)
                        OhlcChip("H", activeCandle.high, BullGreenBright)
                        OhlcChip("L", activeCandle.low, BearRedBright)
                        OhlcChip("C", activeCandle.close, candleColor)
                    }
                    activeCandle.annotation?.let { note ->
                        Spacer(modifier = Modifier.height(5.dp))
                        Text(
                            text = "Repère : $note",
                            style = MaterialTheme.typography.labelSmall,
                            color = TradeBlueBright
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Calcul des bornes de prix
        val minLow = remember(slice, showZones, showTradePlan) {
            var m = slice.minOf { it.low }
            if (showZones) {
                scenario.zones.forEach { m = min(m, it.lowPrice) }
            }
            if (showTradePlan) {
                m = min(m, min(scenario.tradePlan.stopLossPrice, scenario.tradePlan.takeProfitPrice))
            }
            m - 2.5f
        }
        val maxHigh = remember(slice, showZones, showTradePlan) {
            var m = slice.maxOf { it.high }
            if (showZones) {
                scenario.zones.forEach { m = max(m, it.highPrice) }
            }
            if (showTradePlan) {
                m = max(m, max(scenario.tradePlan.stopLossPrice, scenario.tradePlan.takeProfitPrice))
            }
            m + 2.5f
        }
        val priceRange = (maxHigh - minLow).coerceAtLeast(1f)

        // Graphique principal chandeliers + S/R + EMA + Plan Trade
        Box(modifier = Modifier.fillMaxWidth()) {
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(225.dp)
                    .pointerInput(scenario.id, safeStart, slice.size) {
                        detectTapGestures { offset ->
                            val chartWidth = size.width.toFloat() - 56f
                            if (chartWidth > 0f && slice.isNotEmpty()) {
                                val slot = (offset.x / chartWidth * slice.size).toInt().coerceIn(0, slice.lastIndex)
                                onSelectCandle(slice[slot].index)
                            }
                        }
                    }
                    .pointerInput(scenario.id) {
                        detectHorizontalDragGestures(
                            onDragStart = { dragAccumulator = 0f },
                            onHorizontalDrag = { _, dragAmount ->
                                dragAccumulator += dragAmount
                                val stepPx = 28f
                                if (abs(dragAccumulator) >= stepPx) {
                                    val shift = (-dragAccumulator / stepPx).roundToInt()
                                    dragAccumulator = 0f
                                    if (shift != 0) onShiftOffset(shift)
                                }
                            }
                        )
                    }
            ) {
                val rightAxisWidth = 56f
                val plotWidth = size.width - rightAxisWidth
                val plotHeight = size.height
                val slotWidth = plotWidth / slice.size.coerceAtLeast(1)

                fun priceToY(p: Float): Float =
                    plotHeight - ((p - minLow) / priceRange) * plotHeight

                // Grille horizontale
                val gridLines = 4
                for (g in 0..gridLines) {
                    val y = plotHeight * g / gridLines
                    drawLine(
                        color = GridLineDark,
                        start = Offset(0f, y),
                        end = Offset(plotWidth, y),
                        strokeWidth = 1f
                    )
                }

                // Zones Support / Résistance
                if (showZones) {
                    scenario.zones.forEach { zone ->
                        val topY = priceToY(zone.highPrice)
                        val bottomY = priceToY(zone.lowPrice)
                        val color = if (zone.isResistance) BearRed else BullGreen
                        drawRect(
                            color = color.copy(alpha = 0.14f),
                            topLeft = Offset(0f, topY),
                            size = Size(plotWidth, (bottomY - topY).coerceAtLeast(3f))
                        )
                        drawLine(
                            color = color.copy(alpha = 0.65f),
                            start = Offset(0f, topY),
                            end = Offset(plotWidth, topY),
                            strokeWidth = 1.4f,
                            pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f))
                        )
                        drawLine(
                            color = color.copy(alpha = 0.65f),
                            start = Offset(0f, bottomY),
                            end = Offset(plotWidth, bottomY),
                            strokeWidth = 1.4f,
                            pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f))
                        )
                    }
                }

                // Overlay Plan de Trade (SL / Entrée / TP)
                if (showTradePlan) {
                    val tp = scenario.tradePlan
                    val yEntry = priceToY(tp.entryPrice)
                    val ySl = priceToY(tp.stopLossPrice)
                    val yTp = priceToY(tp.takeProfitPrice)

                    val startX = plotWidth * 0.42f
                    val boxW = plotWidth - startX

                    // Zone TP (verte)
                    drawRect(
                        color = BullGreen.copy(alpha = 0.12f),
                        topLeft = Offset(startX, min(yEntry, yTp)),
                        size = Size(boxW, abs(yTp - yEntry))
                    )
                    // Zone SL (rouge)
                    drawRect(
                        color = BearRed.copy(alpha = 0.14f),
                        topLeft = Offset(startX, min(yEntry, ySl)),
                        size = Size(boxW, abs(ySl - yEntry))
                    )

                    drawLine(
                        color = BullGreenBright,
                        start = Offset(startX, yTp),
                        end = Offset(plotWidth, yTp),
                        strokeWidth = 2f
                    )
                    drawLine(
                        color = BearRedBright,
                        start = Offset(startX, ySl),
                        end = Offset(plotWidth, ySl),
                        strokeWidth = 2f
                    )
                    drawLine(
                        color = TradeBlueBright,
                        start = Offset(startX, yEntry),
                        end = Offset(plotWidth, yEntry),
                        strokeWidth = 2f,
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 5f))
                    )
                }

                // Chandeliers japonais
                slice.forEachIndexed { localIdx, candle ->
                    val centerX = localIdx * slotWidth + slotWidth / 2f
                    val bodyWidth = (slotWidth * 0.62f).coerceAtLeast(4f)
                    val isBull = candle.close >= candle.open
                    val color = if (isBull) BullGreen else BearRed

                    // Mèche
                    drawLine(
                        color = color,
                        start = Offset(centerX, priceToY(candle.high)),
                        end = Offset(centerX, priceToY(candle.low)),
                        strokeWidth = 2f
                    )

                    // Corps
                    val topBody = priceToY(max(candle.open, candle.close))
                    val bottomBody = priceToY(min(candle.open, candle.close))
                    drawRect(
                        color = color,
                        topLeft = Offset(centerX - bodyWidth / 2f, topBody),
                        size = Size(bodyWidth, (bottomBody - topBody).coerceAtLeast(2.5f))
                    )

                    // Point bleu si annotation pédagogique
                    if (candle.annotation != null) {
                        drawCircle(
                            color = TradeBlueBright,
                            radius = 5f,
                            center = Offset(centerX, priceToY(candle.high) - 10f)
                        )
                    }

                    // Crosshair vertical si bougie sélectionnée
                    if (selectedCandleIndex == candle.index) {
                        drawLine(
                            color = TradeBlueBright.copy(alpha = 0.75f),
                            start = Offset(centerX, 0f),
                            end = Offset(centerX, plotHeight),
                            strokeWidth = 1.5f,
                            pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 6f))
                        )
                        val yClose = priceToY(candle.close)
                        drawLine(
                            color = TradeBlueBright.copy(alpha = 0.55f),
                            start = Offset(0f, yClose),
                            end = Offset(plotWidth, yClose),
                            strokeWidth = 1.2f,
                            pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 6f))
                        )
                    }
                }

                // Courbes EMA 9 (Bleu) et EMA 21 (Vert clair)
                if (showEma) {
                    val ema9Path = Path()
                    var ema9Started = false
                    val ema21Path = Path()
                    var ema21Started = false

                    slice.forEachIndexed { localIdx, candle ->
                        val x = localIdx * slotWidth + slotWidth / 2f
                        indicators.ema9.getOrNull(candle.index)?.let { val9 ->
                            val y = priceToY(val9)
                            if (!ema9Started) {
                                ema9Path.moveTo(x, y)
                                ema9Started = true
                            } else ema9Path.lineTo(x, y)
                        }
                        indicators.ema21.getOrNull(candle.index)?.let { val21 ->
                            val y = priceToY(val21)
                            if (!ema21Started) {
                                ema21Path.moveTo(x, y)
                                ema21Started = true
                            } else ema21Path.lineTo(x, y)
                        }
                    }

                    if (ema9Started) {
                        drawPath(path = ema9Path, color = TradeBlueBright, style = Stroke(width = 3f))
                    }
                    if (ema21Started) {
                        drawPath(
                            path = ema21Path,
                            color = BullGreenBright.copy(alpha = 0.85f),
                            style = Stroke(width = 2.6f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 6f)))
                        )
                    }
                }
            }

            // Échelle de prix à droite
            Column(
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .height(225.dp)
                    .width(50.dp),
                verticalArrangement = Arrangement.SpaceBetween,
                horizontalAlignment = Alignment.End
            ) {
                for (g in 0..4) {
                    val price = maxHigh - (priceRange * g / 4f)
                    Text(
                        text = "%.0f".format(price),
                        style = MaterialTheme.typography.labelSmall,
                        color = MutedSlateText
                    )
                }
            }
        }

        // Légende compacte
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                if (showEma) {
                    LegendDot("EMA 9", TradeBlueBright)
                    LegendDot("EMA 21", BullGreenBright)
                }
                if (showTradePlan) {
                    LegendDot("TP", BullGreen)
                    LegendDot("SL", BearRed)
                }
            }
            Text(
                text = "Glisser / Toucher",
                style = MaterialTheme.typography.labelSmall,
                color = MutedSlateText
            )
        }

        // Sous-graphique RSI (14)
        if (showRsi) {
            Spacer(modifier = Modifier.height(10.dp))
            val lastRsi = activeCandle?.let { indicators.rsi14.getOrNull(it.index) }
            val rsiColor = when {
                lastRsi == null -> TradeBlueBright
                lastRsi >= 70f -> BearRedBright
                lastRsi <= 30f -> BullGreenBright
                else -> TradeBlueBright
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("RSI (14)", style = MaterialTheme.typography.labelSmall, color = MutedSlateText)
                Text(
                    text = lastRsi?.let { "%.1f".format(it) } ?: "--",
                    style = MaterialTheme.typography.labelSmall,
                    color = rsiColor,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(66.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(SlateElevated.copy(alpha = 0.7f))
            ) {
                val w = size.width
                val h = size.height
                fun rsiY(v: Float) = h - (v.coerceIn(0f, 100f) / 100f) * h

                // Zone surachat (>70) & survente (<30)
                drawRect(color = BearRed.copy(alpha = 0.14f), topLeft = Offset(0f, 0f), size = Size(w, rsiY(70f)))
                drawRect(color = BullGreen.copy(alpha = 0.14f), topLeft = Offset(0f, rsiY(30f)), size = Size(w, h - rsiY(30f)))
                drawLine(BearRed.copy(alpha = 0.6f), Offset(0f, rsiY(70f)), Offset(w, rsiY(70f)), 1f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 6f)))
                drawLine(GridLineDark, Offset(0f, rsiY(50f)), Offset(w, rsiY(50f)), 1f)
                drawLine(BullGreen.copy(alpha = 0.6f), Offset(0f, rsiY(30f)), Offset(w, rsiY(30f)), 1f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 6f)))

                val slotW = w / slice.size.coerceAtLeast(1)
                val path = Path()
                var started = false
                slice.forEachIndexed { localIdx, candle ->
                    val r = indicators.rsi14.getOrNull(candle.index) ?: return@forEachIndexed
                    val x = localIdx * slotW + slotW / 2f
                    val y = rsiY(r)
                    if (!started) {
                        path.moveTo(x, y)
                        started = true
                    } else path.lineTo(x, y)
                }
                if (started) drawPath(path, TradeBlueBright, style = Stroke(2.4f))
            }
        }

        // Sous-graphique MACD (12, 26, 9)
        if (showMacd) {
            Spacer(modifier = Modifier.height(10.dp))
            val lastMacd = activeCandle?.let { indicators.macdLine.getOrNull(it.index) }
            val lastHist = activeCandle?.let { indicators.histogram.getOrNull(it.index) }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("MACD (12, 26, 9)", style = MaterialTheme.typography.labelSmall, color = MutedSlateText)
                Text(
                    text = lastMacd?.let { "%.2f".format(it) } ?: "--",
                    style = MaterialTheme.typography.labelSmall,
                    color = if ((lastHist ?: 0f) >= 0f) BullGreenBright else BearRedBright,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(66.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(SlateElevated.copy(alpha = 0.7f))
            ) {
                val w = size.width
                val h = size.height
                val slotW = w / slice.size.coerceAtLeast(1)
                val vals = slice.flatMap { c ->
                    listOfNotNull(
                        indicators.macdLine.getOrNull(c.index),
                        indicators.signalLine.getOrNull(c.index),
                        indicators.histogram.getOrNull(c.index)
                    )
                }
                val maxAbs = vals.maxOfOrNull { abs(it) }?.coerceAtLeast(0.5f) ?: 1f
                fun mY(v: Float) = h / 2f - (v / maxAbs) * (h * 0.42f)

                drawLine(BorderNavy, Offset(0f, h / 2f), Offset(w, h / 2f), 1f)

                val macdPath = Path()
                var macdStart = false
                val sigPath = Path()
                var sigStart = false

                slice.forEachIndexed { localIdx, c ->
                    val x = localIdx * slotW + slotW / 2f
                    indicators.histogram.getOrNull(c.index)?.let { hv ->
                        val top = min(mY(hv), h / 2f)
                        val bottom = max(mY(hv), h / 2f)
                        drawRect(
                            color = if (hv >= 0f) BullGreen.copy(alpha = 0.7f) else BearRed.copy(alpha = 0.7f),
                            topLeft = Offset(x - slotW * 0.25f, top),
                            size = Size((slotW * 0.5f).coerceAtLeast(3f), (bottom - top).coerceAtLeast(1.5f))
                        )
                    }
                    indicators.macdLine.getOrNull(c.index)?.let { mv ->
                        val y = mY(mv)
                        if (!macdStart) { macdPath.moveTo(x, y); macdStart = true } else macdPath.lineTo(x, y)
                    }
                    indicators.signalLine.getOrNull(c.index)?.let { sv ->
                        val y = mY(sv)
                        if (!sigStart) { sigPath.moveTo(x, y); sigStart = true } else sigPath.lineTo(x, y)
                    }
                }
                if (macdStart) drawPath(macdPath, TradeBlueBright, style = Stroke(2.2f))
                if (sigStart) drawPath(sigPath, BearRedBright, style = Stroke(2f))
            }
        }
    }
}

@Composable
private fun OhlcChip(label: String, value: Float, color: Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(text = "$label ", style = MaterialTheme.typography.labelSmall, color = MutedSlateText)
        Text(
            text = "%.2f".format(value),
            style = MaterialTheme.typography.labelSmall,
            color = color,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun LegendDot(label: String, color: Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .width(8.dp)
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(color)
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(text = label, style = MaterialTheme.typography.labelSmall, color = MutedSlateText)
    }
}
