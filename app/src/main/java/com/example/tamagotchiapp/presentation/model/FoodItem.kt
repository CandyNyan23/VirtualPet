package com.example.tamagotchiapp.presentation.model

import androidx.compose.ui.graphics.Color
import com.example.tamagotchiapp.domain.model.Food

data class FoodItem(
    val food: Food,
    val imageRes: Int,
    val backgroundColor: Color = Color(0xFFFFF4E8)
)