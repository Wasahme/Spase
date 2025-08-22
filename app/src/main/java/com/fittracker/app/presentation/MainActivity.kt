package com.fittracker.app.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.lifecycleScope
import androidx.navigation.compose.rememberNavController
import com.fittracker.app.presentation.navigation.FitTrackerNavigation
import com.fittracker.app.presentation.theme.FitTrackerTheme
import com.fittracker.app.presentation.viewmodel.MainViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private var isReady by mutableStateOf(false)

    override fun onCreate(savedInstanceState: Bundle?) {
        // تثبيت شاشة البداية
        installSplashScreen().apply {
            setKeepOnScreenCondition { !isReady }
        }

        // تفعيل Edge-to-Edge
        enableEdgeToEdge()

        super.onCreate(savedInstanceState)

        // تهيئة التطبيق
        lifecycleScope.launch {
            initializeApp()
            isReady = true
        }

        setContent {
            val isDarkTheme = isSystemInDarkTheme()
            
            // تطبيق السمة
            FitTrackerTheme(darkTheme = isDarkTheme) {
                // تعديل ألوان النظام
                DisposableEffect(isDarkTheme) {
                    if (isDarkTheme) {
                        window.statusBarColor = android.graphics.Color.TRANSPARENT
                        window.navigationBarColor = android.graphics.Color.TRANSPARENT
                    } else {
                        window.statusBarColor = android.graphics.Color.TRANSPARENT
                        window.navigationBarColor = android.graphics.Color.TRANSPARENT
                    }
                    onDispose { }
                }

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    val mainViewModel: MainViewModel = hiltViewModel()
                    
                    FitTrackerNavigation(
                        navController = navController,
                        mainViewModel = mainViewModel
                    )
                }
            }
        }
    }

    /**
     * تهيئة التطبيق وإعداد البيانات الأولية
     */
    private suspend fun initializeApp() {
        // يمكن إضافة عمليات التهيئة هنا مثل:
        // - تحميل البيانات الأولية
        // - إعداد الإشعارات
        // - التحقق من الصلاحيات
        // - تهيئة قاعدة البيانات
    }
}