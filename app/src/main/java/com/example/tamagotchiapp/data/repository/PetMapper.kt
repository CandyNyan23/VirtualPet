package com.example.tamagotchiapp.data.repository

import com.example.tamagotchiapp.data.local.PetEntity
import com.example.tamagotchiapp.domain.model.Pet

fun PetEntity.toDomain() = Pet(
    name = name,
    hunger = hunger,
    energy = energy,
    happiness = happiness,
    coins = coins,
    level = level,
    experience = experience,
    lastUpdated = lastUpdated
)

fun Pet.toEntity() = PetEntity(
    name = name,
    hunger = hunger,
    energy = energy,
    happiness = happiness,
    coins = coins,
    level = level,
    experience = experience,
    lastUpdated = lastUpdated
)