package com.fittracker.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.fittracker.ui.screens.dashboard.DashboardScreen

object Routes {
	const val DASHBOARD = "dashboard"
}

@Composable
fun FitNavHost() {
	val navController = rememberNavController()
	NavHost(navController = navController, startDestination = Routes.DASHBOARD) {
		composable(Routes.DASHBOARD) {
			DashboardScreen(onStartService = { /* TODO wire to service */ })
		}
	}
}