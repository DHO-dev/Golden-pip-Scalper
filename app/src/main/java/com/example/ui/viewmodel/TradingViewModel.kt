package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ChartScenariosData
import com.example.data.ProgressRepository
import com.example.data.QuizData
import com.example.data.QuizDefinition
import com.example.data.StepsContent
import com.example.data.UserProgress
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.math.abs

data class ChartLabState(
    val scenarioId: String = ChartScenariosData.scenarios.first().id,
    val showZones: Boolean = true,
    val showEma: Boolean = true,
    val showTradePlan: Boolean = true,
    val showRsi: Boolean = true,
    val showMacd: Boolean = false,
    val visibleCount: Int = 24,
    val startOffset: Int = 6,
    val selectedCandleIndex: Int? = null
)

data class CalculatorState(
    val capitalUsd: String = "1000",
    val riskPercent: String = "1.0",
    val stopLossDollars: String = "5.0",
    val takeProfitDollars: String = "12.0",
    val isBuy: Boolean = true,
    val entryPrice: String = "2650.00"
) {
    val capitalVal: Double get() = capitalUsd.replace(',', '.').toDoubleOrNull()?.coerceAtLeast(1.0) ?: 1000.0
    val riskPctVal: Double get() = riskPercent.replace(',', '.').toDoubleOrNull()?.coerceIn(0.1, 20.0) ?: 1.0
    val slDistVal: Double get() = stopLossDollars.replace(',', '.').toDoubleOrNull()?.coerceAtLeast(0.5) ?: 5.0
    val tpDistVal: Double get() = takeProfitDollars.replace(',', '.').toDoubleOrNull()?.coerceAtLeast(0.5) ?: 12.0
    val entryVal: Double get() = entryPrice.replace(',', '.').toDoubleOrNull() ?: 2650.0

    val riskAmountUsd: Double get() = capitalVal * (riskPctVal / 100.0)
    // XAUUSD standard lot = 100 oz -> 1.00$ move = 100$/lot
    val rawLots: Double get() = riskAmountUsd / (slDistVal * 100.0)
    val recommendedLots: Double get() = (rawLots * 100.0).toInt().coerceAtLeast(1) / 100.0
    val actualRiskAtRecommendedLot: Double get() = recommendedLots * slDistVal * 100.0
    val potentialProfitUsd: Double get() = recommendedLots * tpDistVal * 100.0
    val rrRatio: Double get() = tpDistVal / slDistVal
    val stopLossLevel: Double get() = if (isBuy) entryVal - slDistVal else entryVal + slDistVal
    val takeProfitLevel: Double get() = if (isBuy) entryVal + tpDistVal else entryVal - tpDistVal
    val slPips: Int get() = (slDistVal * 10).toInt()
    val tpPips: Int get() = (tpDistVal * 10).toInt()
}

data class Mt5SimulatorState(
    val orderType: String = "Exécution au marché",
    val isBuy: Boolean = true,
    val volumeText: String = "0.01",
    val marketPrice: Double = 2650.50,
    val entryText: String = "2650.50",
    val slText: String = "2644.50",
    val tpText: String = "2663.50",
    val feedbackMessage: String? = null,
    val feedbackIsSuccess: Boolean = false
)

data class QuizSessionState(
    val activeQuiz: QuizDefinition? = null,
    val currentQuestionIndex: Int = 0,
    val selectedOptionIndex: Int? = null,
    val answers: Map<Int, Int> = emptyMap(),
    val isFinished: Boolean = false
) {
    val score: Int
        get() {
            val quiz = activeQuiz ?: return 0
            return answers.count { (qIdx, optIdx) ->
                quiz.questions.getOrNull(qIdx)?.correctIndex == optIdx
            }
        }
}

class TradingViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = ProgressRepository(application.applicationContext)

    val progress: StateFlow<UserProgress> = repository.progressFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = UserProgress()
    )

    private val _chartState = MutableStateFlow(ChartLabState())
    val chartState: StateFlow<ChartLabState> = _chartState.asStateFlow()

    private val _calculatorState = MutableStateFlow(CalculatorState())
    val calculatorState: StateFlow<CalculatorState> = _calculatorState.asStateFlow()

    private val _mt5SimState = MutableStateFlow(Mt5SimulatorState())
    val mt5SimState: StateFlow<Mt5SimulatorState> = _mt5SimState.asStateFlow()

    private val _quizSession = MutableStateFlow(QuizSessionState())
    val quizSession: StateFlow<QuizSessionState> = _quizSession.asStateFlow()

    fun toggleCriterion(stepNumber: Int, index: Int) {
        val key = "step_${stepNumber}_c_${index}"
        viewModelScope.launch { repository.toggleCriterion(key) }
    }

    fun isStepValidated(progress: UserProgress, stepNumber: Int): Boolean {
        val step = StepsContent.steps.find { it.number == stepNumber } ?: return false
        return step.validationChecks.indices.all { idx ->
            "step_${stepNumber}_c_${idx}" in progress.checkedCriteriaKeys
        }
    }

    fun setDisciplinedTradesCount(count: Int) {
        viewModelScope.launch { repository.setDisciplinedTradesCount(count) }
    }

    fun togglePreTradeCheck(index: Int) {
        viewModelScope.launch { repository.togglePreTradeCheck("pt_$index") }
    }

    fun resetPreTradeChecks() {
        viewModelScope.launch { repository.resetPreTradeChecks() }
    }

    // --- Chart Lab ---
    fun selectScenario(id: String) {
        val scenario = ChartScenariosData.scenarios.find { it.id == id } ?: return
        val visible = 24.coerceAtMost(scenario.candles.size)
        _chartState.value = _chartState.value.copy(
            scenarioId = id,
            visibleCount = visible,
            startOffset = (scenario.candles.size - visible).coerceAtLeast(0),
            selectedCandleIndex = null
        )
    }

    fun toggleZones() = _chartState.update { it.copy(showZones = !it.showZones) }
    fun toggleEma() = _chartState.update { it.copy(showEma = !it.showEma) }
    fun toggleTradePlan() = _chartState.update { it.copy(showTradePlan = !it.showTradePlan) }
    fun toggleRsi() = _chartState.update { it.copy(showRsi = !it.showRsi) }
    fun toggleMacd() = _chartState.update { it.copy(showMacd = !it.showMacd) }

    fun setChartZoom(visibleCount: Int) {
        val scenario = ChartScenariosData.scenarios.find { it.id == _chartState.value.scenarioId } ?: return
        val clamped = visibleCount.coerceIn(12, scenario.candles.size)
        val maxOffset = (scenario.candles.size - clamped).coerceAtLeast(0)
        _chartState.update {
            it.copy(
                visibleCount = clamped,
                startOffset = it.startOffset.coerceIn(0, maxOffset)
            )
        }
    }

    fun shiftChartOffset(delta: Int) {
        val scenario = ChartScenariosData.scenarios.find { it.id == _chartState.value.scenarioId } ?: return
        val maxOffset = (scenario.candles.size - _chartState.value.visibleCount).coerceAtLeast(0)
        _chartState.update {
            it.copy(startOffset = (it.startOffset + delta).coerceIn(0, maxOffset))
        }
    }

    fun selectCandle(index: Int?) {
        _chartState.update { it.copy(selectedCandleIndex = index) }
    }

    // --- Calculator ---
    fun updateCapital(v: String) = _calculatorState.update { it.copy(capitalUsd = v) }
    fun updateRiskPercent(v: String) = _calculatorState.update { it.copy(riskPercent = v) }
    fun updateSlDollars(v: String) = _calculatorState.update { it.copy(stopLossDollars = v) }
    fun updateTpDollars(v: String) = _calculatorState.update { it.copy(takeProfitDollars = v) }
    fun updateEntryPrice(v: String) = _calculatorState.update { it.copy(entryPrice = v) }
    fun setCalculatorDirection(isBuy: Boolean) = _calculatorState.update { it.copy(isBuy = isBuy) }

    // --- MT5 Simulator ---
    fun updateMt5OrderType(type: String) {
        _mt5SimState.update { state ->
            val suggestedEntry = when (type) {
                "Buy Limit" -> state.marketPrice - 5.0
                "Sell Limit" -> state.marketPrice + 5.0
                "Buy Stop" -> state.marketPrice + 4.0
                "Sell Stop" -> state.marketPrice - 4.0
                else -> state.marketPrice
            }
            val buySide = type.startsWith("Buy") || (type == "Exécution au marché" && state.isBuy)
            state.copy(
                orderType = type,
                isBuy = buySide,
                entryText = "%.2f".format(suggestedEntry),
                slText = "%.2f".format(if (buySide) suggestedEntry - 6.0 else suggestedEntry + 6.0),
                tpText = "%.2f".format(if (buySide) suggestedEntry + 13.0 else suggestedEntry - 13.0),
                feedbackMessage = null
            )
        }
    }

    fun updateMt5Direction(isBuy: Boolean) {
        _mt5SimState.update {
            it.copy(
                isBuy = isBuy,
                slText = "%.2f".format(if (isBuy) it.marketPrice - 6.0 else it.marketPrice + 6.0),
                tpText = "%.2f".format(if (isBuy) it.marketPrice + 13.0 else it.marketPrice - 13.0),
                feedbackMessage = null
            )
        }
    }

    fun updateMt5Volume(v: String) = _mt5SimState.update { it.copy(volumeText = v, feedbackMessage = null) }
    fun updateMt5Sl(v: String) = _mt5SimState.update { it.copy(slText = v, feedbackMessage = null) }
    fun updateMt5Tp(v: String) = _mt5SimState.update { it.copy(tpText = v, feedbackMessage = null) }
    fun updateMt5Entry(v: String) = _mt5SimState.update { it.copy(entryText = v, feedbackMessage = null) }

    fun validateMt5SimulatedOrder() {
        val s = _mt5SimState.value
        val lot = s.volumeText.replace(',', '.').toDoubleOrNull()
        val entry = if (s.orderType == "Exécution au marché") s.marketPrice else s.entryText.replace(',', '.').toDoubleOrNull()
        val sl = s.slText.replace(',', '.').toDoubleOrNull()
        val tp = s.tpText.replace(',', '.').toDoubleOrNull()

        val error = when {
            lot == null || lot < 0.01 -> "Volume invalide : le minimum sur XAUUSD est 0.01 lot."
            entry == null -> "Prix d'entrée invalide."
            sl == null || sl <= 0.0 -> "Sécurité refusée : indiquez TOUJOURS un Stop-Loss avant d'ouvrir un ordre."
            tp == null || tp <= 0.0 -> "Indiquez un Take-Profit pour définir votre objectif R:R."
            s.orderType == "Buy Limit" && entry >= s.marketPrice -> "Un Buy Limit doit être placé SOUS le prix actuel (${"%.2f".format(s.marketPrice)} $)."
            s.orderType == "Sell Limit" && entry <= s.marketPrice -> "Un Sell Limit doit être placé AU-DESSUS du prix actuel (${"%.2f".format(s.marketPrice)} $)."
            s.orderType == "Buy Stop" && entry <= s.marketPrice -> "Un Buy Stop doit être placé AU-DESSUS du prix actuel (${"%.2f".format(s.marketPrice)} $)."
            s.orderType == "Sell Stop" && entry >= s.marketPrice -> "Un Sell Stop doit être placé SOUS le prix actuel (${"%.2f".format(s.marketPrice)} $)."
            s.isBuy && sl >= entry -> "Erreur BUY : votre Stop-Loss doit être SOUS le prix d'entrée."
            s.isBuy && tp <= entry -> "Erreur BUY : votre Take-Profit doit être AU-DESSUS du prix d'entrée."
            !s.isBuy && sl <= entry -> "Erreur SELL : votre Stop-Loss doit être AU-DESSUS du prix d'entrée."
            !s.isBuy && tp >= entry -> "Erreur SELL : votre Take-Profit doit être SOUS le prix d'entrée."
            else -> null
        }

        if (error != null) {
            _mt5SimState.update { it.copy(feedbackMessage = error, feedbackIsSuccess = false) }
            return
        }

        val slDist = abs(entry!! - sl!!)
        val tpDist = abs(tp!! - entry)
        val rr = tpDist / slDist.coerceAtLeast(0.01)
        val riskUsd = lot!! * slDist * 100.0
        val profitUsd = lot * tpDist * 100.0
        val lotWarning = if (lot > 0.05) " Attention : volume élevé pour débutant !" else ""
        val rrText = if (rr < 1.5) " Ratio R:R faible (1:${"%.2f".format(rr)})." else " Excellent R:R (1:${"%.2f".format(rr)}) !"

        _mt5SimState.update {
            it.copy(
                feedbackMessage = "Ordre validé : ${if (s.isBuy) "BUY" else "SELL"} $lot lot XAUUSD • Risque ${"%.2f".format(riskUsd)} $ / Gain potentiel ${"%.2f".format(profitUsd)} $.$rrText$lotWarning",
                feedbackIsSuccess = true
            )
        }
    }

    // --- Quiz Player ---
    fun startQuiz(quizId: String) {
        val quiz = QuizData.quizzes.find { it.id == quizId } ?: return
        _quizSession.value = QuizSessionState(activeQuiz = quiz)
    }

    fun selectAnswer(optionIndex: Int) {
        val session = _quizSession.value
        if (session.selectedOptionIndex != null || session.activeQuiz == null) return
        val newAnswers = session.answers.toMutableMap()
        newAnswers[session.currentQuestionIndex] = optionIndex
        _quizSession.value = session.copy(
            selectedOptionIndex = optionIndex,
            answers = newAnswers
        )
    }

    fun nextQuestion() {
        val session = _quizSession.value
        val quiz = session.activeQuiz ?: return
        if (session.currentQuestionIndex < quiz.questions.lastIndex) {
            _quizSession.value = session.copy(
                currentQuestionIndex = session.currentQuestionIndex + 1,
                selectedOptionIndex = null
            )
        } else {
            val finalScore = session.score
            viewModelScope.launch {
                repository.saveQuizBestScore(quiz.id, finalScore)
            }
            _quizSession.value = session.copy(isFinished = true)
        }
    }

    fun closeQuiz() {
        _quizSession.value = QuizSessionState()
    }
}
