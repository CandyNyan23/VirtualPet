package com.example.tamagotchiapp.presentation.intent

import com.example.tamagotchiapp.domain.model.Food

sealed class PetIntent {
    object Feed : PetIntent()
    object Play : PetIntent()
    object Sleep : PetIntent()
    data class BuyFood(val food: Food) : PetIntent()
    data class SetName(val name: String) : PetIntent()
    object Interact : PetIntent()
}