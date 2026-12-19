package com.example.data

import kotlin.math.abs

object ChartScenariosData {

    fun computeIndicators(candles: List<Candle>): TechnicalIndicators {
        val closes = candles.map { it.close }
        val ema9 = computeEma(closes, 9)
        val ema21 = computeEma(closes, 21)
        val rsi14 = computeRsi(closes, 14)

        val ema12 = computeEma(closes, 12)
        val ema26 = computeEma(closes, 26)
        val macdLine = closes.indices.map { i ->
            val e12 = ema12[i]
            val e26 = ema26[i]
            if (e12 != null && e26 != null) e12 - e26 else null
        }

        val signalLine = computeEmaNullable(macdLine, 9)
        val histogram = closes.indices.map { i ->
            val m = macdLine[i]
            val s = signalLine[i]
            if (m != null && s != null) m - s else null
        }

        return TechnicalIndicators(
            ema9 = ema9,
            ema21 = ema21,
            rsi14 = rsi14,
            macdLine = macdLine,
            signalLine = signalLine,
            histogram = histogram
        )
    }

    private fun computeEma(values: List<Float>, period: Int): List<Float?> {
        if (values.size < period) return List(values.size) { null }
        val result = MutableList<Float?>(values.size) { null }
        val k = 2f / (period + 1f)
        var ema = values.take(period).average().toFloat()
        result[period - 1] = ema
        for (i in period until values.size) {
            ema = (values[i] - ema) * k + ema
            result[i] = ema
        }
        return result
    }

    private fun computeEmaNullable(values: List<Float?>, period: Int): List<Float?> {
        val result = MutableList<Float?>(values.size) { null }
        val validIndices = values.indices.filter { values[it] != null }
        if (validIndices.size < period) return result
        val k = 2f / (period + 1f)
        val start = validIndices.take(period)
        var ema = start.mapNotNull { values[it] }.average().toFloat()
        result[start.last()] = ema
        for (idx in validIndices.drop(period)) {
            val v = values[idx] ?: continue
            ema = (v - ema) * k + ema
            result[idx] = ema
        }
        return result
    }

    private fun computeRsi(closes: List<Float>, period: Int): List<Float?> {
        if (closes.size <= period) return List(closes.size) { null }
        val result = MutableList<Float?>(closes.size) { null }
        var gainSum = 0f
        var lossSum = 0f
        for (i in 1..period) {
            val change = closes[i] - closes[i - 1]
            if (change > 0) gainSum += change else lossSum += abs(change)
        }
        var avgGain = gainSum / period
        var avgLoss = lossSum / period
        result[period] = if (avgLoss == 0f) 100f else 100f - (100f / (1f + avgGain / avgLoss))
        for (i in (period + 1) until closes.size) {
            val change = closes[i] - closes[i - 1]
            val gain = if (change > 0) change else 0f
            val loss = if (change < 0) -change else 0f
            avgGain = ((avgGain * (period - 1)) + gain) / period
            avgLoss = ((avgLoss * (period - 1)) + loss) / period
            result[i] = if (avgLoss == 0f) 100f else 100f - (100f / (1f + avgGain / avgLoss))
        }
        return result
    }

    private fun makeCandles(
        raw: List<List<Float>>,
        startHour: Int = 8,
        annotations: Map<Int, String> = emptyMap()
    ): List<Candle> {
        return raw.mapIndexed { idx, ohlc ->
            val totalMin = startHour * 60 + idx * 15
            val h = (totalMin / 60) % 24
            val m = totalMin % 60
            Candle(
                index = idx,
                timeLabel = "%02d:%02d".format(h, m),
                open = ohlc[0],
                high = ohlc[1],
                low = ohlc[2],
                close = ohlc[3],
                annotation = annotations[idx]
            )
        }
    }

    val scenarios: List<ChartScenario> = listOf(
        ChartScenario(
            id = "uptrend_sr",
            title = "Tendance & S/R",
            timeframe = "H1 • XAUUSD",
            biasLabel = "Haussier",
            biasIsBullish = true,
            description = "Après un repli sain vers la zone de support 2642–2646 $, les acheteurs reprennent la main avec une bougie de rejet (Marteau) avant d'attaquer la résistance 2666 $.",
            patternHighlight = "Rebond sur Support + Inversion de polarité",
            candles = makeCandles(
                raw = listOf(
                    listOf(2628f, 2631f, 2626f, 2630f),
                    listOf(2630f, 2634f, 2629f, 2633f),
                    listOf(2633f, 2636f, 2631f, 2632f),
                    listOf(2632f, 2637f, 2631f, 2636f),
                    listOf(2636f, 2641f, 2635f, 2640f),
                    listOf(2640f, 2645f, 2639f, 2644f),
                    listOf(2644f, 2647f, 2641f, 2642f),
                    listOf(2642f, 2644f, 2638f, 2640f),
                    listOf(2640f, 2646f, 2639f, 2645f),
                    listOf(2645f, 2651f, 2644f, 2650f),
                    listOf(2650f, 2654f, 2649f, 2653f),
                    listOf(2653f, 2656f, 2650f, 2651f),
                    listOf(2651f, 2653f, 2647f, 2648f),
                    listOf(2648f, 2649f, 2643f, 2644f),
                    listOf(2644f, 2646f, 2641.5f, 2645f),
                    listOf(2645f, 2652f, 2644.5f, 2651f),
                    listOf(2651f, 2655f, 2650f, 2654f),
                    listOf(2654f, 2658f, 2652f, 2657f),
                    listOf(2657f, 2662f, 2656f, 2661f),
                    listOf(2661f, 2666f, 2660f, 2664f),
                    listOf(2664f, 2667f, 2661f, 2662f),
                    listOf(2662f, 2664f, 2657f, 2658f),
                    listOf(2658f, 2660f, 2653f, 2655f),
                    listOf(2655f, 2657f, 2650f, 2652f),
                    listOf(2652f, 2654f, 2645f, 2647f),
                    listOf(2647f, 2649f, 2642f, 2648f),
                    listOf(2648f, 2655f, 2647f, 2654f),
                    listOf(2654f, 2659f, 2653f, 2658f),
                    listOf(2658f, 2663f, 2657f, 2662f),
                    listOf(2662f, 2668f, 2661f, 2666f),
                    listOf(2666f, 2671f, 2665f, 2670f),
                    listOf(2670f, 2674f, 2668f, 2672f),
                    listOf(2672f, 2676f, 2670f, 2675f),
                    listOf(2675f, 2678f, 2672f, 2674f),
                    listOf(2674f, 2679f, 2673f, 2678f)
                ),
                startHour = 6,
                annotations = mapOf(
                    14 to "Marteau sur S/R",
                    25 to "Retest validé",
                    29 to "Cassure résistance"
                )
            ),
            zones = listOf(
                SupportResistanceZone("Support clé", 2641.5f, 2646f, isResistance = false),
                SupportResistanceZone("Résistance", 2664f, 2668f, isResistance = true)
            ),
            tradePlan = TradePlanOverlay(
                isBuy = true,
                entryPrice = 2648f,
                stopLossPrice = 2640f,
                takeProfitPrice = 2666f,
                label = "BUY XAUUSD • R:R 1:2.25"
            )
        ),
        ChartScenario(
            id = "double_top",
            title = "Double Sommet (M)",
            timeframe = "M15 • XAUUSD",
            biasLabel = "Baissier",
            biasIsBullish = false,
            description = "L'or échoue deux fois sous la résistance majeure des 2682–2686 $. La cassure franche de la ligne de cou (2668 $) valide le retournement baissier.",
            patternHighlight = "Double Top (M) + Étoile filante",
            candles = makeCandles(
                raw = listOf(
                    listOf(2656f, 2660f, 2655f, 2659f),
                    listOf(2659f, 2664f, 2658f, 2663f),
                    listOf(2663f, 2668f, 2662f, 2667f),
                    listOf(2667f, 2673f, 2666f, 2672f),
                    listOf(2672f, 2677f, 2671f, 2676f),
                    listOf(2676f, 2681f, 2675f, 2680f),
                    listOf(2680f, 2685f, 2678f, 2682f),
                    listOf(2682f, 2686f, 2677f, 2678f),
                    listOf(2678f, 2679f, 2673f, 2674f),
                    listOf(2674f, 2675f, 2669f, 2671f),
                    listOf(2671f, 2672f, 2667f, 2670f),
                    listOf(2670f, 2674f, 2668f, 2673f),
                    listOf(2673f, 2678f, 2672f, 2677f),
                    listOf(2677f, 2682f, 2676f, 2681f),
                    listOf(2681f, 2686f, 2679f, 2680f),
                    listOf(2680f, 2681f, 2674f, 2675f),
                    listOf(2675f, 2676f, 2670f, 2671f),
                    listOf(2671f, 2673f, 2666f, 2667f),
                    listOf(2667f, 2670f, 2665f, 2669f),
                    listOf(2669f, 2670f, 2662f, 2663f),
                    listOf(2663f, 2665f, 2658f, 2659f),
                    listOf(2659f, 2661f, 2654f, 2656f),
                    listOf(2656f, 2658f, 2651f, 2653f),
                    listOf(2653f, 2656f, 2650f, 2654f),
                    listOf(2654f, 2655f, 2648f, 2650f),
                    listOf(2650f, 2652f, 2646f, 2648f),
                    listOf(2648f, 2651f, 2645f, 2647f),
                    listOf(2647f, 2650f, 2643f, 2645f),
                    listOf(2645f, 2647f, 2641f, 2643f),
                    listOf(2643f, 2646f, 2640f, 2644f),
                    listOf(2644f, 2645f, 2639f, 2641f),
                    listOf(2641f, 2644f, 2638f, 2642f),
                    listOf(2642f, 2646f, 2640f, 2645f),
                    listOf(2645f, 2648f, 2643f, 2646f),
                    listOf(2646f, 2649f, 2644f, 2647f)
                ),
                startHour = 10,
                annotations = mapOf(
                    7 to "Sommet 1",
                    14 to "Sommet 2 (Rejet)",
                    19 to "Cassure Ligne de Cou"
                )
            ),
            zones = listOf(
                SupportResistanceZone("Résistance (M)", 2681.5f, 2686f, isResistance = true),
                SupportResistanceZone("Ligne de cou", 2666.5f, 2669.5f, isResistance = false)
            ),
            tradePlan = TradePlanOverlay(
                isBuy = false,
                entryPrice = 2666f,
                stopLossPrice = 2675f,
                takeProfitPrice = 2646f,
                label = "SELL XAUUSD • R:R 1:2.22"
            )
        ),
        ChartScenario(
            id = "double_bottom",
            title = "Double Creux (W)",
            timeframe = "H1 • XAUUSD",
            biasLabel = "Haussier",
            biasIsBullish = true,
            description = "Deux rejets vendeurs successifs défendent solidement le support rond des 2600 $. Le franchissement de la ligne de cou déclenche l'impulsion vers 2635 $.",
            patternHighlight = "Double Bottom (W) sur chiffre rond 2600 $",
            candles = makeCandles(
                raw = listOf(
                    listOf(2630f, 2632f, 2626f, 2627f),
                    listOf(2627f, 2629f, 2622f, 2623f),
                    listOf(2623f, 2625f, 2617f, 2619f),
                    listOf(2619f, 2620f, 2612f, 2613f),
                    listOf(2613f, 2615f, 2607f, 2608f),
                    listOf(2608f, 2610f, 2602f, 2603f),
                    listOf(2603f, 2607f, 2599.5f, 2606f),
                    listOf(2606f, 2611f, 2605f, 2610f),
                    listOf(2610f, 2615f, 2609f, 2614f),
                    listOf(2614f, 2618f, 2612f, 2616f),
                    listOf(2616f, 2617f, 2611f, 2612f),
                    listOf(2612f, 2614f, 2607f, 2608f),
                    listOf(2608f, 2610f, 2603f, 2605f),
                    listOf(2605f, 2606f, 2600f, 2604f),
                    listOf(2604f, 2610f, 2602.5f, 2609f),
                    listOf(2609f, 2614f, 2608f, 2613f),
                    listOf(2613f, 2619f, 2612f, 2618f),
                    listOf(2618f, 2622f, 2616f, 2621f),
                    listOf(2621f, 2623f, 2617f, 2619f),
                    listOf(2619f, 2625f, 2618f, 2624f),
                    listOf(2624f, 2629f, 2623f, 2628f),
                    listOf(2628f, 2632f, 2626f, 2631f),
                    listOf(2631f, 2636f, 2630f, 2635f),
                    listOf(2635f, 2638f, 2633f, 2636f),
                    listOf(2636f, 2641f, 2635f, 2640f),
                    listOf(2640f, 2642f, 2636f, 2638f),
                    listOf(2638f, 2643f, 2637f, 2642f),
                    listOf(2642f, 2646f, 2640f, 2645f),
                    listOf(2645f, 2648f, 2643f, 2646f),
                    listOf(2646f, 2650f, 2644f, 2649f),
                    listOf(2649f, 2652f, 2647f, 2650f),
                    listOf(2650f, 2654f, 2648f, 2652f),
                    listOf(2652f, 2655f, 2649f, 2651f),
                    listOf(2651f, 2654f, 2648f, 2653f),
                    listOf(2653f, 2656f, 2650f, 2655f)
                ),
                startHour = 7,
                annotations = mapOf(
                    6 to "Creux 1 (2600 $)",
                    13 to "Creux 2 (Avalement)",
                    17 to "Breakout Ligne de Cou"
                )
            ),
            zones = listOf(
                SupportResistanceZone("Support rond 2600 $", 2599.5f, 2604f, isResistance = false),
                SupportResistanceZone("Ligne de cou", 2616f, 2619f, isResistance = true)
            ),
            tradePlan = TradePlanOverlay(
                isBuy = true,
                entryPrice = 2619f,
                stopLossPrice = 2610f,
                takeProfitPrice = 2639f,
                label = "BUY XAUUSD • R:R 1:2.22"
            )
        ),
        ChartScenario(
            id = "breakout_retest",
            title = "Breakout & Retest",
            timeframe = "M15 • NY Open",
            biasLabel = "Haussier",
            biasIsBullish = true,
            description = "À l'ouverture de New York (13h30 GMT), XAUUSD casse un range de consolidation. Au lieu de courir après le prix (FOMO), le trader discipliné attend le retest propre.",
            patternHighlight = "Cassure de range + Retest sans FOMO",
            candles = makeCandles(
                raw = listOf(
                    listOf(2640f, 2643f, 2639f, 2642f),
                    listOf(2642f, 2645f, 2640f, 2641f),
                    listOf(2641f, 2644f, 2638f, 2639f),
                    listOf(2639f, 2643f, 2638f, 2642f),
                    listOf(2642f, 2646f, 2641f, 2645f),
                    listOf(2645f, 2646f, 2640f, 2641f),
                    listOf(2641f, 2644f, 2638.5f, 2640f),
                    listOf(2640f, 2644f, 2639f, 2643f),
                    listOf(2643f, 2646f, 2642f, 2644f),
                    listOf(2644f, 2645f, 2639f, 2640f),
                    listOf(2640f, 2643f, 2638f, 2642f),
                    listOf(2642f, 2646f, 2641f, 2645f),
                    listOf(2645f, 2652f, 2644.5f, 2651f),
                    listOf(2651f, 2656f, 2650f, 2655f),
                    listOf(2655f, 2657f, 2652f, 2653f),
                    listOf(2653f, 2654f, 2648f, 2649f),
                    listOf(2649f, 2650f, 2645.5f, 2648f),
                    listOf(2648f, 2654f, 2647f, 2653f),
                    listOf(2653f, 2659f, 2652f, 2658f),
                    listOf(2658f, 2663f, 2657f, 2662f),
                    listOf(2662f, 2666f, 2660f, 2665f),
                    listOf(2665f, 2669f, 2663f, 2668f),
                    listOf(2668f, 2672f, 2666f, 2670f),
                    listOf(2670f, 2674f, 2668f, 2673f),
                    listOf(2673f, 2676f, 2671f, 2675f),
                    listOf(2675f, 2678f, 2672f, 2674f),
                    listOf(2674f, 2679f, 2673f, 2678f),
                    listOf(2678f, 2681f, 2675f, 2677f),
                    listOf(2677f, 2682f, 2676f, 2681f),
                    listOf(2681f, 2684f, 2678f, 2682f),
                    listOf(2682f, 2686f, 2680f, 2684f),
                    listOf(2684f, 2687f, 2681f, 2683f),
                    listOf(2683f, 2688f, 2682f, 2687f),
                    listOf(2687f, 2690f, 2684f, 2688f),
                    listOf(2688f, 2691f, 2685f, 2689f)
                ),
                startHour = 11,
                annotations = mapOf(
                    12 to "Cassure NY Open",
                    16 to "Retest idéal",
                    22 to "TP atteint"
                )
            ),
            zones = listOf(
                SupportResistanceZone("Ancien plafond → Support", 2644.5f, 2647f, isResistance = false),
                SupportResistanceZone("Bas de range", 2638f, 2640.5f, isResistance = false)
            ),
            tradePlan = TradePlanOverlay(
                isBuy = true,
                entryPrice = 2648f,
                stopLossPrice = 2640f,
                takeProfitPrice = 2668f,
                label = "BUY XAUUSD • R:R 1:2.50"
            )
        ),
        ChartScenario(
            id = "smc_ob_fvg",
            title = "SMC : Sweep + OB/FVG",
            timeframe = "M15 • SMC XAUUSD",
            biasLabel = "Haussier",
            biasIsBullish = true,
            description = "Le prix balaye la liquidité sous le creux (Sell-Side Sweep à 2634 $), déclenche un CHoCH haussier avec FVG, puis revient mitiger l'Order Block (2640–2643 $) avant de viser la liquidité haute.",
            patternHighlight = "SSL Sweep → CHoCH → Mitigation OB + FVG",
            candles = makeCandles(
                raw = listOf(
                    listOf(2656f, 2658f, 2652f, 2653f),
                    listOf(2653f, 2655f, 2648f, 2649f),
                    listOf(2649f, 2651f, 2644f, 2646f),
                    listOf(2646f, 2648f, 2641f, 2643f),
                    listOf(2643f, 2645f, 2639f, 2640f),
                    listOf(2640f, 2644f, 2639f, 2643f),
                    listOf(2643f, 2647f, 2642f, 2646f),
                    listOf(2646f, 2648f, 2641f, 2642f),
                    listOf(2642f, 2644f, 2639f, 2640f),
                    listOf(2640f, 2643f, 2638.5f, 2642f),
                    listOf(2642f, 2645f, 2640f, 2641f),
                    listOf(2641f, 2642f, 2633.5f, 2639f),
                    listOf(2639f, 2645f, 2638.5f, 2644f),
                    listOf(2644f, 2652f, 2643.5f, 2651f),
                    listOf(2651f, 2657f, 2650f, 2656f),
                    listOf(2656f, 2658f, 2653f, 2654f),
                    listOf(2654f, 2655f, 2649f, 2650f),
                    listOf(2650f, 2651f, 2645f, 2646f),
                    listOf(2646f, 2647f, 2640.5f, 2643f),
                    listOf(2643f, 2649f, 2642.5f, 2648f),
                    listOf(2648f, 2654f, 2647f, 2653f),
                    listOf(2653f, 2659f, 2652f, 2658f),
                    listOf(2658f, 2663f, 2657f, 2662f),
                    listOf(2662f, 2667f, 2661f, 2666f),
                    listOf(2666f, 2670f, 2664f, 2668f),
                    listOf(2668f, 2672f, 2666f, 2671f),
                    listOf(2671f, 2675f, 2669f, 2674f),
                    listOf(2674f, 2678f, 2672f, 2676f),
                    listOf(2676f, 2680f, 2674f, 2679f)
                ),
                startHour = 11,
                annotations = mapOf(
                    11 to "SSL Sweep (2633.5 $)",
                    14 to "CHoCH + Displacement",
                    18 to "Mitigation OB / FVG"
                )
            ),
            zones = listOf(
                SupportResistanceZone("Order Block + FVG", 2639.5f, 2643.5f, isResistance = false),
                SupportResistanceZone("Buy-Side Liquidity", 2668f, 2671f, isResistance = true)
            ),
            tradePlan = TradePlanOverlay(
                isBuy = true,
                entryPrice = 2643f,
                stopLossPrice = 2633f,
                takeProfitPrice = 2670f,
                label = "SMC BUY • R:R 1:2.70"
            )
        ),
        ChartScenario(
            id = "snd_dbr",
            title = "SND : Demande DBR",
            timeframe = "H1 • Supply & Demand",
            biasLabel = "Haussier",
            biasIsBullish = true,
            description = "Après une baisse (Drop), XAUUSD construit une courte base serrée de 3 bougies avant un départ haussier explosif (Rally). Le premier retour sur cette zone fraîche déclenche le rebond.",
            patternHighlight = "Drop-Base-Rally (Zone Fraîche)",
            candles = makeCandles(
                raw = listOf(
                    listOf(2660f, 2662f, 2655f, 2656f),
                    listOf(2656f, 2657f, 2649f, 2650f),
                    listOf(2650f, 2651f, 2643f, 2644f),
                    listOf(2644f, 2645f, 2636f, 2638f),
                    listOf(2638f, 2639f, 2631f, 2632f),
                    listOf(2632f, 2634.5f, 2629.5f, 2633f),
                    listOf(2633f, 2635f, 2630f, 2631.5f),
                    listOf(2631.5f, 2634.5f, 2630f, 2633.5f),
                    listOf(2633.5f, 2643f, 2633f, 2642f),
                    listOf(2642f, 2651f, 2641f, 2650f),
                    listOf(2650f, 2658f, 2649f, 2657f),
                    listOf(2657f, 2663f, 2656f, 2661f),
                    listOf(2661f, 2664f, 2657f, 2658f),
                    listOf(2658f, 2659f, 2652f, 2654f),
                    listOf(2654f, 2655f, 2648f, 2650f),
                    listOf(2650f, 2652f, 2644f, 2646f),
                    listOf(2646f, 2647f, 2640f, 2642f),
                    listOf(2642f, 2643f, 2635f, 2637f),
                    listOf(2637f, 2638f, 2632f, 2635f),
                    listOf(2635f, 2641f, 2634f, 2640f),
                    listOf(2640f, 2647f, 2639f, 2646f),
                    listOf(2646f, 2652f, 2645f, 2651f),
                    listOf(2651f, 2657f, 2650f, 2656f),
                    listOf(2656f, 2661f, 2655f, 2660f),
                    listOf(2660f, 2666f, 2659f, 2664f),
                    listOf(2664f, 2669f, 2662f, 2667f),
                    listOf(2667f, 2672f, 2665f, 2670f),
                    listOf(2670f, 2674f, 2668f, 2673f)
                ),
                startHour = 6,
                annotations = mapOf(
                    6 to "Base DBR (Demande)",
                    8 to "Rally explosif",
                    18 to "1er retest (Zone fraîche)"
                )
            ),
            zones = listOf(
                SupportResistanceZone("Demand DBR (Fraîche)", 2629.5f, 2635f, isResistance = false),
                SupportResistanceZone("Supply opposée", 2660f, 2664f, isResistance = true)
            ),
            tradePlan = TradePlanOverlay(
                isBuy = true,
                entryPrice = 2635f,
                stopLossPrice = 2627.5f,
                takeProfitPrice = 2659f,
                label = "SND BUY • R:R 1:3.20"
            )
        )
    )

    val patternsLibrary: List<PatternGuideItem> = listOf(
        PatternGuideItem(
            id = "hammer",
            name = "Marteau (Hammer)",
            category = "Chandelier",
            signalLabel = "Haussier",
            tone = AccentTone.GREEN,
            description = "Petit corps situé en haut avec une longue mèche basse (≥ 2x le corps). Montre que les vendeurs ont échoué à pousser le prix plus bas.",
            xauTip = "Très efficace sur XAUUSD après un balayage sous un chiffre rond (ex. 2650 $).",
            kind = PatternKind.HAMMER
        ),
        PatternGuideItem(
            id = "shooting_star",
            name = "Étoile filante",
            category = "Chandelier",
            signalLabel = "Baissier",
            tone = AccentTone.RED,
            description = "Petit corps en bas avec une longue mèche haute. Signale un fort rejet des acheteurs sur une résistance.",
            xauTip = "Vérifiez le RSI > 70 pour renforcer la probabilité du rejet vendeur.",
            kind = PatternKind.SHOOTING_STAR
        ),
        PatternGuideItem(
            id = "doji",
            name = "Doji",
            category = "Chandelier",
            signalLabel = "Indécision",
            tone = AccentTone.BLUE,
            description = "Ouverture et clôture presque identiques. L'équilibre temporaire entre acheteurs et vendeurs annonce souvent un tournant.",
            xauTip = "Attendez TOUJOURS la clôture de la bougie suivante pour confirmer la direction.",
            kind = PatternKind.DOJI
        ),
        PatternGuideItem(
            id = "bull_engulfing",
            name = "Avalement Haussier",
            category = "Chandelier",
            signalLabel = "Haussier fort",
            tone = AccentTone.GREEN,
            description = "Une grande bougie verte englobe totalement le corps de la bougie rouge précédente. Preuve d'un retournement d'élan.",
            xauTip = "Un des signaux favoris sur XAUUSD en M15/H1 sur zone de support.",
            kind = PatternKind.BULLISH_ENGULFING
        ),
        PatternGuideItem(
            id = "bear_engulfing",
            name = "Avalement Baissier",
            category = "Chandelier",
            signalLabel = "Baissier fort",
            tone = AccentTone.RED,
            description = "Une grande bougie rouge englobe complètement la bougie verte précédente sur une résistance clé.",
            xauTip = "Confirme souvent la deuxième épaule ou le deuxième sommet d'un Double Top.",
            kind = PatternKind.BEARISH_ENGULFING
        ),
        PatternGuideItem(
            id = "morning_star",
            name = "Étoile du Matin",
            category = "Chandelier (3 bougies)",
            signalLabel = "Retournement +",
            tone = AccentTone.GREEN,
            description = "Bougie rouge → petit Doji/bougie d'hésitation → grande bougie verte qui reprend plus de la moitié de la rouge.",
            xauTip = "Permet un Stop-Loss très propre juste sous la mèche de la bougie centrale.",
            kind = PatternKind.MORNING_STAR
        ),
        PatternGuideItem(
            id = "double_top",
            name = "Double Sommet (M)",
            category = "Figure chartiste",
            signalLabel = "Baissier",
            tone = AccentTone.RED,
            description = "Deux tests échoués sur le même niveau de résistance. Validée uniquement lorsque la ligne de cou casse.",
            xauTip = "Objectif classique = report de la hauteur (Sommet - Ligne de cou) vers le bas.",
            kind = PatternKind.DOUBLE_TOP
        ),
        PatternGuideItem(
            id = "double_bottom",
            name = "Double Creux (W)",
            category = "Figure chartiste",
            signalLabel = "Haussier",
            tone = AccentTone.GREEN,
            description = "Deux rebonds consécutifs sur un support majeur montrant l'épuisement vendeur.",
            xauTip = "Attendez le retest de la ligne de cou pour optimiser votre R:R.",
            kind = PatternKind.DOUBLE_BOTTOM
        ),
        PatternGuideItem(
            id = "head_shoulders",
            name = "Tête & Épaules",
            category = "Figure chartiste",
            signalLabel = "Retournement −",
            tone = AccentTone.RED,
            description = "Un sommet central plus haut (Tête) encadré par deux sommets plus bas (Épaules). Très fiable sur H1/H4.",
            xauTip = "Surveillez l'affaiblissement du RSI sur la Tête (divergence baissière).",
            kind = PatternKind.HEAD_AND_SHOULDERS
        ),
        PatternGuideItem(
            id = "asc_triangle",
            name = "Triangle Ascendant",
            category = "Figure chartiste",
            signalLabel = "Continuation +",
            tone = AccentTone.BLUE,
            description = "Résistance horizontale et creux de plus en plus hauts : la pression acheteuse comprime le prix avant l'explosion.",
            xauTip = "Très courant sur l'or pendant la session asiatique avant la cassure de Londres.",
            kind = PatternKind.ASCENDING_TRIANGLE
        )
    )
}
