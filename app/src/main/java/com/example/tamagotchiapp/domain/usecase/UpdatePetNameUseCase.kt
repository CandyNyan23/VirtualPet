package com.example.tamagotchiapp.domain.usecase

import com.example.tamagotchiapp.domain.repository.PetRepository

class UpdatePetNameUseCase(
    private val repository: PetRepository
) {
    suspend operator fun invoke(name: String) {
        val pet = repository.getPet()
        repository.savePet(pet.copy(name = name))
    }
}