package com.example.tamagotchiapp.presentation.intent

import com.example.tamagotchiapp.domain.model.PetMood

data class PetState (
    val hunger: Int = 50,
    val energy: Int = 50,
    val happiness: Int = 50,
    val coins: Int = 0,
    val mood: PetMood = PetMood.NORMAL
)

