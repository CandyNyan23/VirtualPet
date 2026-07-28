package com.example.tamagotchiapp.data.repository

import com.example.tamagotchiapp.domain.model.Pet
import com.example.tamagotchiapp.domain.repository.PetRepository

class PetRepositoryImpl(
    private val dao: PetDao
) : PetRepository {

    override suspend fun getPet(): Pet {
        return dao.getPet()?.toDomain()
            ?: Pet(
                name = "",
                hunger = 50,
                energy = 50,
                happiness = 50,
                coins = 0,
                level = 1,
                experience = 0,
                lastUpdated = System.currentTimeMillis()
            )
    }

    override suspend fun savePet(pet: Pet) {
        dao.insertPet(pet.toEntity())
    }
}