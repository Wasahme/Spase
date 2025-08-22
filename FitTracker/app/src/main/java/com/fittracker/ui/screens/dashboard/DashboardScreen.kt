package com.fittracker.ui.screens.dashboard

import android.os.Build
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.fittracker.R


@Composable
fun DashboardScreen(onStartService: () -> Unit) {
	val viewModel = androidx.hilt.navigation.compose.hiltViewModel<DashboardViewModel>()
	val steps by viewModel.todaySteps.collectAsState()
	val context = LocalContext.current
	val requestPermissions = rememberPermissionsRequest()
	Column(
		modifier = Modifier.fillMaxSize().padding(PaddingValues(16.dp)),
		horizontalAlignment = Alignment.CenterHorizontally,
		verticalArrangement = Arrangement.spacedBy(16.dp)
	) {
		Text(text = stringResource(id = R.string.dashboard_title), style = MaterialTheme.typography.headlineMedium)
		Text(text = stringResource(id = R.string.steps_notification_text, steps), style = MaterialTheme.typography.bodyLarge)
		Button(onClick = {
			requestPermissions()
			val intent = viewModel.createStartServiceIntent()
			if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
				ContextCompat.startForegroundService(context, intent)
			} else {
				context.startService(intent)
			}
			onStartService()
		}) {
			Text(text = stringResource(id = R.string.start_steps_service))
		}
	}
}