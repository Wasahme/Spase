package com.fittracker.steps

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat
import androidx.lifecycle.LifecycleService
import com.fittracker.MainActivity
import com.fittracker.R
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class StepsForegroundService : LifecycleService(), SensorEventListener {
	@Inject lateinit var stepsRepository: StepsRepository

	private lateinit var sensorManager: SensorManager
	private var stepCounter: Sensor? = null
	private var initialSteps: Int? = null
	private var currentSteps: Int = 0

	override fun onCreate() {
		super.onCreate()
		sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
		stepCounter = sensorManager.getDefaultSensor(Sensor.TYPE_STEP_COUNTER)
		createNotificationChannel()
		startForeground(1, buildNotification(currentSteps))
		stepCounter?.let {
			sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_NORMAL)
		}
	}

	override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
		return START_STICKY
	}

	override fun onDestroy() {
		sensorManager.unregisterListener(this)
		super.onDestroy()
	}

	override fun onBind(intent: Intent): IBinder? {
		return super.onBind(intent)
	}

	override fun onSensorChanged(event: SensorEvent?) {
		if (event?.sensor?.type == Sensor.TYPE_STEP_COUNTER) {
			val totalSinceBoot = event.values.firstOrNull()?.toInt() ?: return
			if (initialSteps == null) {
				initialSteps = totalSinceBoot
			}
			currentSteps = totalSinceBoot - (initialSteps ?: 0)
			stepsRepository.updateSteps(currentSteps)
			val notification = buildNotification(currentSteps)
			val mgr = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
			mgr.notify(1, notification)
		}
	}

	override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) = Unit

	private fun buildNotification(steps: Int): Notification {
		val intent = Intent(this, MainActivity::class.java)
		val flags = PendingIntent.FLAG_UPDATE_CURRENT or if (Build.VERSION.SDK_INT >= 23) PendingIntent.FLAG_IMMUTABLE else 0
		val pendingIntent = PendingIntent.getActivity(this, 0, intent, flags)
		return NotificationCompat.Builder(this, CHANNEL_ID)
			.setContentTitle(getString(R.string.app_name))
			.setContentText(getString(R.string.steps_notification_text, steps))
			.setSmallIcon(R.mipmap.ic_launcher)
			.setContentIntent(pendingIntent)
			.setOngoing(true)
			.build()
	}

	private fun createNotificationChannel() {
		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
			val channel = NotificationChannel(CHANNEL_ID, getString(R.string.steps_channel_name), NotificationManager.IMPORTANCE_LOW)
			val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
			manager.createNotificationChannel(channel)
		}
	}

	companion object {
		const val CHANNEL_ID = "steps_channel"
	}
}