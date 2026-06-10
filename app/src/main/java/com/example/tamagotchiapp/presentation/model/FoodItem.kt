package com.example.tamagotchiapp.presentation.model

import com.example.tamagotchiapp.domain.model.Food

data class FoodItem(
    val food: Food,
    val imageRes: Int,
)