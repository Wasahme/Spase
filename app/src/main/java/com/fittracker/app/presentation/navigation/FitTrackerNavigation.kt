package com.fittracker.app.presentation.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.DirectionsRun
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.LocalDining
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.fittracker.app.R
import com.fittracker.app.presentation.screens.dashboard.DashboardScreen
import com.fittracker.app.presentation.screens.exercises.ExercisesScreen
import com.fittracker.app.presentation.screens.nutrition.NutritionScreen
import com.fittracker.app.presentation.screens.profile.ProfileScreen
import com.fittracker.app.presentation.screens.steps.StepsScreen
import com.fittracker.app.presentation.viewmodel.MainViewModel

@Composable
fun FitTrackerNavigation(
    navController: NavHostController = rememberNavController(),
    mainViewModel: MainViewModel
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    Scaffold(
        bottomBar = {
            NavigationBar {
                FitTrackerBottomNavItems.values().forEach { screen ->
                    NavigationBarItem(
                        icon = {
                            Icon(
                                imageVector = screen.icon,
                                contentDescription = stringResource(screen.titleResId)
                            )
                        },
                        label = {
                            Text(text = stringResource(screen.titleResId))
                        },
                        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                        onClick = {
                            navController.navigate(screen.route) {
                                // Pop up to the start destination of the graph to
                                // avoid building up a large stack of destinations
                                // on the back stack as users select items
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                // Avoid multiple copies of the same destination when
                                // reselecting the same item
                                launchSingleTop = true
                                // Restore state when reselecting a previously selected item
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = FitTrackerBottomNavItems.Dashboard.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(FitTrackerBottomNavItems.Dashboard.route) {
                DashboardScreen(
                    mainViewModel = mainViewModel
                )
            }
            
            composable(FitTrackerBottomNavItems.Steps.route) {
                StepsScreen(
                    mainViewModel = mainViewModel
                )
            }
            
            composable(FitTrackerBottomNavItems.Exercises.route) {
                ExercisesScreen(
                    mainViewModel = mainViewModel
                )
            }
            
            composable(FitTrackerBottomNavItems.Nutrition.route) {
                NutritionScreen(
                    mainViewModel = mainViewModel
                )
            }
            
            composable(FitTrackerBottomNavItems.Profile.route) {
                ProfileScreen(
                    mainViewModel = mainViewModel
                )
            }
        }
    }
}

/**
 * عناصر شريط التنقل السفلي
 */
enum class FitTrackerBottomNavItems(
    val route: String,
    val titleResId: Int,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
) {
    Dashboard(
        route = "dashboard",
        titleResId = R.string.nav_dashboard,
        icon = Icons.Default.Dashboard
    ),
    Steps(
        route = "steps",
        titleResId = R.string.nav_steps,
        icon = Icons.Default.DirectionsRun
    ),
    Exercises(
        route = "exercises",
        titleResId = R.string.nav_exercises,
        icon = Icons.Default.FitnessCenter
    ),
    Nutrition(
        route = "nutrition",
        titleResId = R.string.nav_nutrition,
        icon = Icons.Default.LocalDining
    ),
    Profile(
        route = "profile",
        titleResId = R.string.nav_profile,
        icon = Icons.Default.Person
    )
}