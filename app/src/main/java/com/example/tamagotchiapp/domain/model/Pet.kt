package com.example.tamagotchiapp.domain.model

data class Pet(
    val hunger: Int,
    val energy: Int,
    val happiness: Int,
    val lastUpdated: Long
)