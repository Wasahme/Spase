package com.fittracker.app.presentation.screens.nutrition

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
import com.fittracker.app.presentation.components.StatCard
import com.fittracker.app.presentation.theme.*
import com.fittracker.app.presentation.viewmodel.MainViewModel

@Composable
fun NutritionScreen(
    mainViewModel: MainViewModel
) {
    val currentWater by mainViewModel.currentWater.collectAsState()
    val userState by mainViewModel.userState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // شريط العنوان
        NutritionHeader()
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // إحصائيات التغذية
        NutritionStatsSection(
            currentWater = currentWater,
            dailyWaterGoal = userState?.dailyWaterGoal ?: 2000
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // الإجراءات السريعة
        NutritionQuickActionsSection()
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // معلومات التغذية
        NutritionInfoSection()
    }
}

@Composable
private fun NutritionHeader() {
    Column {
        Text(
            text = stringResource(R.string.nutrition_title),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "تتبع تغذيتك اليومية",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun NutritionStatsSection(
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
                title = "الماء",
                value = "$currentWater",
                unit = "مل",
                icon = Icons.Default.WaterDrop,
                color = waterPrimary,
                modifier = Modifier.weight(1f)
            )
            
            StatCard(
                title = "الهدف",
                value = "$dailyWaterGoal",
                unit = "مل",
                icon = Icons.Default.TrackChanges,
                color = nutritionPrimary,
                modifier = Modifier.weight(1f)
            )
        }
        
        Spacer(modifier = Modifier.height(12.dp))
        
        // شريط تقدم الماء
        WaterProgressBar(
            current = currentWater,
            goal = dailyWaterGoal
        )
    }
}

@Composable
private fun WaterProgressBar(
    current: Int,
    goal: Int
) {
    val progress = (current.toFloat() / goal).coerceIn(0f, 1f)
    
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "تقدم الماء",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium
                )
                
                Text(
                    text = "${(progress * 100).toInt()}%",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = waterPrimary
                )
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            LinearProgressIndicator(
                progress = progress,
                modifier = Modifier.fillMaxWidth(),
                color = waterPrimary,
                trackColor = MaterialTheme.colorScheme.surfaceVariant
            )
        }
    }
}

@Composable
private fun NutritionQuickActionsSection() {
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
            Button(
                onClick = { /* إضافة طعام */ },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = nutritionPrimary
                )
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(stringResource(R.string.nutrition_add_food))
            }
            
            OutlinedButton(
                onClick = { /* مسح الباركود */ },
                modifier = Modifier.weight(1f)
            ) {
                Icon(
                    imageVector = Icons.Default.QrCodeScanner,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(stringResource(R.string.nutrition_scan_barcode))
            }
        }
        
        Spacer(modifier = Modifier.height(12.dp))
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = { /* مذكرة الطعام */ },
                modifier = Modifier.weight(1f)
            ) {
                Icon(
                    imageVector = Icons.Default.Book,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(stringResource(R.string.nutrition_food_diary))
            }
            
            OutlinedButton(
                onClick = { /* خطط الوجبات */ },
                modifier = Modifier.weight(1f)
            ) {
                Icon(
                    imageVector = Icons.Default.Restaurant,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(stringResource(R.string.nutrition_meal_plans))
            }
        }
    }
}

@Composable
private fun NutritionInfoSection() {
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
                text = "نصائح التغذية",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            InfoItem(
                icon = Icons.Default.Info,
                text = "اشرب 8 أكواب من الماء يومياً"
            )
            
            InfoItem(
                icon = Icons.Default.Info,
                text = "تناول وجبات متوازنة تحتوي على جميع العناصر الغذائية"
            )
            
            InfoItem(
                icon = Icons.Default.Info,
                text = "قلل من الأطعمة المصنعة والسكريات المضافة"
            )
            
            InfoItem(
                icon = Icons.Default.Info,
                text = "تناول الفواكه والخضروات الطازجة"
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