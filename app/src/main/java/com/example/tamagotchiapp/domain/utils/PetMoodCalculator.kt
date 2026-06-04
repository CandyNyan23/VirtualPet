package com.example.tamagotchiapp.domain.utils

import com.example.tamagotchiapp.domain.model.PetMood

object PetMoodCalculator {

    fun calculateMood(
        hunger: Int,
        energy: Int,
        happiness: Int
    ): PetMood {

        return when {

            hunger >= 80 -> PetMood.HUNGRY

            energy <= 20 -> PetMood.SLEEPY

            happiness <= 20 -> PetMood.SAD

            happiness >= 80 -> PetMood.HAPPY

            else -> PetMood.NORMAL
        }
    }
}