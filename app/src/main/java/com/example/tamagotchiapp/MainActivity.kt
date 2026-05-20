package com.example.tamagotchiapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.tamagotchiapp.presentation.ui.screen.HomeScreen
import com.example.tamagotchiapp.presentation.ui.theme.TamagotchiAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TamagotchiAppTheme {
                HomeScreen()
            }
        }
    }
}