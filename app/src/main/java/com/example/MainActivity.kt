package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CandlestickChart
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Route
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.CandlestickChart
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.Route
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ui.screens.ChartsLabScreen
import com.example.ui.screens.GuidesScreen
import com.example.ui.screens.ParcoursScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.StepDetailScreen
import com.example.ui.screens.StrategiesScreen
import com.example.ui.screens.XauUsdScreen
import com.example.ui.theme.BullGreenBright
import com.example.ui.theme.DeepObsidian
import com.example.ui.theme.IceWhite
import com.example.ui.theme.MutedSlateText
import com.example.ui.theme.NightNavy
import com.example.ui.theme.OrXauAcademyTheme
import com.example.ui.theme.TradeBlueBright
import com.example.ui.theme.TradeBlueContainer
import com.example.ui.viewmodel.TradingViewModel

const val ROUTE_PARCOURS = "parcours"
const val ROUTE_XAUUSD = "xauusd"
const val ROUTE_CHARTS = "charts"
const val ROUTE_QUIZ = "quiz"
const val ROUTE_GUIDES = "guides"
const val ROUTE_STRATEGIES = "strategies"
const val ROUTE_STEP_DETAIL = "step_detail/{stepNumber}"

private data class NavDestination(
    val route: String,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val bottomDestinations = listOf(
    NavDestination(ROUTE_PARCOURS, R.string.nav_parcours, Icons.Filled.Route, Icons.Outlined.Route, "nav_parcours"),
    NavDestination(ROUTE_XAUUSD, R.string.nav_xauusd, Icons.Filled.AutoAwesome, Icons.Outlined.AutoAwesome, "nav_xauusd"),
    NavDestination(ROUTE_CHARTS, R.string.nav_graphiques, Icons.Filled.CandlestickChart, Icons.Outlined.CandlestickChart, "nav_charts"),
    NavDestination(ROUTE_QUIZ, R.string.nav_quiz, Icons.Filled.Quiz, Icons.Outlined.Quiz, "nav_quiz"),
    NavDestination(ROUTE_GUIDES, R.string.nav_guides, Icons.Filled.MenuBook, Icons.Outlined.MenuBook, "nav_guides")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OrXauAcademyTheme {
                OrXauAcademyApp()
            }
        }
    }
}

@Composable
fun OrXauAcademyApp(
    viewModel: TradingViewModel = viewModel()
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: ROUTE_PARCOURS

    val progress by viewModel.progress.collectAsStateWithLifecycle()
    val chartState by viewModel.chartState.collectAsStateWithLifecycle()
    val calculatorState by viewModel.calculatorState.collectAsStateWithLifecycle()
    val mt5SimState by viewModel.mt5SimState.collectAsStateWithLifecycle()
    val quizSession by viewModel.quizSession.collectAsStateWithLifecycle()

    val isMainTab = bottomDestinations.any { it.route == currentRoute }

    fun navigateToTab(route: String) {
        if (currentRoute == route) return
        navController.navigate(route) {
            popUpTo(ROUTE_PARCOURS) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepObsidian)
    ) {
        val useRail = maxWidth >= 600.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = DeepObsidian,
            contentWindowInsets = WindowInsets.safeDrawing,
            bottomBar = {
                if (!useRail && isMainTab && quizSession.activeQuiz == null) {
                    NavigationBar(
                        containerColor = NightNavy,
                        tonalElevation = 0.dp,
                        windowInsets = WindowInsets.navigationBars
                    ) {
                        bottomDestinations.forEach { dest ->
                            val selected = currentRoute == dest.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateToTab(dest.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = stringResource(dest.labelRes)
                                    )
                                },
                                label = {
                                    Text(
                                        text = stringResource(dest.labelRes),
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = if (dest.route == ROUTE_XAUUSD) BullGreenBright else TradeBlueBright,
                                    selectedTextColor = IceWhite,
                                    indicatorColor = TradeBlueContainer,
                                    unselectedIconColor = MutedSlateText,
                                    unselectedTextColor = MutedSlateText
                                ),
                                modifier = Modifier.testTag(dest.testTag)
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useRail && isMainTab && quizSession.activeQuiz == null) {
                    NavigationRail(
                        containerColor = NightNavy,
                        modifier = Modifier
                            .fillMaxHeight()
                            .windowInsetsPadding(WindowInsets.navigationBars)
                    ) {
                        bottomDestinations.forEach { dest ->
                            val selected = currentRoute == dest.route
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateToTab(dest.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = stringResource(dest.labelRes)
                                    )
                                },
                                label = {
                                    Text(
                                        text = stringResource(dest.labelRes),
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = if (dest.route == ROUTE_XAUUSD) BullGreenBright else TradeBlueBright,
                                    selectedTextColor = IceWhite,
                                    indicatorColor = TradeBlueContainer,
                                    unselectedIconColor = MutedSlateText,
                                    unselectedTextColor = MutedSlateText
                                ),
                                modifier = Modifier.testTag(dest.testTag)
                            )
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = ROUTE_PARCOURS,
                    modifier = Modifier.weight(1f)
                ) {
                    composable(ROUTE_PARCOURS) {
                        ParcoursScreen(
                            progress = progress,
                            onStepClick = { stepNum ->
                                navController.navigate("step_detail/$stepNum")
                            },
                            onOpenCharts = { navigateToTab(ROUTE_CHARTS) },
                            onOpenQuizHub = { navigateToTab(ROUTE_QUIZ) },
                            onOpenStrategies = { navController.navigate(ROUTE_STRATEGIES) }
                        )
                    }

                    composable(ROUTE_STRATEGIES) {
                        StrategiesScreen(
                            onBack = { navController.popBackStack() },
                            onOpenChartScenario = { scenarioId ->
                                viewModel.selectScenario(scenarioId)
                                navigateToTab(ROUTE_CHARTS)
                            },
                            onLaunchQuiz = { quizId ->
                                viewModel.startQuiz(quizId)
                                navigateToTab(ROUTE_QUIZ)
                            }
                        )
                    }

                    composable(
                        route = ROUTE_STEP_DETAIL,
                        arguments = listOf(navArgument("stepNumber") { type = NavType.IntType })
                    ) { entry ->
                        val stepNumber = entry.arguments?.getInt("stepNumber") ?: 1
                        StepDetailScreen(
                            stepNumber = stepNumber,
                            progress = progress,
                            onBack = { navController.popBackStack() },
                            onToggleCriterion = { s, idx -> viewModel.toggleCriterion(s, idx) },
                            onDisciplinedTradesChange = { viewModel.setDisciplinedTradesCount(it) },
                            onLaunchQuiz = { quizId ->
                                viewModel.startQuiz(quizId)
                                navigateToTab(ROUTE_QUIZ)
                            },
                            onOpenCharts = { navigateToTab(ROUTE_CHARTS) },
                            onOpenStrategies = { navController.navigate(ROUTE_STRATEGIES) }
                        )
                    }

                    composable(ROUTE_XAUUSD) {
                        XauUsdScreen(
                            calculatorState = calculatorState,
                            onCapitalChange = viewModel::updateCapital,
                            onRiskChange = viewModel::updateRiskPercent,
                            onSlChange = viewModel::updateSlDollars,
                            onTpChange = viewModel::updateTpDollars,
                            onEntryChange = viewModel::updateEntryPrice,
                            onDirectionChange = viewModel::setCalculatorDirection
                        )
                    }

                    composable(ROUTE_CHARTS) {
                        ChartsLabScreen(
                            state = chartState,
                            onSelectScenario = viewModel::selectScenario,
                            onToggleZones = viewModel::toggleZones,
                            onToggleEma = viewModel::toggleEma,
                            onToggleTradePlan = viewModel::toggleTradePlan,
                            onToggleRsi = viewModel::toggleRsi,
                            onToggleMacd = viewModel::toggleMacd,
                            onZoomChange = viewModel::setChartZoom,
                            onShiftOffset = viewModel::shiftChartOffset,
                            onSelectCandle = viewModel::selectCandle,
                            onOpenStrategies = { navController.navigate(ROUTE_STRATEGIES) }
                        )
                    }

                    composable(ROUTE_QUIZ) {
                        QuizScreen(
                            progress = progress,
                            session = quizSession,
                            onStartQuiz = viewModel::startQuiz,
                            onSelectAnswer = viewModel::selectAnswer,
                            onNextQuestion = viewModel::nextQuestion,
                            onCloseQuiz = viewModel::closeQuiz
                        )
                    }

                    composable(ROUTE_GUIDES) {
                        GuidesScreen(
                            progress = progress,
                            mt5SimState = mt5SimState,
                            onMt5OrderTypeChange = viewModel::updateMt5OrderType,
                            onMt5DirectionChange = viewModel::updateMt5Direction,
                            onMt5VolumeChange = viewModel::updateMt5Volume,
                            onMt5EntryChange = viewModel::updateMt5Entry,
                            onMt5SlChange = viewModel::updateMt5Sl,
                            onMt5TpChange = viewModel::updateMt5Tp,
                            onValidateMt5Order = viewModel::validateMt5SimulatedOrder,
                            onTogglePreTradeCheck = viewModel::togglePreTradeCheck,
                            onResetPreTradeChecks = viewModel::resetPreTradeChecks
                        )
                    }
                }
            }
        }
    }
}
