package com.fittracker.ui.screens.dashboard

import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import android.content.pm.PackageManager

@Composable
fun rememberPermissionsRequest(): () -> Unit {
	val context = LocalContext.current
	var requested by remember { mutableStateOf(false) }
	val permissions = buildList {
		add(Manifest.permission.ACTIVITY_RECOGNITION)
		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
			add(Manifest.permission.POST_NOTIFICATIONS)
		}
	}
	val launcher = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { _ -> }
	return {
		if (!requested) {
			requested = true
			launcher.launch(permissions.toTypedArray())
		}
	}
}