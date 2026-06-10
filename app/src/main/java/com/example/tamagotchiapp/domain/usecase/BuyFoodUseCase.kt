package com.example.tamagotchiapp.domain.usecase

import com.example.tamagotchiapp.domain.model.Food
import com.example.tamagotchiapp.domain.repository.PetRepository

class BuyFoodUseCase(
    private val repository: PetRepository
) {

    suspend operator fun invoke(
        food: Food
    ): Boolean {

        val pet = repository.getPet()

        if (pet.coins < food.price) {
            return false
        }

        val updated = pet.copy(

            coins = pet.coins - food.price,

            hunger = (
                    pet.hunger - food.hungerRestore
                    ).coerceAtLeast(0),

            lastUpdated = System.currentTimeMillis()
        )

        repository.savePet(updated)
        return true
    }
}