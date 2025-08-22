package com.fittracker.app.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * نموذج المستخدم
 */
@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String = "",
    val age: Int = 0,
    val weight: Double = 0.0, // بالكيلوجرام
    val height: Double = 0.0, // بالسنتيمتر
    val gender: Gender = Gender.MALE,
    val activityLevel: ActivityLevel = ActivityLevel.MODERATE,
    val dailyStepGoal: Int = 10000,
    val dailyCalorieGoal: Int = 2000,
    val dailyWaterGoal: Int = 2000, // بالملليلتر
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
) {
    /**
     * حساب مؤشر كتلة الجسم (BMI)
     */
    fun calculateBMI(): Double {
        return if (height > 0) {
            weight / ((height / 100) * (height / 100))
        } else {
            0.0
        }
    }

    /**
     * الحصول على فئة مؤشر كتلة الجسم
     */
    fun getBMICategory(): BMICategory {
        val bmi = calculateBMI()
        return when {
            bmi < 18.5 -> BMICategory.UNDERWEIGHT
            bmi < 25 -> BMICategory.NORMAL
            bmi < 30 -> BMICategory.OVERWEIGHT
            else -> BMICategory.OBESE
        }
    }

    /**
     * حساب معدل الأيض الأساسي (BMR)
     */
    fun calculateBMR(): Double {
        return when (gender) {
            Gender.MALE -> 88.362 + (13.397 * weight) + (4.799 * height) - (5.677 * age)
            Gender.FEMALE -> 447.593 + (9.247 * weight) + (3.098 * height) - (4.330 * age)
        }
    }

    /**
     * حساب إجمالي استهلاك الطاقة اليومي (TDEE)
     */
    fun calculateTDEE(): Double {
        val bmr = calculateBMR()
        return bmr * activityLevel.multiplier
    }
}

/**
 * الجنس
 */
enum class Gender {
    MALE, FEMALE
}

/**
 * مستوى النشاط
 */
enum class ActivityLevel(val multiplier: Double, val description: String) {
    SEDENTARY(1.2, "قليل النشاط"),
    LIGHTLY_ACTIVE(1.375, "نشاط خفيف"),
    MODERATE(1.55, "نشاط معتدل"),
    VERY_ACTIVE(1.725, "نشاط عالي"),
    EXTREMELY_ACTIVE(1.9, "نشاط عالي جداً")
}

/**
 * فئات مؤشر كتلة الجسم
 */
enum class BMICategory(val description: String, val color: String) {
    UNDERWEIGHT("نقص وزن", "#FF9800"),
    NORMAL("وزن طبيعي", "#4CAF50"),
    OVERWEIGHT("وزن زائد", "#FF9800"),
    OBESE("سمنة", "#F44336")
}