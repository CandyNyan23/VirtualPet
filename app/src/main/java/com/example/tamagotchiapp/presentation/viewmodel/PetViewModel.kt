package com.example.tamagotchiapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tamagotchiapp.domain.repository.PetRepository
import com.example.tamagotchiapp.domain.usecase.BuyFoodUseCase
import com.example.tamagotchiapp.domain.usecase.FeedPetUseCase
import com.example.tamagotchiapp.domain.usecase.GetPetUseCase
import com.example.tamagotchiapp.domain.usecase.InteractWithPetUseCase
import com.example.tamagotchiapp.domain.usecase.PlayWithPetUseCase
import com.example.tamagotchiapp.domain.usecase.SleepPetUseCase
import com.example.tamagotchiapp.domain.usecase.UpdatePetNameUseCase
import com.example.tamagotchiapp.domain.usecase.UpdatePetOverTimeUseCase
import com.example.tamagotchiapp.domain.utils.PetMoodCalculator
import com.example.tamagotchiapp.presentation.intent.PetIntent
import com.example.tamagotchiapp.presentation.intent.PetState
import com.example.tamagotchiapp.presentation.model.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PetViewModel @Inject constructor(
    private val getPet: GetPetUseCase,
    private val feedPet: FeedPetUseCase,
    private val playPet: PlayWithPetUseCase,
    private val sleepPet: SleepPetUseCase,
    private val buyFoodUseCase: BuyFoodUseCase,
    private val updateOverTime: UpdatePetOverTimeUseCase,
    private val interactWithPet: InteractWithPetUseCase,
    private val updatePetName: UpdatePetNameUseCase,
    private val repository: PetRepository
): ViewModel() {
    private val _state = MutableStateFlow(PetState())
    val state: StateFlow<PetState> = _state

    private val _uiEvents = MutableSharedFlow<UiEvent>()

    val uiEvents = _uiEvents.asSharedFlow()

    init {
        loadPet()
        startPetTimer()
    }

    private fun startPetTimer() {
        viewModelScope.launch {
            while (isActive) {
                delay(60000) // Update every minute
                loadPet()
            }
        }
    }

    private fun loadPet() {
        viewModelScope.launch {
            var pet = getPet()

            val mood = PetMoodCalculator.calculateMood(
                hunger = pet.hunger,
                energy = pet.energy,
                happiness = pet.happiness
            )

            pet = updateOverTime(pet)
            repository.savePet(pet)

            _state.value = PetState(
                name = pet.name,
                hunger = pet.hunger,
                energy = pet.energy,
                happiness = pet.happiness,
                coins = pet.coins,
                level = pet.level,
                experience = pet.experience,
                maxExperience = pet.level * 100,
                mood = mood
            )
        }
    }

    fun processIntent(intent: PetIntent) {
        when (intent) {
            is PetIntent.Feed -> {
                viewModelScope.launch {
                    val newLevel = feedPet()
                    if (newLevel > 0) {
                        _uiEvents.emit(UiEvent.LevelUp(newLevel))
                    }
                    loadPet()
                }
            }

            is PetIntent.Play -> {
                viewModelScope.launch {
                    val newLevel = playPet()
                    if (newLevel > 0) {
                        _uiEvents.emit(UiEvent.LevelUp(newLevel))
                    }
                    loadPet()
                }
            }

            is PetIntent.Sleep -> {
                viewModelScope.launch {
                    sleepPet()
                    loadPet()
                }
            }

            is PetIntent.BuyFood -> {
                viewModelScope.launch {
                    val (success, newLevel) = buyFoodUseCase(intent.food)
                    if (success) {
                        if (newLevel > 0) {
                            _uiEvents.emit(UiEvent.LevelUp(newLevel))
                        }
                        loadPet()
                    } else {
                        _uiEvents.emit(UiEvent.ShowMessage("Not enough coins!"))
                    }
                }
            }

            is PetIntent.SetName -> {
                viewModelScope.launch {
                    updatePetName(intent.name)
                    loadPet()
                }
            }

            is PetIntent.Interact -> {
                viewModelScope.launch {
                    val newLevel = interactWithPet()
                    if (newLevel > 0) {
                        _uiEvents.emit(UiEvent.LevelUp(newLevel))
                    }
                    loadPet()
                }
            }
        }
    }
}