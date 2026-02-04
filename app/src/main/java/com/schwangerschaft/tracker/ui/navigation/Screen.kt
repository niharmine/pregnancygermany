package com.schwangerschaft.tracker.ui.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object WeeklyInfo : Screen("weekly_info")
    object WeekDetail : Screen("week_detail/{week}") {
        fun createRoute(week: Int) = "week_detail/$week"
    }
    object SymptomTracker : Screen("symptom_tracker")
    object WeightTracker : Screen("weight_tracker")
    object Appointments : Screen("appointments")
    object KickCounter : Screen("kick_counter")
    object ContractionTimer : Screen("contraction_timer")
    object Checklist : Screen("checklist")
    object ChecklistDetail : Screen("checklist_detail/{category}") {
        fun createRoute(category: String) = "checklist_detail/$category"
    }
    object Diary : Screen("diary")
    object BloodPressure : Screen("blood_pressure")
    object Settings : Screen("settings")
    object Setup : Screen("setup")
}
