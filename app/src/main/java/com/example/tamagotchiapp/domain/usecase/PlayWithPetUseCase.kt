package com.example.tamagotchiapp.domain.usecase

import com.example.tamagotchiapp.domain.repository.PetRepository

class PlayWithPetUseCase(
    private val repository: PetRepository
) {
    suspend operator fun invoke() {
        val pet = repository.getPet()

        val updated = pet.copy(
            happiness = (pet.happiness + 15).coerceAtMost(100),
            energy = (pet.energy - 10).coerceAtLeast(0),
            hunger = (pet.hunger + 5).coerceAtMost(100),
            coins = pet.coins + 5,
            lastUpdated = System.currentTimeMillis()
        )

        repository.savePet(updated)
    }
}