package com.example.data

enum class AccentTone {
    BLUE,
    GREEN,
    RED
}

enum class DiagramType {
    ORDER_TYPES,
    CANDLE_ANATOMY,
    SUPPORT_RESISTANCE,
    RISK_BALANCE,
    EMOTION_CYCLE,
    DISCIPLINE_GRID,
    EQUITY_CURVE
}

data class LessonSection(
    val id: String,
    val title: String,
    val summary: String,
    val bullets: List<String>,
    val keyFormulaOrTip: String? = null,
    val tone: AccentTone = AccentTone.BLUE
)

data class TradingStep(
    val number: Int,
    val title: String,
    val shortTitle: String,
    val period: String,
    val imageSummary: String,
    val validationCriterion: String,
    val validationChecks: List<String>,
    val tone: AccentTone,
    val diagramType: DiagramType,
    val xauApplicationTitle: String,
    val xauApplicationPoints: List<String>,
    val sections: List<LessonSection>,
    val quizId: String
)

data class Candle(
    val index: Int,
    val timeLabel: String,
    val open: Float,
    val high: Float,
    val low: Float,
    val close: Float,
    val annotation: String? = null
)

data class SupportResistanceZone(
    val label: String,
    val lowPrice: Float,
    val highPrice: Float,
    val isResistance: Boolean
)

data class TradePlanOverlay(
    val isBuy: Boolean,
    val entryPrice: Float,
    val stopLossPrice: Float,
    val takeProfitPrice: Float,
    val label: String
)

data class ChartScenario(
    val id: String,
    val title: String,
    val timeframe: String,
    val biasLabel: String,
    val biasIsBullish: Boolean,
    val description: String,
    val patternHighlight: String,
    val candles: List<Candle>,
    val zones: List<SupportResistanceZone>,
    val tradePlan: TradePlanOverlay
)

data class TechnicalIndicators(
    val ema9: List<Float?>,
    val ema21: List<Float?>,
    val rsi14: List<Float?>,
    val macdLine: List<Float?>,
    val signalLine: List<Float?>,
    val histogram: List<Float?>
)

data class PatternGuideItem(
    val id: String,
    val name: String,
    val category: String,
    val signalLabel: String,
    val tone: AccentTone,
    val description: String,
    val xauTip: String,
    val kind: PatternKind
)

enum class PatternKind {
    HAMMER,
    SHOOTING_STAR,
    DOJI,
    BULLISH_ENGULFING,
    BEARISH_ENGULFING,
    MORNING_STAR,
    DOUBLE_TOP,
    DOUBLE_BOTTOM,
    HEAD_AND_SHOULDERS,
    ASCENDING_TRIANGLE
}

data class QuizQuestion(
    val id: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class QuizDefinition(
    val id: String,
    val title: String,
    val subtitle: String,
    val badge: String,
    val tone: AccentTone,
    val questions: List<QuizQuestion>
)

data class GuideStep(
    val number: Int,
    val title: String,
    val subtitle: String,
    val explanation: String,
    val actions: List<String>,
    val proTip: String,
    val warning: String? = null,
    val tone: AccentTone
)

data class XauSessionInfo(
    val name: String,
    val hoursGmt: String,
    val startHour: Float,
    val endHour: Float,
    val volatilityLevel: String,
    val tone: AccentTone,
    val advice: String
)

data class MacroFactor(
    val title: String,
    val symbol: String,
    val correlation: String,
    val isInverse: Boolean,
    val explanation: String
)
