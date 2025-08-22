package com.fittracker.steps

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class StepsRepository {
	private val _todaySteps = MutableStateFlow(0)
	val todaySteps: StateFlow<Int> = _todaySteps

	fun updateSteps(steps: Int) {
		_todaySteps.value = steps
	}
}