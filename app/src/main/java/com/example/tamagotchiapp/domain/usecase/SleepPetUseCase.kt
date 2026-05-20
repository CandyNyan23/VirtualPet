package com.example.tamagotchiapp.domain.usecase

import com.example.tamagotchiapp.domain.repository.PetRepository

class SleepPetUseCase(
    private val repository: PetRepository
) {
    suspend operator fun invoke() {
        val pet = repository.getPet()

        val updated = pet.copy(
            energy = (pet.energy + 20).coerceAtMost(100),
            happiness = (pet.happiness - 5).coerceAtLeast(0),
            lastUpdated = System.currentTimeMillis()
        )

        repository.savePet(updated)
    }
}