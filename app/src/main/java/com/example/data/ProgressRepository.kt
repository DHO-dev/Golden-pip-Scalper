package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "orxau_progress")

data class UserProgress(
    val checkedCriteriaKeys: Set<String> = emptySet(),
    val bestQuizScores: Map<String, Int> = emptyMap(),
    val preTradeChecklistKeys: Set<String> = emptySet(),
    val disciplinedTradesCount: Int = 0
)

class ProgressRepository(private val context: Context) {
    private val checkedCriteriaKey = stringSetPreferencesKey("checked_criteria")
    private val preTradeKey = stringSetPreferencesKey("pre_trade_checklist")
    private val disciplinedTradesKey = intPreferencesKey("disciplined_trades_count")

    private fun quizScoreKey(quizId: String) = intPreferencesKey("quiz_best_$quizId")

    val progressFlow: Flow<UserProgress> = context.dataStore.data.map { prefs ->
        val scores = QuizData.quizzes.associate { quiz ->
            quiz.id to (prefs[quizScoreKey(quiz.id)] ?: -1)
        }.filterValues { it >= 0 }

        UserProgress(
            checkedCriteriaKeys = prefs[checkedCriteriaKey] ?: emptySet(),
            bestQuizScores = scores,
            preTradeChecklistKeys = prefs[preTradeKey] ?: emptySet(),
            disciplinedTradesCount = prefs[disciplinedTradesKey] ?: 0
        )
    }

    suspend fun toggleCriterion(key: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[checkedCriteriaKey]?.toMutableSet() ?: mutableSetOf()
            if (!current.add(key)) current.remove(key)
            prefs[checkedCriteriaKey] = current
        }
    }

    suspend fun saveQuizBestScore(quizId: String, score: Int) {
        val key = quizScoreKey(quizId)
        context.dataStore.edit { prefs ->
            val prev = prefs[key] ?: -1
            if (score > prev) {
                prefs[key] = score
            }
        }
    }

    suspend fun togglePreTradeCheck(key: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[preTradeKey]?.toMutableSet() ?: mutableSetOf()
            if (!current.add(key)) current.remove(key)
            prefs[preTradeKey] = current
        }
    }

    suspend fun resetPreTradeChecks() {
        context.dataStore.edit { prefs ->
            prefs[preTradeKey] = emptySet()
        }
    }

    suspend fun setDisciplinedTradesCount(count: Int) {
        context.dataStore.edit { prefs ->
            prefs[disciplinedTradesKey] = count.coerceIn(0, 30)
        }
    }
}
