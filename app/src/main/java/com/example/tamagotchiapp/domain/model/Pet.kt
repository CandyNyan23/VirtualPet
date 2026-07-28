package com.example.tamagotchiapp.domain.model

data class Pet(
    val name: String = "",
    val hunger: Int,
    val energy: Int,
    val happiness: Int,
    val coins: Int,
    val level: Int = 1,
    val experience: Int = 0,
    val lastUpdated: Long
)