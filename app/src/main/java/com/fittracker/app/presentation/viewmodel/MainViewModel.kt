package com.fittracker.app.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fittracker.app.domain.model.User
import com.fittracker.app.domain.usecase.GetUserUseCase
import com.fittracker.app.domain.usecase.UpdateUserUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val getUserUseCase: GetUserUseCase,
    private val updateUserUseCase: UpdateUserUseCase
) : ViewModel() {

    // حالة المستخدم
    private val _userState = MutableStateFlow<User?>(null)
    val userState: StateFlow<User?> = _userState.asStateFlow()

    // حالة التحميل
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    // حالة الخطأ
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    // حالة عداد الخطوات
    private val _currentSteps = MutableStateFlow(0)
    val currentSteps: StateFlow<Int> = _currentSteps.asStateFlow()

    // حالة السعرات الحرارية
    private val _currentCalories = MutableStateFlow(0.0)
    val currentCalories: StateFlow<Double> = _currentCalories.asStateFlow()

    // حالة المسافة
    private val _currentDistance = MutableStateFlow(0.0)
    val currentDistance: StateFlow<Double> = _currentDistance.asStateFlow()

    // حالة الماء
    private val _currentWater = MutableStateFlow(0)
    val currentWater: StateFlow<Int> = _currentWater.asStateFlow()

    init {
        loadUserData()
    }

    /**
     * تحميل بيانات المستخدم
     */
    private fun loadUserData() {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                val user = getUserUseCase()
                _userState.value = user
                
                // حساب السعرات الحرارية والمسافة بناءً على الخطوات
                calculateMetrics()
            } catch (e: Exception) {
                _error.value = e.message ?: "خطأ في تحميل البيانات"
            } finally {
                _isLoading.value = false
            }
        }
    }

    /**
     * تحديث بيانات المستخدم
     */
    fun updateUser(user: User) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                updateUserUseCase(user)
                _userState.value = user
                calculateMetrics()
            } catch (e: Exception) {
                _error.value = e.message ?: "خطأ في تحديث البيانات"
            } finally {
                _isLoading.value = false
            }
        }
    }

    /**
     * تحديث عدد الخطوات
     */
    fun updateSteps(steps: Int) {
        _currentSteps.value = steps
        calculateMetrics()
    }

    /**
     * تحديث كمية الماء
     */
    fun updateWater(water: Int) {
        _currentWater.value = water
    }

    /**
     * حساب السعرات الحرارية والمسافة بناءً على الخطوات
     */
    private fun calculateMetrics() {
        val user = _userState.value ?: return
        val steps = _currentSteps.value
        
        // حساب المسافة (متوسط طول الخطوة 0.762 متر)
        val distanceInMeters = steps * 0.762
        _currentDistance.value = distanceInMeters / 1000 // تحويل إلى كيلومترات
        
        // حساب السعرات الحرارية
        val caloriesPerStep = when {
            user.weight < 60 -> 0.04
            user.weight < 80 -> 0.05
            else -> 0.06
        }
        _currentCalories.value = steps * caloriesPerStep
    }

    /**
     * مسح رسالة الخطأ
     */
    fun clearError() {
        _error.value = null
    }

    /**
     * إعادة تعيين البيانات اليومية
     */
    fun resetDailyData() {
        _currentSteps.value = 0
        _currentCalories.value = 0.0
        _currentDistance.value = 0.0
        _currentWater.value = 0
    }

    /**
     * الحصول على نسبة التقدم نحو الهدف اليومي
     */
    fun getProgressPercentage(): Float {
        val user = _userState.value ?: return 0f
        val dailyGoal = user.dailyStepGoal
        return if (dailyGoal > 0) {
            (_currentSteps.value.toFloat() / dailyGoal).coerceIn(0f, 1f)
        } else {
            0f
        }
    }

    /**
     * التحقق من تحقيق الهدف اليومي
     */
    fun isGoalAchieved(): Boolean {
        val user = _userState.value ?: return false
        return _currentSteps.value >= user.dailyStepGoal
    }

    /**
     * الحصول على نص التقدم
     */
    fun getProgressText(): String {
        val user = _userState.value ?: return ""
        val current = _currentSteps.value
        val goal = user.dailyStepGoal
        return "$current / $goal خطوة"
    }
}