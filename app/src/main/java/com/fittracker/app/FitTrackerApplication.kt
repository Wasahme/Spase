package com.fittracker.app

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.hilt.work.HiltWorkerFactory
import androidx.work.Configuration
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

@HiltAndroidApp
class FitTrackerApplication : Application(), Configuration.Provider {

    @Inject
    lateinit var workerFactory: HiltWorkerFactory

    override fun onCreate() {
        super.onCreate()
        createNotificationChannels()
    }

    /**
     * إنشاء قنوات الإشعارات المطلوبة للتطبيق
     */
    private fun createNotificationChannels() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

            // قناة عداد الخطوات
            val stepCounterChannel = NotificationChannel(
                STEP_COUNTER_CHANNEL_ID,
                "عداد الخطوات",
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "إشعارات تتبع الخطوات في الخلفية"
                setShowBadge(false)
            }

            // قناة التمارين
            val workoutChannel = NotificationChannel(
                WORKOUT_CHANNEL_ID,
                "التمارين",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "تذكيرات وإشعارات التمارين"
                setShowBadge(true)
            }

            // قناة التغذية
            val nutritionChannel = NotificationChannel(
                NUTRITION_CHANNEL_ID,
                "التغذية",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "تذكيرات الماء والتغذية"
                setShowBadge(true)
            }

            // قناة الإنجازات
            val achievementsChannel = NotificationChannel(
                ACHIEVEMENTS_CHANNEL_ID,
                "الإنجازات",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "إشعارات الإنجازات والأهداف المحققة"
                setShowBadge(true)
            }

            // إنشاء القنوات
            notificationManager.createNotificationChannels(
                listOf(
                    stepCounterChannel,
                    workoutChannel,
                    nutritionChannel,
                    achievementsChannel
                )
            )
        }
    }

    override fun getWorkManagerConfiguration(): Configuration {
        return Configuration.Builder()
            .setWorkerFactory(workerFactory)
            .build()
    }

    companion object {
        const val STEP_COUNTER_CHANNEL_ID = "step_counter_channel"
        const val WORKOUT_CHANNEL_ID = "workout_channel"
        const val NUTRITION_CHANNEL_ID = "nutrition_channel"
        const val ACHIEVEMENTS_CHANNEL_ID = "achievements_channel"
    }
}