package com.fittracker.app.presentation.screens.exercises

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
import com.fittracker.app.presentation.viewmodel.MainViewModel

@Composable
fun ExercisesScreen(
    mainViewModel: MainViewModel
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // شريط العنوان
        ExercisesHeader()
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // فئات التمارين
        ExerciseCategoriesSection()
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // الإجراءات السريعة
        QuickActionsSection()
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // معلومات التمارين
        ExerciseInfoSection()
    }
}

@Composable
private fun ExercisesHeader() {
    Column {
        Text(
            text = stringResource(R.string.exercises_title),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "اختر نوع التمرين المناسب لك",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun ExerciseCategoriesSection() {
    Column {
        Text(
            text = stringResource(R.string.exercises_categories),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                ExerciseCategoryCard(
                    title = stringResource(R.string.exercises_cardio),
                    icon = Icons.Default.DirectionsRun,
                    color = exercisePrimary
                )
            }
            item {
                ExerciseCategoryCard(
                    title = stringResource(R.string.exercises_strength),
                    icon = Icons.Default.FitnessCenter,
                    color = exercisePrimary
                )
            }
            item {
                ExerciseCategoryCard(
                    title = stringResource(R.string.exercises_flexibility),
                    icon = Icons.Default.Accessibility,
                    color = exercisePrimary
                )
            }
            item {
                ExerciseCategoryCard(
                    title = stringResource(R.string.exercises_yoga),
                    icon = Icons.Default.SelfImprovement,
                    color = exercisePrimary
                )
            }
        }
    }
}

@Composable
private fun ExerciseCategoryCard(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    color: androidx.compose.ui.graphics.Color
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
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
            Button(
                onClick = { /* إضافة تمرين */ },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = exercisePrimary
                )
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(stringResource(R.string.exercises_add_workout))
            }
            
            OutlinedButton(
                onClick = { /* سجل التمارين */ },
                modifier = Modifier.weight(1f)
            ) {
                Icon(
                    imageVector = Icons.Default.History,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(stringResource(R.string.exercises_workout_history))
            }
        }
    }
}

@Composable
private fun ExerciseInfoSection() {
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
                text = "نصائح للتمارين",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            InfoItem(
                icon = Icons.Default.Info,
                text = "ابدأ بالإحماء لمدة 5-10 دقائق"
            )
            
            InfoItem(
                icon = Icons.Default.Info,
                text = "مارس التمارين بانتظام 3-5 مرات أسبوعياً"
            )
            
            InfoItem(
                icon = Icons.Default.Info,
                text = "استمع لجسمك ولا تفرط في التمارين"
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