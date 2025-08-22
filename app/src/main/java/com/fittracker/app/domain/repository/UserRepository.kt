package com.fittracker.app.domain.repository

import com.fittracker.app.domain.model.User
import kotlinx.coroutines.flow.Flow

/**
 * Repository للمستخدم
 */
interface UserRepository {
    /**
     * الحصول على المستخدم الحالي
     */
    suspend fun getCurrentUser(): User

    /**
     * الحصول على المستخدم الحالي كـ Flow
     */
    fun getCurrentUserFlow(): Flow<User?>

    /**
     * الحصول على المستخدم بواسطة المعرف
     */
    suspend fun getUserById(userId: Long): User?

    /**
     * إنشاء مستخدم جديد
     */
    suspend fun createUser(user: User): User

    /**
     * تحديث بيانات المستخدم
     */
    suspend fun updateUser(user: User): User

    /**
     * حذف المستخدم
     */
    suspend fun deleteUser(userId: Long)

    /**
     * التحقق من وجود مستخدم
     */
    suspend fun hasUser(): Boolean

    /**
     * الحصول على جميع المستخدمين
     */
    suspend fun getAllUsers(): List<User>

    /**
     * البحث عن المستخدمين
     */
    suspend fun searchUsers(query: String): List<User>
}