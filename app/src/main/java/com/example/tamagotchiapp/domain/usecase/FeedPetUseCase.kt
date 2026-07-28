package com.example.tamagotchiapp.domain.usecase

import com.example.tamagotchiapp.domain.repository.PetRepository
import com.example.tamagotchiapp.domain.utils.LevelingUtils

class FeedPetUseCase(
    private val repository: PetRepository
) {
    suspend operator fun invoke(): Int {
        val pet = repository.getPet()
        val feedAmount = 10
        
        val updatedHunger = pet.copy(
            hunger = (pet.hunger - feedAmount).coerceAtLeast(0),
            lastUpdated = System.currentTimeMillis()
        )
        
        val levelingResult = LevelingUtils.addExperience(updatedHunger, 10)

        repository.savePet(levelingResult.pet)

        return if (levelingResult.leveledUp) levelingResult.newLevel else 0
    }
}