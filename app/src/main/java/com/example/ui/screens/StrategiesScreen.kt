package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material.icons.filled.Straighten
import androidx.compose.material.icons.filled.ViewModule
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.AccentTone
import com.example.data.FvgFiboOteData
import com.example.data.LiquidityAmdData
import com.example.data.LiquidityAmdGuide
import com.example.data.OrderBlockGuide
import com.example.data.SndBaseGuide
import com.example.data.SndBasesData
import com.example.data.StrategiesData
import com.example.data.StrategyConcept
import com.example.data.VisualConceptGuide
import com.example.ui.components.AccentPill
import com.example.ui.components.AmdSessionTimelineCard
import com.example.ui.components.FibonacciOteCalculatorCard
import com.example.ui.components.FvgFiboDiagram
import com.example.ui.components.FvgFiboFullscreenDialog
import com.example.ui.components.LiquidityAmdDiagram
import com.example.ui.components.LiquidityAmdFullscreenDialog
import com.example.ui.components.OrderBlockDiagram
import com.example.ui.components.OrderBlockFullscreenDialog
import com.example.ui.components.SectionHeader
import com.example.ui.components.SmcConceptDiagram
import com.example.ui.components.SndBaseAnatomyCard
import com.example.ui.components.SndBaseCandleDiagram
import com.example.ui.components.SndBaseFullscreenDialog
import com.example.ui.components.SndFormationDiagram
import com.example.ui.components.SweepVsRealBreakoutDiagram
import com.example.ui.components.TerminalCard
import com.example.ui.components.ValidVsFakeBaseDiagram
import com.example.ui.components.ValidVsFakeFvgDiagram
import com.example.ui.components.ValidVsFakeObDiagram
import com.example.ui.components.brightColor
import com.example.ui.components.containerColor
import com.example.ui.components.primaryColor
import com.example.ui.theme.BearRed
import com.example.ui.theme.BearRedBright
import com.example.ui.theme.BearRedContainer
import com.example.ui.theme.BorderNavy
import com.example.ui.theme.BullGreen
import com.example.ui.theme.BullGreenBright
import com.example.ui.theme.CoolSlateText
import com.example.ui.theme.DeepObsidian
import com.example.ui.theme.IceWhite
import com.example.ui.theme.MutedSlateText
import com.example.ui.theme.NightNavy
import com.example.ui.theme.SlateElevated
import com.example.ui.theme.TradeBlue
import com.example.ui.theme.TradeBlueBright

@Composable
fun StrategiesScreen(
    onBack: () -> Unit,
    onOpenChartScenario: (String) -> Unit,
    onLaunchQuiz: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)
    // 0 = Order Blocks, 1 = FVG & OTE, 2 = Liquidité & AMD, 3 = SMC, 4 = SND (4 bases)
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }
    var zoomedOrderBlock by remember { mutableStateOf<OrderBlockGuide?>(null) }
    var zoomedFvgFibo by remember { mutableStateOf<VisualConceptGuide?>(null) }
    var zoomedLiquidityAmd by remember { mutableStateOf<LiquidityAmdGuide?>(null) }
    var zoomedSndBase by remember { mutableStateOf<SndBaseGuide?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(DeepObsidian)
    ) {
        // Barre supérieure
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier.testTag("strategies_back_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Retour",
                    tint = IceWhite
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "FORMATION VISUELLE • XAUUSD",
                    style = MaterialTheme.typography.labelSmall,
                    color = TradeBlueBright
                )
                Text(
                    text = "OB, FVG, Liq, AMD & SND",
                    style = MaterialTheme.typography.titleLarge,
                    color = IceWhite
                )
            }
            AccentPill(
                text = when (selectedTab) {
                    0 -> "6 OB"
                    1 -> "FVG/OTE"
                    2 -> "LIQ/AMD"
                    3 -> "SMC"
                    else -> "4 BASES"
                },
                tone = when (selectedTab) {
                    0 -> AccentTone.RED
                    1 -> AccentTone.BLUE
                    2 -> AccentTone.RED
                    3 -> AccentTone.BLUE
                    else -> AccentTone.GREEN
                }
            )
            Spacer(modifier = Modifier.width(8.dp))
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Hero Banner illustré dynamique
            item {
                val isFvgTab = selectedTab == 1
                val isLiqTab = selectedTab == 2
                val isSndTab = selectedTab == 4
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(142.dp)
                        .clip(RoundedCornerShape(20.dp))
                ) {
                    Image(
                        painter = painterResource(
                            id = when {
                                isFvgTab -> R.drawable.img_fvg_fibo_hero_1797687141700
                                isLiqTab -> R.drawable.img_ob_vs_breaker_1797686805387
                                isSndTab -> R.drawable.img_trading_foundations_1797686803989
                                else -> R.drawable.img_smc_hero_1797686804196
                            }
                        ),
                        contentDescription = when {
                            isFvgTab -> "Illustration des Fair Value Gaps, Fibonacci et zone OTE"
                            isLiqTab -> "Illustration de la liquidité SMC et du cycle AMD Power of Three"
                            isSndTab -> "Illustration des 4 bases Supply and Demand DBR, RBR, RBD et DBD"
                            else -> "Illustration des blocs d'ordres institutionnels SMC"
                        },
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(
                                        DeepObsidian.copy(alpha = 0.94f),
                                        DeepObsidian.copy(alpha = 0.72f),
                                        DeepObsidian.copy(alpha = 0.25f)
                                    )
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        AccentPill(
                            text = when {
                                isFvgTab -> "FVG • FIBONACCI • OTE 0.705"
                                isLiqTab -> "BSL/SSL • IDM • AMD (PO3)"
                                isSndTab -> "SND • DBR • RBR • RBD • DBD"
                                else -> "GUIDES ILLUSTRÉS POUR DÉBUTANTS"
                            },
                            tone = when {
                                isLiqTab -> AccentTone.RED
                                isFvgTab || isSndTab -> AccentTone.GREEN
                                else -> AccentTone.BLUE
                            }
                        )
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = when {
                                    isFvgTab -> "FVG, Fibonacci & OTE"
                                    isLiqTab -> "Liquidité & Cycle AMD"
                                    isSndTab -> "Les 4 Bases Supply & Demand"
                                    else -> "Comprendre par l'image"
                                },
                                style = MaterialTheme.typography.headlineSmall,
                                color = IceWhite
                            )
                            Text(
                                text = when {
                                    isFvgTab -> "Touchez un schéma pour l'agrandir, calculez vos niveaux OTE et repérez les vrais déséquilibres."
                                    isLiqTab -> "Touchez un schéma pour comprendre les chasses aux stops, l'Inducement et le Judas Swing."
                                    isSndTab -> "Touchez une base bougie par bougie pour l'agrandir et voir Proximale (Entrée), Distale (SL) & TP."
                                    else -> "Touchez n'importe quel schéma d'Order Block pour l'agrandir et voir Entrée, SL & TP."
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = CoolSlateText,
                                maxLines = 2
                            )
                        }
                    }
                }
            }

            // Sélecteur 5 onglets scrollable : Order Blocks | FVG & OTE | Liq & AMD | SMC | SND
            item {
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(SlateElevated)
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    item {
                        StrategyTabButton(
                            title = "Order Blocks",
                            subtitle = "6 types",
                            selected = selectedTab == 0,
                            activeColor = BearRed,
                            icon = { Icon(Icons.Default.ViewModule, contentDescription = null, modifier = Modifier.size(16.dp)) },
                            onClick = { selectedTab = 0 },
                            modifier = Modifier.width(128.dp).testTag("strategy_tab_ob")
                        )
                    }
                    item {
                        StrategyTabButton(
                            title = "FVG & OTE",
                            subtitle = "8 schémas",
                            selected = selectedTab == 1,
                            activeColor = TradeBlue,
                            icon = { Icon(Icons.Default.Straighten, contentDescription = null, modifier = Modifier.size(16.dp)) },
                            onClick = { selectedTab = 1 },
                            modifier = Modifier.width(122.dp).testTag("strategy_tab_fvg")
                        )
                    }
                    item {
                        StrategyTabButton(
                            title = "Liq & AMD",
                            subtitle = "7 schémas",
                            selected = selectedTab == 2,
                            activeColor = BearRed,
                            icon = { Icon(Icons.Default.Bolt, contentDescription = null, modifier = Modifier.size(16.dp)) },
                            onClick = { selectedTab = 2 },
                            modifier = Modifier.width(120.dp).testTag("strategy_tab_liq")
                        )
                    }
                    item {
                        StrategyTabButton(
                            title = "SMC",
                            subtitle = "Structure",
                            selected = selectedTab == 3,
                            activeColor = TradeBlue,
                            icon = { Icon(Icons.Default.AccountBalance, contentDescription = null, modifier = Modifier.size(16.dp)) },
                            onClick = { selectedTab = 3 },
                            modifier = Modifier.width(102.dp).testTag("strategy_tab_smc")
                        )
                    }
                    item {
                        StrategyTabButton(
                            title = "SND",
                            subtitle = "4 bases",
                            selected = selectedTab == 4,
                            activeColor = BullGreen,
                            icon = { Icon(Icons.Default.Layers, contentDescription = null, modifier = Modifier.size(16.dp)) },
                            onClick = { selectedTab = 4 },
                            modifier = Modifier.width(108.dp).testTag("strategy_tab_snd")
                        )
                    }
                }
            }

            when (selectedTab) {
                0 -> {
                    item {
                        SectionHeader(
                            title = "Les 6 Order Blocks du SMC",
                            subtitle = "Du plus classique au plus avancé, expliqués bougie par bougie",
                            accent = AccentTone.RED
                        )
                    }

                    items(StrategiesData.orderBlockGuides, key = { it.id }) { guide ->
                        OrderBlockDetailedCard(
                            guide = guide,
                            onZoomDiagram = { zoomedOrderBlock = guide }
                        )
                    }

                    // Comparaison visuelle Vrai OB vs Faux OB avec illustration
                    item {
                        SectionHeader(
                            title = "Vrai OB A+ vs Faux OB (Piège)",
                            subtitle = "Comment éviter 80 % des pertes de débutant",
                            accent = AccentTone.GREEN
                        )
                    }

                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(104.dp)
                                .clip(RoundedCornerShape(16.dp))
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.img_ob_vs_breaker_1797686805387),
                                contentDescription = "Illustration des zones de liquidité et retournement institutionnel",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(NightNavy.copy(alpha = 0.65f))
                                    .padding(14.dp),
                                contentAlignment = Alignment.CenterStart
                            ) {
                                Column {
                                    Text(
                                        text = "Ne tradez PAS toutes les bougies contraires !",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = IceWhite,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = "Un bon OB combine Liquidité + FVG + BOS/CHoCH.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = CoolSlateText
                                    )
                                }
                            }
                        }
                    }

                    item { ValidVsFakeObDiagram() }

                    item {
                        TerminalCard(borderColor = BorderNavy) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                StrategiesData.validVsFakeObRules.forEach { (criterion, fakeText, realText) ->
                                    Surface(
                                        color = SlateElevated,
                                        shape = RoundedCornerShape(12.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(10.dp),
                                            verticalArrangement = Arrangement.spacedBy(3.dp)
                                        ) {
                                            Text(criterion, style = MaterialTheme.typography.titleSmall, color = IceWhite)
                                            Text("✗ Faux OB : $fakeText", style = MaterialTheme.typography.bodySmall, color = BearRedBright)
                                            Text("✓ OB A+ : $realText", style = MaterialTheme.typography.bodySmall, color = BullGreenBright)
                                        }
                                    }
                                }
                            }
                        }
                    }

                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedButton(
                                onClick = { onOpenChartScenario("smc_ob_fvg") },
                                border = BorderStroke(1.dp, TradeBlue),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(50.dp)
                                    .testTag("ob_open_chart_button")
                            ) {
                                Icon(Icons.Default.ShowChart, contentDescription = null, tint = TradeBlueBright, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Cas XAUUSD", color = TradeBlueBright, style = MaterialTheme.typography.labelLarge)
                            }
                            Button(
                                onClick = { onLaunchQuiz("quiz_order_blocks") },
                                colors = ButtonDefaults.buttonColors(containerColor = BullGreen, contentColor = DeepObsidian),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(50.dp)
                                    .testTag("ob_launch_quiz_button")
                            ) {
                                Icon(Icons.Default.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Quiz 6 OB", style = MaterialTheme.typography.labelLarge)
                            }
                        }
                    }
                }

                1 -> {
                    item {
                        SectionHeader(
                            title = "Calculateur interactif Fibonacci & OTE",
                            subtitle = "Testez une impulsion XAUUSD pour obtenir vos prix d'entrée et TP",
                            accent = AccentTone.BLUE
                        )
                    }

                    item { FibonacciOteCalculatorCard() }

                    item {
                        SectionHeader(
                            title = "FVG : les 4 types illustrés",
                            subtitle = "Haussier, Baissier, Inversion (IFVG) et BPR expliqués pas à pas",
                            accent = AccentTone.GREEN
                        )
                    }

                    items(FvgFiboOteData.guides.filter { it.category == "FVG" }, key = { it.id }) { guide ->
                        FvgFiboDetailedCard(
                            guide = guide,
                            onZoomDiagram = { zoomedFvgFibo = guide }
                        )
                    }

                    item {
                        SectionHeader(
                            title = "Vrai FVG A+ vs Faux FVG",
                            subtitle = "Les 4 filtres pour éviter les vides piégeux sur l'or",
                            accent = AccentTone.RED
                        )
                    }

                    item { ValidVsFakeFvgDiagram() }

                    item {
                        TerminalCard(borderColor = BorderNavy) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                FvgFiboOteData.validVsFakeFvgRules.forEach { (criterion, fakeText, realText) ->
                                    Surface(
                                        color = SlateElevated,
                                        shape = RoundedCornerShape(12.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(10.dp),
                                            verticalArrangement = Arrangement.spacedBy(3.dp)
                                        ) {
                                            Text(criterion, style = MaterialTheme.typography.titleSmall, color = IceWhite)
                                            Text("✗ Faux FVG : $fakeText", style = MaterialTheme.typography.bodySmall, color = BearRedBright)
                                            Text("✓ FVG A+ : $realText", style = MaterialTheme.typography.bodySmall, color = BullGreenBright)
                                        }
                                    }
                                }
                            }
                        }
                    }

                    item {
                        SectionHeader(
                            title = "Fibonacci : Retracements & Extensions",
                            subtitle = "Bien tracer de 1.00 à 0.00 et viser -0.272 / -0.618",
                            accent = AccentTone.BLUE
                        )
                    }

                    items(FvgFiboOteData.guides.filter { it.category == "FIBONACCI" }, key = { it.id }) { guide ->
                        FvgFiboDetailedCard(
                            guide = guide,
                            onZoomDiagram = { zoomedFvgFibo = guide }
                        )
                    }

                    item {
                        SectionHeader(
                            title = "OTE : Optimal Trade Entry (0.618–0.786)",
                            subtitle = "La poche de précision centrée sur 0.705 en Discount / Premium",
                            accent = AccentTone.GREEN
                        )
                    }

                    items(FvgFiboOteData.guides.filter { it.category == "OTE" }, key = { it.id }) { guide ->
                        FvgFiboDetailedCard(
                            guide = guide,
                            onZoomDiagram = { zoomedFvgFibo = guide }
                        )
                    }

                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedButton(
                                onClick = { onOpenChartScenario("smc_ob_fvg") },
                                border = BorderStroke(1.dp, TradeBlue),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(50.dp)
                                    .testTag("fvg_open_chart_button")
                            ) {
                                Icon(Icons.Default.ShowChart, contentDescription = null, tint = TradeBlueBright, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Cas XAUUSD", color = TradeBlueBright, style = MaterialTheme.typography.labelLarge)
                            }
                            Button(
                                onClick = { onLaunchQuiz("quiz_fvg_fibo_ote") },
                                colors = ButtonDefaults.buttonColors(containerColor = BullGreen, contentColor = DeepObsidian),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(50.dp)
                                    .testTag("fvg_launch_quiz_button")
                            ) {
                                Icon(Icons.Default.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Quiz FVG/Fibo", style = MaterialTheme.typography.labelLarge)
                            }
                        }
                    }
                }

                2 -> {
                    item {
                        SectionHeader(
                            title = "Cycle AMD (Power of Three)",
                            subtitle = "Accumulation → Manipulation (Judas Swing) → Distribution",
                            accent = AccentTone.BLUE
                        )
                    }

                    item { AmdSessionTimelineCard() }

                    items(LiquidityAmdData.amdGuides, key = { it.id }) { guide ->
                        LiquidityAmdDetailedCard(
                            guide = guide,
                            onZoomDiagram = { zoomedLiquidityAmd = guide }
                        )
                    }

                    item {
                        SectionHeader(
                            title = "Les 5 types de Liquidité SMC",
                            subtitle = "Où se cachent les Stop-Loss ($$$) avant le vrai départ",
                            accent = AccentTone.RED
                        )
                    }

                    items(LiquidityAmdData.liquidityGuides, key = { it.id }) { guide ->
                        LiquidityAmdDetailedCard(
                            guide = guide,
                            onZoomDiagram = { zoomedLiquidityAmd = guide }
                        )
                    }

                    item {
                        SectionHeader(
                            title = "Vraie Cassure vs Sweep (Piège)",
                            subtitle = "Ne confondez plus un breakout réel avec un Judas Swing",
                            accent = AccentTone.GREEN
                        )
                    }

                    item { SweepVsRealBreakoutDiagram() }

                    item {
                        TerminalCard(borderColor = BorderNavy) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                LiquidityAmdData.sweepVsBreakoutRules.forEach { (criterion, breakoutText, sweepText) ->
                                    Surface(
                                        color = SlateElevated,
                                        shape = RoundedCornerShape(12.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(10.dp),
                                            verticalArrangement = Arrangement.spacedBy(3.dp)
                                        ) {
                                            Text(criterion, style = MaterialTheme.typography.titleSmall, color = IceWhite)
                                            Text("✗ Vraie cassure : $breakoutText", style = MaterialTheme.typography.bodySmall, color = BearRedBright)
                                            Text("✓ Sweep / Judas : $sweepText", style = MaterialTheme.typography.bodySmall, color = BullGreenBright)
                                        }
                                    }
                                }
                            }
                        }
                    }

                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedButton(
                                onClick = { onOpenChartScenario("smc_ob_fvg") },
                                border = BorderStroke(1.dp, TradeBlue),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(50.dp)
                                    .testTag("liq_open_chart_button")
                            ) {
                                Icon(Icons.Default.ShowChart, contentDescription = null, tint = TradeBlueBright, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Cas XAUUSD", color = TradeBlueBright, style = MaterialTheme.typography.labelLarge)
                            }
                            Button(
                                onClick = { onLaunchQuiz("quiz_liquidity_amd") },
                                colors = ButtonDefaults.buttonColors(containerColor = BullGreen, contentColor = DeepObsidian),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(50.dp)
                                    .testTag("liq_launch_quiz_button")
                            ) {
                                Icon(Icons.Default.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Quiz Liq/AMD", style = MaterialTheme.typography.labelLarge)
                            }
                        }
                    }
                }

                3 -> {
                    item {
                        TerminalCard(borderColor = TradeBlue.copy(alpha = 0.45f)) {
                            Text(
                                text = "Les Smart Money Concepts (SMC) analysent les empreintes des banques et institutions : prise de liquidité, cassures de structure (BOS/CHoCH), Order Blocks et Fair Value Gaps.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = CoolSlateText,
                                modifier = Modifier.padding(14.dp)
                            )
                        }
                    }

                    items(StrategiesData.smcConcepts, key = { it.id }) { concept ->
                        StrategyConceptCard(concept)
                    }

                    item {
                        SectionHeader(
                            title = "Séquence d'entrée SMC en 5 étapes",
                            subtitle = "Routine complète pour exécuter sur XAUUSD",
                            accent = AccentTone.BLUE
                        )
                    }

                    item {
                        TerminalCard(borderColor = TradeBlue.copy(alpha = 0.45f)) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                StrategiesData.smcPlaybook.forEach { step ->
                                    Row(
                                        verticalAlignment = Alignment.Top,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(28.dp)
                                                .clip(CircleShape)
                                                .background(step.tone.containerColor()),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = step.number.toString(),
                                                style = MaterialTheme.typography.labelLarge,
                                                color = step.tone.brightColor()
                                            )
                                        }
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(step.title, style = MaterialTheme.typography.titleSmall, color = IceWhite)
                                            Text(step.detail, style = MaterialTheme.typography.bodySmall, color = CoolSlateText)
                                        }
                                    }
                                }
                            }
                        }
                    }

                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedButton(
                                onClick = { onOpenChartScenario("smc_ob_fvg") },
                                border = BorderStroke(1.dp, TradeBlue),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(50.dp)
                                    .testTag("open_smc_chart_button")
                            ) {
                                Icon(Icons.Default.ShowChart, contentDescription = null, tint = TradeBlueBright, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Voir graphique", color = TradeBlueBright, style = MaterialTheme.typography.labelLarge)
                            }
                            Button(
                                onClick = { onLaunchQuiz("quiz_smc_snd") },
                                colors = ButtonDefaults.buttonColors(containerColor = BullGreen, contentColor = DeepObsidian),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(50.dp)
                                    .testTag("launch_smc_quiz_button")
                            ) {
                                Icon(Icons.Default.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Quiz SMC/SND", style = MaterialTheme.typography.labelLarge)
                            }
                        }
                    }
                }

                else -> {
                    item {
                        SectionHeader(
                            title = "Anatomie d'une zone SND",
                            subtitle = "Leg-In, Base serrée, Leg-Out (ERC), Proximale & Distale",
                            accent = AccentTone.GREEN
                        )
                    }

                    item { SndBaseAnatomyCard() }

                    item {
                        SectionHeader(
                            title = "Les 4 Bases illustrées (DBR, RBR, RBD, DBD)",
                            subtitle = "2 bases de Demande (achat) et 2 bases d'Offre (vente)",
                            accent = AccentTone.BLUE
                        )
                    }

                    items(SndBasesData.guides, key = { it.id }) { guide ->
                        SndBaseDetailedCard(
                            guide = guide,
                            onZoomDiagram = { zoomedSndBase = guide }
                        )
                    }

                    item {
                        SectionHeader(
                            title = "Vraie Base A+ vs Fausse Base",
                            subtitle = "Évitez les ranges trop longs et les zones déjà épuisées",
                            accent = AccentTone.RED
                        )
                    }

                    item { ValidVsFakeBaseDiagram() }

                    item {
                        TerminalCard(borderColor = BorderNavy) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                SndBasesData.validVsFakeBaseRules.forEach { (criterion, fakeText, realText) ->
                                    Surface(
                                        color = SlateElevated,
                                        shape = RoundedCornerShape(12.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(10.dp),
                                            verticalArrangement = Arrangement.spacedBy(3.dp)
                                        ) {
                                            Text(criterion, style = MaterialTheme.typography.titleSmall, color = IceWhite)
                                            Text("✗ Fausse base : $fakeText", style = MaterialTheme.typography.bodySmall, color = BearRedBright)
                                            Text("✓ Base A+ : $realText", style = MaterialTheme.typography.bodySmall, color = BullGreenBright)
                                        }
                                    }
                                }
                            }
                        }
                    }

                    item {
                        SectionHeader(
                            title = "5 filtres essentiels avant d'entrer",
                            subtitle = "Checklist rapide Supply & Demand sur XAUUSD",
                            accent = AccentTone.GREEN
                        )
                    }

                    item {
                        TerminalCard(borderColor = BullGreen.copy(alpha = 0.45f)) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                StrategiesData.sndQualityCriteria.forEach { item ->
                                    Row(
                                        verticalAlignment = Alignment.Top,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.CheckCircle,
                                            contentDescription = null,
                                            tint = BullGreenBright,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Text(item, style = MaterialTheme.typography.bodyMedium, color = IceWhite)
                                    }
                                }
                            }
                        }
                    }

                    item {
                        SectionHeader(
                            title = "Support/Résistance vs SND",
                            subtitle = "Comprendre la différence clé",
                            accent = AccentTone.RED
                        )
                    }

                    item {
                        TerminalCard(borderColor = BorderNavy) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                StrategiesData.srVsSndComparison.forEach { (aspect, srText, sndText) ->
                                    Surface(
                                        color = SlateElevated,
                                        shape = RoundedCornerShape(12.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(10.dp),
                                            verticalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            Text(aspect, style = MaterialTheme.typography.titleSmall, color = IceWhite)
                                            Text("S/R classique : $srText", style = MaterialTheme.typography.bodySmall, color = BearRedBright)
                                            Text("SND : $sndText", style = MaterialTheme.typography.bodySmall, color = BullGreenBright)
                                        }
                                    }
                                }
                            }
                        }
                    }

                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedButton(
                                onClick = { onOpenChartScenario("snd_dbr") },
                                border = BorderStroke(1.dp, BullGreen),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(50.dp)
                                    .testTag("open_snd_chart_button")
                            ) {
                                Icon(Icons.Default.ShowChart, contentDescription = null, tint = BullGreenBright, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Voir DBR", color = BullGreenBright, style = MaterialTheme.typography.labelLarge)
                            }
                            Button(
                                onClick = { onLaunchQuiz("quiz_snd_bases") },
                                colors = ButtonDefaults.buttonColors(containerColor = BullGreen, contentColor = DeepObsidian),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(50.dp)
                                    .testTag("launch_snd_bases_quiz_button")
                            ) {
                                Icon(Icons.Default.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Quiz 4 Bases", style = MaterialTheme.typography.labelLarge)
                            }
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(18.dp)) }
        }
    }

    zoomedOrderBlock?.let { guide ->
        OrderBlockFullscreenDialog(
            guide = guide,
            onDismiss = { zoomedOrderBlock = null }
        )
    }

    zoomedFvgFibo?.let { guide ->
        FvgFiboFullscreenDialog(
            guide = guide,
            onDismiss = { zoomedFvgFibo = null }
        )
    }

    zoomedSndBase?.let { guide ->
        SndBaseFullscreenDialog(
            guide = guide,
            onDismiss = { zoomedSndBase = null }
        )
    }

    zoomedLiquidityAmd?.let { guide ->
        LiquidityAmdFullscreenDialog(
            guide = guide,
            onDismiss = { zoomedLiquidityAmd = null }
        )
    }
}

@Composable
private fun LiquidityAmdDetailedCard(
    guide: LiquidityAmdGuide,
    onZoomDiagram: () -> Unit
) {
    TerminalCard(borderColor = guide.tone.primaryColor().copy(alpha = 0.55f)) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(guide.tone.containerColor()),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = guide.number.toString(),
                        style = MaterialTheme.typography.titleMedium,
                        color = guide.tone.brightColor(),
                        fontWeight = FontWeight.Bold
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(guide.title, style = MaterialTheme.typography.titleLarge, color = IceWhite)
                    Text("R:R typique : ${guide.typicalRr}", style = MaterialTheme.typography.labelSmall, color = guide.tone.brightColor())
                }
                AccentPill(text = guide.badge, tone = guide.tone)
            }

            LiquidityAmdDiagram(
                type = guide.type,
                height = 212.dp,
                onClick = onZoomDiagram,
                modifier = Modifier.testTag("liq_diagram_${guide.id}")
            )

            Surface(
                color = SlateElevated,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = guide.diagramLegend,
                    style = MaterialTheme.typography.labelSmall,
                    color = TradeBlueBright,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)
                )
            }

            Surface(
                color = guide.tone.containerColor().copy(alpha = 0.45f),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, guide.tone.primaryColor().copy(alpha = 0.35f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        imageVector = Icons.Default.Lightbulb,
                        contentDescription = null,
                        tint = guide.tone.brightColor(),
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = guide.simpleAnalogy,
                        style = MaterialTheme.typography.bodySmall,
                        color = IceWhite
                    )
                }
            }

            Text(guide.definition, style = MaterialTheme.typography.bodyMedium, color = CoolSlateText)

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("Comment le repérer :", style = MaterialTheme.typography.titleSmall, color = IceWhite)
                guide.howToSpot.forEach { step ->
                    Text(step, style = MaterialTheme.typography.bodySmall, color = IceWhite)
                }
            }

            Surface(
                color = DeepObsidian,
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, BorderNavy),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Text("Entrée : ${guide.entryRule}", style = MaterialTheme.typography.bodySmall, color = TradeBlueBright)
                    Text("Stop-Loss : ${guide.stopLossRule}", style = MaterialTheme.typography.bodySmall, color = BearRedBright)
                    Text("Take-Profit : ${guide.takeProfitRule}", style = MaterialTheme.typography.bodySmall, color = BullGreenBright)
                }
            }

            Surface(
                color = BearRedContainer.copy(alpha = 0.55f),
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.dp, BearRed.copy(alpha = 0.5f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(Icons.Default.Warning, contentDescription = null, tint = BearRedBright, modifier = Modifier.size(16.dp))
                    Text(
                        text = "Erreur fréquente : ${guide.commonMistake}",
                        style = MaterialTheme.typography.bodySmall,
                        color = IceWhite
                    )
                }
            }
        }
    }
}

@Composable
private fun SndBaseDetailedCard(
    guide: SndBaseGuide,
    onZoomDiagram: () -> Unit
) {
    TerminalCard(borderColor = guide.tone.primaryColor().copy(alpha = 0.55f)) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(guide.tone.containerColor()),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = guide.code,
                        style = MaterialTheme.typography.labelSmall,
                        color = guide.tone.brightColor(),
                        fontWeight = FontWeight.Bold
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(guide.title, style = MaterialTheme.typography.titleLarge, color = IceWhite)
                    Text("${guide.zoneKind} • R:R ${guide.typicalRr}", style = MaterialTheme.typography.labelSmall, color = guide.tone.brightColor())
                }
                AccentPill(text = guide.patternType, tone = guide.tone)
            }

            SndBaseCandleDiagram(
                kind = guide.kind,
                height = 212.dp,
                onClick = onZoomDiagram,
                modifier = Modifier.testTag("snd_diagram_${guide.id}")
            )

            Surface(
                color = SlateElevated,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = guide.diagramLegend,
                    style = MaterialTheme.typography.labelSmall,
                    color = TradeBlueBright,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)
                )
            }

            Surface(
                color = guide.tone.containerColor().copy(alpha = 0.45f),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, guide.tone.primaryColor().copy(alpha = 0.35f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        imageVector = Icons.Default.Lightbulb,
                        contentDescription = null,
                        tint = guide.tone.brightColor(),
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = guide.simpleAnalogy,
                        style = MaterialTheme.typography.bodySmall,
                        color = IceWhite
                    )
                }
            }

            Text(guide.definition, style = MaterialTheme.typography.bodyMedium, color = CoolSlateText)

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("Comment la tracer :", style = MaterialTheme.typography.titleSmall, color = IceWhite)
                guide.howToSpot.forEach { step ->
                    Text(step, style = MaterialTheme.typography.bodySmall, color = IceWhite)
                }
            }

            Surface(
                color = DeepObsidian,
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, BorderNavy),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Text("Entrée : ${guide.entryRule}", style = MaterialTheme.typography.bodySmall, color = TradeBlueBright)
                    Text("Stop-Loss : ${guide.stopLossRule}", style = MaterialTheme.typography.bodySmall, color = BearRedBright)
                    Text("Take-Profit : ${guide.takeProfitRule}", style = MaterialTheme.typography.bodySmall, color = BullGreenBright)
                }
            }

            Surface(
                color = BearRedContainer.copy(alpha = 0.55f),
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.dp, BearRed.copy(alpha = 0.5f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(Icons.Default.Warning, contentDescription = null, tint = BearRedBright, modifier = Modifier.size(16.dp))
                    Text(
                        text = "Erreur fréquente : ${guide.commonMistake}",
                        style = MaterialTheme.typography.bodySmall,
                        color = IceWhite
                    )
                }
            }
        }
    }
}

@Composable
private fun FvgFiboDetailedCard(
    guide: VisualConceptGuide,
    onZoomDiagram: () -> Unit
) {
    TerminalCard(borderColor = guide.tone.primaryColor().copy(alpha = 0.55f)) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(guide.tone.containerColor()),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = guide.number.toString(),
                        style = MaterialTheme.typography.titleMedium,
                        color = guide.tone.brightColor(),
                        fontWeight = FontWeight.Bold
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(guide.title, style = MaterialTheme.typography.titleLarge, color = IceWhite)
                    Text("R:R typique : ${guide.typicalRr}", style = MaterialTheme.typography.labelSmall, color = guide.tone.brightColor())
                }
                AccentPill(text = guide.badge, tone = guide.tone)
            }

            FvgFiboDiagram(
                type = guide.type,
                height = 212.dp,
                onClick = onZoomDiagram,
                modifier = Modifier.testTag("fvg_diagram_${guide.id}")
            )

            Surface(
                color = SlateElevated,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = guide.diagramLegend,
                    style = MaterialTheme.typography.labelSmall,
                    color = TradeBlueBright,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)
                )
            }

            Surface(
                color = guide.tone.containerColor().copy(alpha = 0.45f),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, guide.tone.primaryColor().copy(alpha = 0.35f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        imageVector = Icons.Default.Lightbulb,
                        contentDescription = null,
                        tint = guide.tone.brightColor(),
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = guide.simpleAnalogy,
                        style = MaterialTheme.typography.bodySmall,
                        color = IceWhite
                    )
                }
            }

            Text(guide.definition, style = MaterialTheme.typography.bodyMedium, color = CoolSlateText)

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("Comment le repérer :", style = MaterialTheme.typography.titleSmall, color = IceWhite)
                guide.howToSpot.forEach { step ->
                    Text(step, style = MaterialTheme.typography.bodySmall, color = IceWhite)
                }
            }

            Surface(
                color = DeepObsidian,
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, BorderNavy),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Text("Entrée : ${guide.entryRule}", style = MaterialTheme.typography.bodySmall, color = TradeBlueBright)
                    Text("Stop-Loss : ${guide.stopLossRule}", style = MaterialTheme.typography.bodySmall, color = BearRedBright)
                    Text("Take-Profit : ${guide.takeProfitRule}", style = MaterialTheme.typography.bodySmall, color = BullGreenBright)
                }
            }

            Surface(
                color = BearRedContainer.copy(alpha = 0.55f),
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.dp, BearRed.copy(alpha = 0.5f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(Icons.Default.Warning, contentDescription = null, tint = BearRedBright, modifier = Modifier.size(16.dp))
                    Text(
                        text = "Erreur fréquente : ${guide.commonMistake}",
                        style = MaterialTheme.typography.bodySmall,
                        color = IceWhite
                    )
                }
            }
        }
    }
}

@Composable
private fun OrderBlockDetailedCard(
    guide: OrderBlockGuide,
    onZoomDiagram: () -> Unit
) {
    TerminalCard(borderColor = guide.tone.primaryColor().copy(alpha = 0.55f)) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(guide.tone.containerColor()),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = guide.number.toString(),
                        style = MaterialTheme.typography.titleMedium,
                        color = guide.tone.brightColor(),
                        fontWeight = FontWeight.Bold
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(guide.title, style = MaterialTheme.typography.titleLarge, color = IceWhite)
                    Text("R:R typique : ${guide.typicalRr}", style = MaterialTheme.typography.labelSmall, color = guide.tone.brightColor())
                }
                AccentPill(text = guide.badge, tone = guide.tone)
            }

            // Schéma bougie par bougie (cliquable pour agrandir)
            OrderBlockDiagram(
                type = guide.type,
                height = 212.dp,
                onClick = onZoomDiagram,
                modifier = Modifier.testTag("ob_diagram_${guide.id}")
            )

            // Séquence numérotée sous le graphique
            Surface(
                color = SlateElevated,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = guide.diagramLegend,
                    style = MaterialTheme.typography.labelSmall,
                    color = TradeBlueBright,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)
                )
            }

            // Analogie débutant
            Surface(
                color = guide.tone.containerColor().copy(alpha = 0.45f),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, guide.tone.primaryColor().copy(alpha = 0.35f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        imageVector = Icons.Default.Lightbulb,
                        contentDescription = null,
                        tint = guide.tone.brightColor(),
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = guide.simpleAnalogy,
                        style = MaterialTheme.typography.bodySmall,
                        color = IceWhite
                    )
                }
            }

            Text(guide.definition, style = MaterialTheme.typography.bodyMedium, color = CoolSlateText)

            // Comment le repérer
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("Comment le repérer :", style = MaterialTheme.typography.titleSmall, color = IceWhite)
                guide.howToSpot.forEach { step ->
                    Text(step, style = MaterialTheme.typography.bodySmall, color = IceWhite)
                }
            }

            // Plan d'exécution Entrée / SL / TP
            Surface(
                color = DeepObsidian,
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, BorderNavy),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Text("Entrée : ${guide.entryRule}", style = MaterialTheme.typography.bodySmall, color = TradeBlueBright)
                    Text("Stop-Loss : ${guide.stopLossRule}", style = MaterialTheme.typography.bodySmall, color = BearRedBright)
                    Text("Take-Profit : ${guide.takeProfitRule}", style = MaterialTheme.typography.bodySmall, color = BullGreenBright)
                }
            }

            // Erreur fréquente
            Surface(
                color = BearRedContainer.copy(alpha = 0.55f),
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.dp, BearRed.copy(alpha = 0.5f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(Icons.Default.Warning, contentDescription = null, tint = BearRedBright, modifier = Modifier.size(16.dp))
                    Text(
                        text = "Erreur fréquente : ${guide.commonMistake}",
                        style = MaterialTheme.typography.bodySmall,
                        color = IceWhite
                    )
                }
            }
        }
    }
}

@Composable
private fun StrategyTabButton(
    title: String,
    subtitle: String,
    selected: Boolean,
    activeColor: androidx.compose.ui.graphics.Color,
    icon: @Composable () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val contentColor = if (selected && activeColor == BullGreen) DeepObsidian else IceWhite
    Surface(
        modifier = modifier
            .height(52.dp)
            .clickable(onClick = onClick),
        color = if (selected) activeColor else DeepObsidian.copy(alpha = 0.3f),
        shape = RoundedCornerShape(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(horizontal = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            CompositionLocalProvider(
                LocalContentColor provides if (selected) contentColor else MutedSlateText
            ) {
                icon()
                Spacer(modifier = Modifier.width(5.dp))
                Column {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = if (selected) contentColor else MutedSlateText,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.labelSmall,
                        color = if (selected) contentColor.copy(alpha = 0.85f) else MutedSlateText.copy(alpha = 0.7f),
                        maxLines = 1
                    )
                }
            }
        }
    }
}

@Composable
private fun StrategyConceptCard(concept: StrategyConcept) {
    TerminalCard(borderColor = concept.tone.primaryColor().copy(alpha = 0.5f)) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = concept.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = concept.tone.brightColor(),
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(8.dp))
                AccentPill(text = concept.badge, tone = concept.tone)
            }

            concept.smcKind?.let { SmcConceptDiagram(kind = it) }
            concept.sndKind?.let { SndFormationDiagram(kind = it) }

            Text(
                text = concept.explanation,
                style = MaterialTheme.typography.bodyMedium,
                color = CoolSlateText
            )

            concept.keyPoints.forEach { point ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .padding(top = 7.dp)
                            .size(6.dp)
                            .clip(RoundedCornerShape(3.dp))
                            .background(concept.tone.primaryColor())
                    )
                    Text(point, style = MaterialTheme.typography.bodyMedium, color = IceWhite)
                }
            }

            Surface(
                color = SlateElevated,
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.dp, concept.tone.primaryColor().copy(alpha = 0.35f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "XAUUSD : ${concept.xauTip}",
                    style = MaterialTheme.typography.bodySmall,
                    color = concept.tone.brightColor(),
                    modifier = Modifier.padding(10.dp)
                )
            }
        }
    }
}
