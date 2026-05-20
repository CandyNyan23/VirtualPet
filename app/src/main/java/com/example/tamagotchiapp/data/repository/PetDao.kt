package com.example.tamagotchiapp.data.repository

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.tamagotchiapp.data.local.PetEntity

@Dao
interface PetDao {

    @Query("SELECT * FROM pet WHERE id = 0")

    suspend fun getPet(): PetEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPet(pet: PetEntity)
}