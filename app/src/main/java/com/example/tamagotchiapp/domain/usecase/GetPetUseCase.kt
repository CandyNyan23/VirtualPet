package com.example.tamagotchiapp.domain.usecase

import com.example.tamagotchiapp.domain.repository.PetRepository

class GetPetUseCase(private val repository: PetRepository) {
    suspend operator fun invoke() = repository.getPet()
}