package com.example.tamagotchiapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tamagotchiapp.domain.repository.PetRepository
import com.example.tamagotchiapp.domain.usecase.BuyFoodUseCase
import com.example.tamagotchiapp.domain.usecase.FeedPetUseCase
import com.example.tamagotchiapp.domain.usecase.GetPetUseCase
import com.example.tamagotchiapp.domain.usecase.PlayWithPetUseCase
import com.example.tamagotchiapp.domain.usecase.SleepPetUseCase
import com.example.tamagotchiapp.domain.usecase.UpdatePetOverTimeUseCase
import com.example.tamagotchiapp.domain.utils.PetMoodCalculator
import com.example.tamagotchiapp.presentation.intent.PetIntent
import com.example.tamagotchiapp.presentation.intent.PetState
import com.example.tamagotchiapp.presentation.model.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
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
    private val repository: PetRepository
): ViewModel() {
    private val _state = MutableStateFlow(PetState())
    val state: StateFlow<PetState> = _state

    private val _uiEvents = MutableSharedFlow<UiEvent>()

    val uiEvents = _uiEvents.asSharedFlow()

    init {
        loadPet()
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
                hunger = pet.hunger,
                energy = pet.energy,
                happiness = pet.happiness,
                coins = pet.coins,
                mood = mood
            )
        }
    }

    fun processIntent(intent: PetIntent) {
        when (intent) {
            is PetIntent.Feed -> {
                viewModelScope.launch {
                    feedPet()
                    loadPet()
                }
            }

            is PetIntent.Play -> {
                viewModelScope.launch {
                    playPet()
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
                    val success = buyFoodUseCase(intent.food)
                    if (success) {
                        loadPet()
                    } else {
                        _uiEvents.emit(UiEvent.ShowMessage("Not enough coins!"))
                    }
                }
            }
        }
    }
}