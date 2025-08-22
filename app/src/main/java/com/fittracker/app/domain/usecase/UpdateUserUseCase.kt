package com.fittracker.app.domain.usecase

import com.fittracker.app.domain.model.User
import com.fittracker.app.domain.repository.UserRepository
import javax.inject.Inject

/**
 * Use Case لتحديث بيانات المستخدم
 */
class UpdateUserUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    /**
     * تحديث بيانات المستخدم
     */
    suspend operator fun invoke(user: User): User {
        return userRepository.updateUser(user)
    }

    /**
     * إنشاء مستخدم جديد
     */
    suspend operator fun invoke(
        name: String,
        age: Int,
        weight: Double,
        height: Double,
        gender: com.fittracker.app.domain.model.Gender,
        activityLevel: com.fittracker.app.domain.model.ActivityLevel,
        dailyStepGoal: Int = 10000,
        dailyCalorieGoal: Int = 2000,
        dailyWaterGoal: Int = 2000
    ): User {
        val user = User(
            name = name,
            age = age,
            weight = weight,
            height = height,
            gender = gender,
            activityLevel = activityLevel,
            dailyStepGoal = dailyStepGoal,
            dailyCalorieGoal = dailyCalorieGoal,
            dailyWaterGoal = dailyWaterGoal
        )
        return userRepository.createUser(user)
    }

    /**
     * تحديث الهدف اليومي للخطوات
     */
    suspend operator fun invoke(dailyStepGoal: Int): User {
        val currentUser = userRepository.getCurrentUser()
        val updatedUser = currentUser.copy(dailyStepGoal = dailyStepGoal)
        return userRepository.updateUser(updatedUser)
    }

    /**
     * تحديث الهدف اليومي للسعرات الحرارية
     */
    suspend operator fun invoke(dailyCalorieGoal: Int): User {
        val currentUser = userRepository.getCurrentUser()
        val updatedUser = currentUser.copy(dailyCalorieGoal = dailyCalorieGoal)
        return userRepository.updateUser(updatedUser)
    }

    /**
     * تحديث الهدف اليومي للماء
     */
    suspend operator fun invoke(dailyWaterGoal: Int): User {
        val currentUser = userRepository.getCurrentUser()
        val updatedUser = currentUser.copy(dailyWaterGoal = dailyWaterGoal)
        return userRepository.updateUser(updatedUser)
    }
}