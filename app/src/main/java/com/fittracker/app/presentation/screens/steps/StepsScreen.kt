package com.fittracker.app.presentation.screens.steps

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.fittracker.app.R
import com.fittracker.app.presentation.components.ProgressRing
import com.fittracker.app.presentation.components.StatCard
import com.fittracker.app.presentation.theme.*
import com.fittracker.app.presentation.viewmodel.MainViewModel

@Composable
fun StepsScreen(
    mainViewModel: MainViewModel
) {
    val userState by mainViewModel.userState.collectAsState()
    val currentSteps by mainViewModel.currentSteps.collectAsState()
    val currentCalories by mainViewModel.currentCalories.collectAsState()
    val currentDistance by mainViewModel.currentDistance.collectAsState()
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
        StepsHeader()
        
        Spacer(modifier = Modifier.height(16.dp))
        
        if (user != null) {
            // بطاقة التقدم الرئيسية
            StepsProgressCard(
                progressPercentage = progressPercentage,
                progressText = progressText,
                isGoalAchieved = isGoalAchieved,
                dailyGoal = user.dailyStepGoal
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // بطاقات الإحصائيات
            StepsStatisticsSection(
                currentSteps = currentSteps,
                currentCalories = currentCalories,
                currentDistance = currentDistance
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // أزرار التحكم
            StepsControlSection()
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // معلومات إضافية
            StepsInfoSection()
        } else {
            // رسالة للمستخدمين الجدد
            StepsWelcomeCard()
        }
        
        // عرض رسالة الخطأ إذا وجدت
        error?.let { errorMessage ->
            Spacer(modifier = Modifier.height(16.dp))
            StepsErrorCard(errorMessage = errorMessage) {
                mainViewModel.clearError()
            }
        }
    }
}

@Composable
private fun StepsHeader() {
    Column {
        Text(
            text = stringResource(R.string.steps_title),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "تتبع خطواتك اليومية",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun StepsProgressCard(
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
                modifier = Modifier.size(150.dp),
                color = if (isGoalAchieved) successColor else stepsPrimary,
                strokeWidth = 12f
            )
            
            Spacer(modifier = Modifier.height(20.dp))
            
            // نص التقدم
            Text(
                text = progressText,
                style = MaterialTheme.typography.headlineMedium,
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
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun StepsStatisticsSection(
    currentSteps: Int,
    currentCalories: Double,
    currentDistance: Double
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
                title = "الخطوات",
                value = "$currentSteps",
                unit = "خطوة",
                icon = Icons.Default.DirectionsRun,
                color = stepsPrimary,
                modifier = Modifier.weight(1f)
            )
            
            StatCard(
                title = "السعرات",
                value = "${currentCalories.toInt()}",
                unit = "سعرة",
                icon = Icons.Default.LocalFireDepartment,
                color = caloriesPrimary,
                modifier = Modifier.weight(1f)
            )
        }
        
        Spacer(modifier = Modifier.height(12.dp))
        
        StatCard(
            title = "المسافة",
            value = String.format("%.1f", currentDistance),
            unit = "كم",
            icon = Icons.Default.Place,
            color = infoColor,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun StepsControlSection() {
    Column {
        Text(
            text = "التحكم",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = { /* بدء التتبع */ },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = stepsPrimary
                )
            ) {
                Icon(
                    imageVector = Icons.Default.PlayArrow,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("بدء التتبع")
            }
            
            OutlinedButton(
                onClick = { /* إيقاف التتبع */ },
                modifier = Modifier.weight(1f)
            ) {
                Icon(
                    imageVector = Icons.Default.Stop,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("إيقاف التتبع")
            }
        }
    }
}

@Composable
private fun StepsInfoSection() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "معلومات مهمة",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            InfoItem(
                icon = Icons.Default.Info,
                text = "يتم تتبع الخطوات تلقائياً في الخلفية"
            )
            
            InfoItem(
                icon = Icons.Default.Info,
                text = "احرص على حمل هاتفك معك أثناء المشي"
            )
            
            InfoItem(
                icon = Icons.Default.Info,
                text = "يمكنك تعديل هدفك اليومي من الإعدادات"
            )
        }
    }
}

@Composable
private fun InfoItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    text: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(16.dp)
        )
        
        Spacer(modifier = Modifier.width(8.dp))
        
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun StepsWelcomeCard() {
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
                imageVector = Icons.Default.DirectionsRun,
                contentDescription = null,
                modifier = Modifier.size(48.dp),
                tint = MaterialTheme.colorScheme.onPrimaryContainer
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                text = "ابدأ تتبع خطواتك!",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = "قم بتحديث ملفك الشخصي أولاً لبدء التتبع",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    }
}

@Composable
private fun StepsErrorCard(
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