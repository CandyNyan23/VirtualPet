package com.example.tamagotchiapp.domain.model

data class Food(
    val id: Int,
    val name: String,
    val price: Int,
    val hungerRestore: Int
)