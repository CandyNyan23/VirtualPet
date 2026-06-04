package com.example.tamagotchiapp.domain.model

data class FoodItem(
    val name: String,
    val imageRes: Int,
    val price: Int,
    val hungerRestore: Int
)