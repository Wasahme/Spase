package com.fittracker.ui.screens.dashboard

import android.app.Application
import android.content.Intent
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.fittracker.steps.StepsForegroundService
import com.fittracker.steps.StepsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
	application: Application,
	private val stepsRepository: StepsRepository
) : AndroidViewModel(application) {
	val todaySteps: StateFlow<Int> = stepsRepository.todaySteps
		.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), 0)

	fun createStartServiceIntent(): Intent = Intent(getApplication(), StepsForegroundService::class.java)
}