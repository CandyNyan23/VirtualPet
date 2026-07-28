package com.example.tamagotchiapp.domain.utils

import com.example.tamagotchiapp.domain.model.Pet

object LevelingUtils {

    data class LevelingResult(
        val pet: Pet,
        val leveledUp: Boolean,
        val newLevel: Int
    )

    fun addExperience(pet: Pet, amount: Int): LevelingResult {
        var newXp = pet.experience + amount
        var newLevel = pet.level
        var xpToNextLevel = newLevel * 100
        var leveledUp = false

        while (newXp >= xpToNextLevel) {
            newXp -= xpToNextLevel
            newLevel++
            xpToNextLevel = newLevel * 100
            leveledUp = true
        }

        return LevelingResult(
            pet = pet.copy(
                level = newLevel,
                experience = newXp
            ),
            leveledUp = leveledUp,
            newLevel = newLevel
        )
    }
}