package com.example.tamagotchiapp.domain.model

data class Pet(
    val hunger: Int,
    val energy: Int,
    val happiness: Int,
    val coins: Int,
    val lastUpdated: Long
)