package com.example.tamagotchiapp.presentation.model

sealed class UiEvent {

    data class ShowMessage(
        val message: String
    ) : UiEvent()
}