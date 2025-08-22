package com.fittracker.app.domain.usecase

import com.fittracker.app.domain.model.User
import com.fittracker.app.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Use Case للحصول على بيانات المستخدم
 */
class GetUserUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    /**
     * الحصول على المستخدم الحالي
     */
    suspend operator fun invoke(): User {
        return userRepository.getCurrentUser()
    }

    /**
     * الحصول على المستخدم كـ Flow
     */
    operator fun invoke(): Flow<User?> {
        return userRepository.getCurrentUserFlow()
    }

    /**
     * الحصول على المستخدم بواسطة المعرف
     */
    suspend operator fun invoke(userId: Long): User? {
        return userRepository.getUserById(userId)
    }
}