package com.example.widget_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import com.example.widget_app.ui.screens.HomeScreen
import com.example.widget_app.ui.screens.SettingsScreen
import com.example.widget_app.ui.theme.BrutalistTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BrutalistTheme {
                var currentScreen by remember { mutableStateOf("home") }

                if (currentScreen == "home") {
                    HomeScreen(onSettingsClick = { currentScreen = "settings" })
                } else {
                    SettingsScreen(onBackClick = { currentScreen = "home" })
                }
            }
        }
    }
}