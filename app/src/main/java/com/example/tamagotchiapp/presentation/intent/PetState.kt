package com.example.tamagotchiapp.presentation.intent

import com.example.tamagotchiapp.domain.model.PetMood

data class PetState (
    val name: String = "",
    val hunger: Int = 50,
    val energy: Int = 50,
    val happiness: Int = 50,
    val coins: Int = 0,
    val level: Int = 1,
    val experience: Int = 0,
    val maxExperience: Int = 100,
    val mood: PetMood = PetMood.NORMAL
)

