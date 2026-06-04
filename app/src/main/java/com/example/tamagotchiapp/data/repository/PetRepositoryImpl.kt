package com.example.tamagotchiapp.data.repository

import com.example.tamagotchiapp.domain.model.Pet
import com.example.tamagotchiapp.domain.repository.PetRepository

class PetRepositoryImpl(
    private val dao: PetDao
) : PetRepository {

    override suspend fun getPet(): Pet {
        return dao.getPet()?.toDomain()
            ?: Pet(50, 50, 50, 0, System.currentTimeMillis())
    }

    override suspend fun savePet(pet: Pet) {
        dao.insertPet(pet.toEntity())
    }
}