package com.example.tamagotchiapp.domain.usecase

import com.example.tamagotchiapp.domain.model.Food
import com.example.tamagotchiapp.domain.repository.PetRepository
import com.example.tamagotchiapp.domain.utils.LevelingUtils

class BuyFoodUseCase(
    private val repository: PetRepository
) {

    suspend operator fun invoke(
        food: Food
    ): Pair<Boolean, Int> {

        val pet = repository.getPet()

        if (pet.coins < food.price) {
            return false to 0
        }

        val updatedStats = pet.copy(

            coins = pet.coins - food.price,

            hunger = (
                    pet.hunger - food.hungerRestore
                    ).coerceAtLeast(0),

            lastUpdated = System.currentTimeMillis()
        )

        val levelingResult = LevelingUtils.addExperience(updatedStats, food.hungerRestore)

        repository.savePet(levelingResult.pet)
        
        return true to (if (levelingResult.leveledUp) levelingResult.newLevel else 0)
    }
}