package com.example.tamagotchiapp.data.local

import androidx.room.Database
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.RoomDatabase
import com.example.tamagotchiapp.data.repository.PetDao

@Database(entities = [PetEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun petDao(): PetDao
}

@Entity(tableName = "pet")
data class PetEntity(
    @PrimaryKey val id: Int = 0,
    val name: String,
    val hunger: Int,
    val energy: Int,
    val happiness: Int,
    val coins: Int,
    val level: Int,
    val experience: Int,
    val lastUpdated: Long
)