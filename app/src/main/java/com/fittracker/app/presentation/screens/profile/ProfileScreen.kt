package com.fittracker.app.presentation.screens.profile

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
fun ProfileScreen(
    mainViewModel: MainViewModel
) {
    val userState by mainViewModel.userState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // شريط العنوان
        ProfileHeader()
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // معلومات المستخدم
        if (userState != null) {
            UserInfoSection(user = userState!!)
        } else {
            WelcomeSection()
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // قائمة الإعدادات
        SettingsSection()
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // معلومات التطبيق
        AppInfoSection()
    }
}

@Composable
private fun ProfileHeader() {
    Column {
        Text(
            text = stringResource(R.string.profile_title),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "إدارة ملفك الشخصي وإعدادات التطبيق",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun UserInfoSection(user: com.fittracker.app.domain.model.User) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = stringResource(R.string.profile_personal_info),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            UserInfoItem(
                icon = Icons.Default.Person,
                title = stringResource(R.string.profile_name),
                value = user.name.ifEmpty { "غير محدد" }
            )
            
            UserInfoItem(
                icon = Icons.Default.Cake,
                title = stringResource(R.string.profile_age),
                value = "${user.age} سنة"
            )
            
            UserInfoItem(
                icon = Icons.Default.MonitorWeight,
                title = stringResource(R.string.profile_weight),
                value = "${user.weight} كجم"
            )
            
            UserInfoItem(
                icon = Icons.Default.Height,
                title = stringResource(R.string.profile_height),
                value = "${user.height} سم"
            )
            
            UserInfoItem(
                icon = Icons.Default.Person,
                title = stringResource(R.string.profile_gender),
                value = if (user.gender == com.fittracker.app.domain.model.Gender.MALE) 
                    stringResource(R.string.profile_male) 
                else 
                    stringResource(R.string.profile_female)
            )
            
            UserInfoItem(
                icon = Icons.Default.FitnessCenter,
                title = stringResource(R.string.profile_activity_level),
                value = user.activityLevel.description
            )
        }
    }
}

@Composable
private fun UserInfoItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    value: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(20.dp)
        )
        
        Spacer(modifier = Modifier.width(12.dp))
        
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
private fun WelcomeSection() {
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
                text = "قم بتحديث ملفك الشخصي لبدء تتبع تقدمك",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Button(
                onClick = { /* تحديث الملف الشخصي */ },
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            ) {
                Text(
                    text = "تحديث الملف الشخصي",
                    color = MaterialTheme.colorScheme.primaryContainer
                )
            }
        }
    }
}

@Composable
private fun SettingsSection() {
    Column {
        Text(
            text = "الإعدادات",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        SettingsItem(
            icon = Icons.Default.Notifications,
            title = stringResource(R.string.profile_notifications),
            subtitle = "إدارة الإشعارات والتذكيرات"
        )
        
        SettingsItem(
            icon = Icons.Default.Settings,
            title = stringResource(R.string.profile_settings),
            subtitle = "إعدادات التطبيق العامة"
        )
        
        SettingsItem(
            icon = Icons.Default.Security,
            title = stringResource(R.string.profile_privacy),
            subtitle = "إعدادات الخصوصية والأمان"
        )
        
        SettingsItem(
            icon = Icons.Default.Info,
            title = stringResource(R.string.profile_about),
            subtitle = "معلومات حول التطبيق"
        )
    }
}

@Composable
private fun SettingsItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(24.dp)
            )
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
private fun AppInfoSection() {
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
                text = "معلومات التطبيق",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            InfoItem(
                icon = Icons.Default.Info,
                text = "الإصدار: 1.0.0"
            )
            
            InfoItem(
                icon = Icons.Default.Info,
                text = "تم التطوير بـ Kotlin و Jetpack Compose"
            )
            
            InfoItem(
                icon = Icons.Default.Info,
                text = "دعم كامل للغة العربية"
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