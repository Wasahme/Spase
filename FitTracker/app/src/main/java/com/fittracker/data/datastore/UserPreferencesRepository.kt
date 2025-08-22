package com.fittracker.data.datastore

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private const val DATASTORE_NAME = "user_prefs"

val Context.userPrefsDataStore by preferencesDataStore(DATASTORE_NAME)

class UserPreferencesRepository(private val context: Context) {
	private object Keys {
		val dailyStepGoal: Preferences.Key<Int> = intPreferencesKey("daily_step_goal")
		val bodyWeightKg: Preferences.Key<Float> = floatPreferencesKey("body_weight_kg")
	}

	val dailyStepGoalFlow: Flow<Int> = context.userPrefsDataStore.data
		.map { it[Keys.dailyStepGoal] ?: 6000 }

	val bodyWeightKgFlow: Flow<Float> = context.userPrefsDataStore.data
		.map { it[Keys.bodyWeightKg] ?: 70f }

	suspend fun updateDailyStepGoal(goal: Int) {
		context.userPrefsDataStore.edit { prefs ->
			prefs[Keys.dailyStepGoal] = goal
		}
	}

	suspend fun updateBodyWeightKg(weightKg: Float) {
		context.userPrefsDataStore.edit { prefs ->
			prefs[Keys.bodyWeightKg] = weightKg
		}
	}
}