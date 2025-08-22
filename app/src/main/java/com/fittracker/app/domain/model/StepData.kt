package com.fittracker.app.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * نموذج بيانات الخطوات
 */
@Entity(tableName = "step_data")
data class StepData(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val userId: Long = 0,
    val date: String, // YYYY-MM-DD format
    val steps: Int = 0,
    val calories: Double = 0.0,
    val distance: Double = 0.0, // بالكيلومترات
    val activeMinutes: Int = 0,
    val sedentaryMinutes: Int = 0,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
) {
    /**
     * حساب نسبة تحقيق الهدف
     */
    fun getGoalPercentage(dailyGoal: Int): Float {
        return if (dailyGoal > 0) {
            (steps.toFloat() / dailyGoal).coerceIn(0f, 1f)
        } else {
            0f
        }
    }

    /**
     * التحقق من تحقيق الهدف
     */
    fun isGoalAchieved(dailyGoal: Int): Boolean {
        return steps >= dailyGoal
    }

    /**
     * الحصول على نص التقدم
     */
    fun getProgressText(dailyGoal: Int): String {
        return "$steps / $dailyGoal خطوة"
    }

    /**
     * حساب السعرات الحرارية بناءً على الوزن
     */
    fun calculateCalories(weight: Double): Double {
        // متوسط السعرات الحرارية لكل خطوة بناءً على الوزن
        val caloriesPerStep = when {
            weight < 60 -> 0.04
            weight < 80 -> 0.05
            else -> 0.06
        }
        return steps * caloriesPerStep
    }

    /**
     * حساب المسافة
     */
    fun calculateDistance(): Double {
        // متوسط طول الخطوة 0.762 متر
        val distanceInMeters = steps * 0.762
        return distanceInMeters / 1000 // تحويل إلى كيلومترات
    }
}

/**
 * نموذج إحصائيات الخطوات الأسبوعية
 */
data class WeeklyStepStats(
    val weekStartDate: String,
    val weekEndDate: String,
    val totalSteps: Int = 0,
    val averageSteps: Int = 0,
    val totalCalories: Double = 0.0,
    val totalDistance: Double = 0.0,
    val goalAchievedDays: Int = 0,
    val dailyGoal: Int = 10000,
    val dailyData: List<StepData> = emptyList()
) {
    /**
     * حساب نسبة تحقيق الهدف الأسبوعي
     */
    fun getWeeklyGoalPercentage(): Float {
        val weeklyGoal = dailyGoal * 7
        return if (weeklyGoal > 0) {
            (totalSteps.toFloat() / weeklyGoal).coerceIn(0f, 1f)
        } else {
            0f
        }
    }

    /**
     * الحصول على أفضل يوم
     */
    fun getBestDay(): StepData? {
        return dailyData.maxByOrNull { it.steps }
    }

    /**
     * الحصول على أسوأ يوم
     */
    fun getWorstDay(): StepData? {
        return dailyData.minByOrNull { it.steps }
    }
}

/**
 * نموذج إحصائيات الخطوات الشهرية
 */
data class MonthlyStepStats(
    val month: String, // YYYY-MM format
    val totalSteps: Int = 0,
    val averageSteps: Int = 0,
    val totalCalories: Double = 0.0,
    val totalDistance: Double = 0.0,
    val goalAchievedDays: Int = 0,
    val totalDays: Int = 0,
    val dailyGoal: Int = 10000,
    val weeklyStats: List<WeeklyStepStats> = emptyList()
) {
    /**
     * حساب نسبة تحقيق الهدف الشهري
     */
    fun getMonthlyGoalPercentage(): Float {
        val monthlyGoal = dailyGoal * totalDays
        return if (monthlyGoal > 0) {
            (totalSteps.toFloat() / monthlyGoal).coerceIn(0f, 1f)
        } else {
            0f
        }
    }

    /**
     * حساب معدل تحقيق الأهداف
     */
    fun getGoalAchievementRate(): Float {
        return if (totalDays > 0) {
            goalAchievedDays.toFloat() / totalDays
        } else {
            0f
        }
    }
}