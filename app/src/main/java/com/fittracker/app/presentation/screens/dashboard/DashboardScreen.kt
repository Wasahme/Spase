package com.fittracker.app.presentation.screens.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fittracker.app.R
import com.fittracker.app.presentation.components.DashboardCard
import com.fittracker.app.presentation.components.ProgressRing
import com.fittracker.app.presentation.components.StatCard
import com.fittracker.app.presentation.theme.*
import com.fittracker.app.presentation.viewmodel.MainViewModel
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun DashboardScreen(
    mainViewModel: MainViewModel
) {
    val userState by mainViewModel.userState.collectAsState()
    val currentSteps by mainViewModel.currentSteps.collectAsState()
    val currentCalories by mainViewModel.currentCalories.collectAsState()
    val currentDistance by mainViewModel.currentDistance.collectAsState()
    val currentWater by mainViewModel.currentWater.collectAsState()
    val isLoading by mainViewModel.isLoading.collectAsState()
    val error by mainViewModel.error.collectAsState()

    val user = userState
    val progressPercentage = mainViewModel.getProgressPercentage()
    val isGoalAchieved = mainViewModel.isGoalAchieved()
    val progressText = mainViewModel.getProgressText()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // شريط العنوان
        DashboardHeader()
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // بطاقة التقدم الرئيسية
        if (user != null) {
            MainProgressCard(
                progressPercentage = progressPercentage,
                progressText = progressText,
                isGoalAchieved = isGoalAchieved,
                dailyGoal = user.dailyStepGoal
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // بطاقات الإحصائيات
            StatisticsSection(
                currentSteps = currentSteps,
                currentCalories = currentCalories,
                currentDistance = currentDistance,
                currentWater = currentWater,
                dailyWaterGoal = user.dailyWaterGoal
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // بطاقات الإجراءات السريعة
            QuickActionsSection()
        } else {
            // رسالة الترحيب للمستخدمين الجدد
            WelcomeCard()
        }
        
        // عرض رسالة الخطأ إذا وجدت
        error?.let { errorMessage ->
            Spacer(modifier = Modifier.height(16.dp))
            ErrorCard(errorMessage = errorMessage) {
                mainViewModel.clearError()
            }
        }
    }
}

@Composable
private fun DashboardHeader() {
    val currentDate = remember {
        SimpleDateFormat("EEEE, dd MMMM yyyy", Locale("ar")).format(Date())
    }
    
    Column {
        Text(
            text = stringResource(R.string.dashboard_title),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = currentDate,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun MainProgressCard(
    progressPercentage: Float,
    progressText: String,
    isGoalAchieved: Boolean,
    dailyGoal: Int
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // حلقة التقدم
            ProgressRing(
                progress = progressPercentage,
                modifier = Modifier.size(120.dp),
                color = if (isGoalAchieved) successColor else stepsPrimary
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // نص التقدم
            Text(
                text = progressText,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // رسالة التحفيز
            Text(
                text = if (isGoalAchieved) {
                    "مبروك! لقد حققت هدفك اليوم 🎉"
                } else {
                    "استمر في التقدم نحو هدفك 💪"
                },
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun StatisticsSection(
    currentSteps: Int,
    currentCalories: Double,
    currentDistance: Double,
    currentWater: Int,
    dailyWaterGoal: Int
) {
    Column {
        Text(
            text = "إحصائيات اليوم",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            StatCard(
                title = "السعرات",
                value = "${currentCalories.toInt()}",
                unit = "سعرة",
                icon = Icons.Default.LocalFireDepartment,
                color = caloriesPrimary,
                modifier = Modifier.weight(1f)
            )
            
            StatCard(
                title = "المسافة",
                value = String.format("%.1f", currentDistance),
                unit = "كم",
                icon = Icons.Default.Place,
                color = infoColor,
                modifier = Modifier.weight(1f)
            )
        }
        
        Spacer(modifier = Modifier.height(12.dp))
        
        StatCard(
            title = "الماء",
            value = "$currentWater",
            unit = "مل",
            icon = Icons.Default.WaterDrop,
            color = waterPrimary,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun QuickActionsSection() {
    Column {
        Text(
            text = "إجراءات سريعة",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            QuickActionCard(
                title = "إضافة تمرين",
                icon = Icons.Default.FitnessCenter,
                color = exercisePrimary,
                modifier = Modifier.weight(1f)
            )
            
            QuickActionCard(
                title = "تسجيل طعام",
                icon = Icons.Default.Restaurant,
                color = nutritionPrimary,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun QuickActionCard(
    title: String,
    icon: ImageVector,
    color: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = color,
                modifier = Modifier.size(32.dp)
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
private fun WelcomeCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = Icons.Default.PersonAdd,
                contentDescription = null,
                modifier = Modifier.size(48.dp),
                tint = MaterialTheme.colorScheme.onPrimaryContainer
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                text = "مرحباً بك في FitTracker!",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = "ابدأ بتحديث ملفك الشخصي لتتبع تقدمك",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    }
}

@Composable
private fun ErrorCard(
    errorMessage: String,
    onDismiss: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.errorContainer
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Error,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onErrorContainer
            )
            
            Spacer(modifier = Modifier.width(12.dp))
            
            Text(
                text = errorMessage,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onErrorContainer,
                modifier = Modifier.weight(1f)
            )
            
            IconButton(onClick = onDismiss) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "إغلاق",
                    tint = MaterialTheme.colorScheme.onErrorContainer
                )
            }
        }
    }
}