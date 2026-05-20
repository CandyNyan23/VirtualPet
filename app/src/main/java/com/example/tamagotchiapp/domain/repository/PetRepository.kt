package com.example.tamagotchiapp.domain.repository

import com.example.tamagotchiapp.domain.model.Pet

interface PetRepository {
    suspend fun getPet(): Pet
    suspend fun savePet(pet: Pet)
}