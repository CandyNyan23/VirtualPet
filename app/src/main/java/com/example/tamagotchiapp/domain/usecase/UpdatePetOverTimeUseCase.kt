package com.example.tamagotchiapp.domain.usecase

import com.example.tamagotchiapp.domain.model.Pet

class UpdatePetOverTimeUseCase {

    operator fun invoke(pet: Pet): Pet {

        val currentTime = System.currentTimeMillis()
        val elapsedMillis = currentTime - pet.lastUpdated

        val minutesPassed = elapsedMillis / (1000 * 60)

        val hungerIncrease = (minutesPassed * 2).toInt()
        val energyDecrease = (minutesPassed * 1).toInt()
        val happinessDecrease = (minutesPassed * 1).toInt()

        return pet.copy(
            hunger = (pet.hunger + hungerIncrease).coerceAtMost(100),
            energy = (pet.energy - energyDecrease).coerceAtLeast(0),
            happiness = (pet.happiness - happinessDecrease).coerceAtLeast(0),
            lastUpdated = currentTime
        )
    }
}