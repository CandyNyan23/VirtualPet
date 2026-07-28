package com.example.tamagotchiapp.domain.usecase

import com.example.tamagotchiapp.domain.repository.PetRepository
import com.example.tamagotchiapp.domain.utils.LevelingUtils

class InteractWithPetUseCase(
    private val repository: PetRepository
) {
    suspend operator fun invoke(): Int {
        val pet = repository.getPet()
        
        val updatedStats = pet.copy(
            happiness = (pet.happiness + 2).coerceAtMost(100),
            lastUpdated = System.currentTimeMillis()
        )
        
        val levelingResult = LevelingUtils.addExperience(updatedStats, 5)
        repository.savePet(levelingResult.pet)
        
        return if (levelingResult.leveledUp) levelingResult.newLevel else 0
    }
}