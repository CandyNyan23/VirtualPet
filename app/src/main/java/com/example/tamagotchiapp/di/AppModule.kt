package com.example.tamagotchiapp.di

import android.app.Application
import androidx.room.Room
import com.example.tamagotchiapp.data.local.AppDatabase
import com.example.tamagotchiapp.data.repository.PetDao
import com.example.tamagotchiapp.data.repository.PetRepositoryImpl
import com.example.tamagotchiapp.domain.repository.PetRepository
import com.example.tamagotchiapp.domain.usecase.BuyFoodUseCase
import com.example.tamagotchiapp.domain.usecase.FeedPetUseCase
import com.example.tamagotchiapp.domain.usecase.GetPetUseCase
import com.example.tamagotchiapp.domain.usecase.InteractWithPetUseCase
import com.example.tamagotchiapp.domain.usecase.PlayWithPetUseCase
import com.example.tamagotchiapp.domain.usecase.SleepPetUseCase
import com.example.tamagotchiapp.domain.usecase.UpdatePetNameUseCase
import com.example.tamagotchiapp.domain.usecase.UpdatePetOverTimeUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(app: Application): AppDatabase {
        return Room.databaseBuilder(
            app,
            AppDatabase::class.java,
            "tamagotchi_db"
        ).build()
    }

    @Provides
    fun providePetDao(db: AppDatabase): PetDao = db.petDao()

    @Provides
    fun provideRepository(dao: PetDao): PetRepository {
        return PetRepositoryImpl(dao)
    }

    @Provides
    fun provideGetPetUseCase(repo: PetRepository) =
        GetPetUseCase(repo)

    @Provides
    fun provideFeedPetUseCase(repo: PetRepository) =
        FeedPetUseCase(repo)

    @Provides
    fun provideUpdatePetOverTimeUseCase() =
        UpdatePetOverTimeUseCase()

    @Provides
    fun provideSleepPetUseCase(repo: PetRepository) =
        SleepPetUseCase(repo)

    @Provides
    fun providePlayPetUseCase(repo: PetRepository) =
        PlayWithPetUseCase(repo)

    @Provides
    fun provideInteractWithPetUseCase(repo: PetRepository) =
        InteractWithPetUseCase(repo)

    @Provides
    fun provideUpdatePetNameUseCase(repo: PetRepository) =
        UpdatePetNameUseCase(repo)

    @Provides
    fun buyFoodUseCase(repo: PetRepository) =
        BuyFoodUseCase(repo)
}