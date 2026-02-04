package com.schwangerschaft.tracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.schwangerschaft.tracker.ui.navigation.AppNavigation
import com.schwangerschaft.tracker.ui.theme.SchwangerschaftsTrackerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SchwangerschaftsTrackerTheme {
                AppNavigation()
            }
        }
    }
}
