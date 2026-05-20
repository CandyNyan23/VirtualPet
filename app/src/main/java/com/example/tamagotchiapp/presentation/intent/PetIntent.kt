package com.example.tamagotchiapp.presentation.intent

sealed class PetIntent {
    object Feed : PetIntent()
    object Play : PetIntent()
    object Sleep : PetIntent()
}