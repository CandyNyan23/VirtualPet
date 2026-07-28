package com.example.tamagotchiapp.domain.usecase

import com.example.tamagotchiapp.domain.repository.PetRepository
import com.example.tamagotchiapp.domain.utils.LevelingUtils

class PlayWithPetUseCase(
    private val repository: PetRepository
) {
    suspend operator fun invoke(): Int {
        val pet = repository.getPet()

        val updatedStats = pet.copy(
            happiness = (pet.happiness + 15).coerceAtMost(100),
            energy = (pet.energy - 10).coerceAtLeast(0),
            hunger = (pet.hunger + 5).coerceAtMost(100),
            coins = pet.coins + 5,
            lastUpdated = System.currentTimeMillis()
        )

        val levelingResult = LevelingUtils.addExperience(updatedStats, 20)

        repository.savePet(levelingResult.pet)

        return if (levelingResult.leveledUp) levelingResult.newLevel else 0
    }
}