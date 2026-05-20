package com.example.tamagotchiapp.domain.usecase

import com.example.tamagotchiapp.domain.repository.PetRepository

class FeedPetUseCase(
    private val repository: PetRepository
) {
    suspend operator fun invoke() {
        val pet = repository.getPet()
        val updated = pet.copy(
            hunger = (pet.hunger - 10).coerceAtLeast(0),
            lastUpdated = System.currentTimeMillis()
        )
        repository.savePet(updated)
    }
}