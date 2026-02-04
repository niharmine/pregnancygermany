package com.schwangerschaft.tracker.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.schwangerschaft.tracker.ui.screens.*
import com.schwangerschaft.tracker.viewmodel.*

data class BottomNavItem(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation(
    mainViewModel: MainViewModel = viewModel(),
    weightViewModel: WeightViewModel = viewModel(),
    symptomViewModel: SymptomViewModel = viewModel(),
    appointmentViewModel: AppointmentViewModel = viewModel(),
    kickCounterViewModel: KickCounterViewModel = viewModel(),
    contractionViewModel: ContractionViewModel = viewModel(),
    checklistViewModel: ChecklistViewModel = viewModel(),
    diaryViewModel: DiaryViewModel = viewModel(),
    bloodPressureViewModel: BloodPressureViewModel = viewModel()
) {
    val navController = rememberNavController()
    val uiState by mainViewModel.uiState.collectAsState()

    val bottomNavItems = listOf(
        BottomNavItem(Screen.Home.route, "Start", Icons.Filled.Home, Icons.Outlined.Home),
        BottomNavItem(Screen.WeeklyInfo.route, "Baby", Icons.Filled.ChildCare, Icons.Outlined.ChildCare),
        BottomNavItem(Screen.Appointments.route, "Termine", Icons.Filled.CalendarMonth, Icons.Outlined.CalendarMonth),
        BottomNavItem(Screen.Checklist.route, "Listen", Icons.Filled.Checklist, Icons.Outlined.Checklist),
        BottomNavItem(Screen.Settings.route, "Mehr", Icons.Filled.MoreHoriz, Icons.Outlined.MoreHoriz)
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val showBottomBar = currentDestination?.route in bottomNavItems.map { it.route }
            || currentDestination?.route in listOf(
        Screen.SymptomTracker.route, Screen.WeightTracker.route,
        Screen.KickCounter.route, Screen.ContractionTimer.route,
        Screen.Diary.route, Screen.BloodPressure.route
    )

    val startDestination = if (uiState.isSetupComplete) Screen.Home.route else Screen.Setup.route

    Scaffold(
        bottomBar = {
            if (showBottomBar && uiState.isSetupComplete) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.primary
                ) {
                    bottomNavItems.forEach { item ->
                        val selected = currentDestination?.hierarchy?.any { it.route == item.route } == true
                        NavigationBarItem(
                            icon = {
                                Icon(
                                    if (selected) item.selectedIcon else item.unselectedIcon,
                                    contentDescription = item.label
                                )
                            },
                            label = { Text(item.label, style = MaterialTheme.typography.labelSmall) },
                            selected = selected,
                            onClick = {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = MaterialTheme.colorScheme.primary,
                                selectedTextColor = MaterialTheme.colorScheme.primary,
                                indicatorColor = MaterialTheme.colorScheme.primaryContainer
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = startDestination,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Setup.route) {
                SetupScreen(
                    onSetupComplete = { dueDate ->
                        mainViewModel.setDueDate(dueDate)
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Setup.route) { inclusive = true }
                        }
                    }
                )
            }

            composable(Screen.Home.route) {
                HomeScreen(
                    uiState = uiState,
                    onNavigateToWeekInfo = { navController.navigate(Screen.WeeklyInfo.route) },
                    onNavigateToSymptoms = { navController.navigate(Screen.SymptomTracker.route) },
                    onNavigateToWeight = { navController.navigate(Screen.WeightTracker.route) },
                    onNavigateToKickCounter = { navController.navigate(Screen.KickCounter.route) },
                    onNavigateToContractions = { navController.navigate(Screen.ContractionTimer.route) },
                    onNavigateToAppointments = { navController.navigate(Screen.Appointments.route) },
                    onNavigateToDiary = { navController.navigate(Screen.Diary.route) },
                    onNavigateToBloodPressure = { navController.navigate(Screen.BloodPressure.route) },
                    onNavigateToChecklist = { navController.navigate(Screen.Checklist.route) }
                )
            }

            composable(Screen.WeeklyInfo.route) {
                WeeklyInfoScreen(
                    currentWeek = uiState.currentWeek,
                    onWeekSelected = { week ->
                        navController.navigate(Screen.WeekDetail.createRoute(week))
                    }
                )
            }

            composable(
                Screen.WeekDetail.route,
                arguments = listOf(navArgument("week") { type = NavType.IntType })
            ) { backStackEntry ->
                val week = backStackEntry.arguments?.getInt("week") ?: 1
                WeekDetailScreen(
                    week = week,
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.SymptomTracker.route) {
                SymptomTrackerScreen(
                    viewModel = symptomViewModel,
                    currentWeek = uiState.currentWeek,
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.WeightTracker.route) {
                WeightTrackerScreen(
                    viewModel = weightViewModel,
                    currentWeek = uiState.currentWeek,
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.Appointments.route) {
                AppointmentScreen(
                    viewModel = appointmentViewModel,
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.KickCounter.route) {
                KickCounterScreen(
                    viewModel = kickCounterViewModel,
                    currentWeek = uiState.currentWeek,
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.ContractionTimer.route) {
                ContractionTimerScreen(
                    viewModel = contractionViewModel,
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.Checklist.route) {
                ChecklistScreen(
                    viewModel = checklistViewModel,
                    onCategorySelected = { category ->
                        navController.navigate(Screen.ChecklistDetail.createRoute(category))
                    }
                )
            }

            composable(
                Screen.ChecklistDetail.route,
                arguments = listOf(navArgument("category") { type = NavType.StringType })
            ) { backStackEntry ->
                val category = backStackEntry.arguments?.getString("category") ?: ""
                ChecklistDetailScreen(
                    viewModel = checklistViewModel,
                    category = category,
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.Diary.route) {
                DiaryScreen(
                    viewModel = diaryViewModel,
                    currentWeek = uiState.currentWeek,
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.BloodPressure.route) {
                BloodPressureScreen(
                    viewModel = bloodPressureViewModel,
                    currentWeek = uiState.currentWeek,
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.Settings.route) {
                SettingsScreen(
                    mainViewModel = mainViewModel,
                    onNavigateToSymptoms = { navController.navigate(Screen.SymptomTracker.route) },
                    onNavigateToWeight = { navController.navigate(Screen.WeightTracker.route) },
                    onNavigateToKickCounter = { navController.navigate(Screen.KickCounter.route) },
                    onNavigateToContractions = { navController.navigate(Screen.ContractionTimer.route) },
                    onNavigateToDiary = { navController.navigate(Screen.Diary.route) },
                    onNavigateToBloodPressure = { navController.navigate(Screen.BloodPressure.route) }
                )
            }
        }
    }
}
