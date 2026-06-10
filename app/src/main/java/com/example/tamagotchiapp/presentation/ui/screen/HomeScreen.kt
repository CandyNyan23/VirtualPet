package com.example.tamagotchiapp.presentation.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.tamagotchiapp.R
import com.example.tamagotchiapp.domain.catalog.FoodCatalog
import com.example.tamagotchiapp.domain.model.PetMood
import com.example.tamagotchiapp.presentation.intent.PetIntent
import com.example.tamagotchiapp.presentation.intent.PetState
import com.example.tamagotchiapp.presentation.model.FoodItem
import com.example.tamagotchiapp.presentation.model.UiEvent
import com.example.tamagotchiapp.presentation.ui.composable.ButtonsSection
import com.example.tamagotchiapp.presentation.ui.composable.FoodGridSection
import com.example.tamagotchiapp.presentation.ui.composable.PetSection
import com.example.tamagotchiapp.presentation.ui.composable.StatBar
import com.example.tamagotchiapp.presentation.viewmodel.PetViewModel

@Composable
fun HomeScreen(viewModel: PetViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsState()
    val snackbarHostState = remember {
        SnackbarHostState()
    }
    LaunchedEffect(Unit) {

        viewModel.uiEvents.collect { event ->

            when(event) {

                is UiEvent.ShowMessage -> {
                    snackbarHostState.showSnackbar(
                        event.message
                    )
                }
            }
        }
    }
    HomeScreenContent(
        state = state,
        snackbarHostState = snackbarHostState,
        onIntent = { viewModel.processIntent(it) }
    )
}

@Composable
fun HomeScreenContent(
    state: PetState,
    snackbarHostState: SnackbarHostState,
    onIntent: (PetIntent) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFFFF8F2),
                        Color(0xFFFFF0F6)
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // ... existing StatBar rows ...
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    StatBar(iconRes = R.drawable.ic_hunger, value = state.hunger, color = Color.Red)
                    StatBar(iconRes = R.drawable.ic_energy, value = state.energy, color = Color.Yellow)
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    StatBar(iconRes = R.drawable.ic_happy, value = state.happiness, color = Color.Green)
                    StatBar(iconRes = R.drawable.ic_coin, value = state.coins, color = Color.LightGray)
                }
            }

            //Pet
            val petImage = when(state.mood) {

                PetMood.HAPPY ->
                    R.drawable.pet

                PetMood.HUNGRY ->
                    R.drawable.pet

                PetMood.SLEEPY ->
                    R.drawable.pet

                PetMood.SAD ->
                    R.drawable.pet

                PetMood.NORMAL ->
                    R.drawable.pet
            }

            val petMessage = when(state.mood) {

                PetMood.HAPPY ->
                    stringResource(R.string.pet_mood_happy)

                PetMood.HUNGRY ->
                    stringResource(R.string.pet_mood_hungry)

                PetMood.SLEEPY ->
                    stringResource(R.string.pet_mood_sleepy)

                PetMood.SAD ->
                    stringResource(R.string.pet_mood_sad)

                PetMood.NORMAL ->
                    stringResource(R.string.pet_mood_normal)
            }

            PetSection(
                petName = "Hammy",
                imageRes = petImage,
                message = petMessage
            )

            // Buttons
            ButtonsSection(

                onFeedClick = {
                    onIntent(PetIntent.Feed)
                },

                onPlayClick = {
                    onIntent(PetIntent.Play)
                },

                onSleepClick = {
                    onIntent(PetIntent.Sleep)
                }
            )

            val foodItems = FoodCatalog.foods.map { food ->

                FoodItem(
                    food = food,
                    imageRes = when (food.id) {

                        1 -> R.drawable.ic_coin

                        2 -> R.drawable.ic_coin

                        3 -> R.drawable.ic_coin

                        4 -> R.drawable.ic_coin

                        else -> R.drawable.ic_coin
                    }
                )
            }

            FoodGridSection(
                items = foodItems,
                onFoodClick = { food ->
                    onIntent(PetIntent.BuyFood(food))
                }
            )
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    HomeScreenContent(
        state = PetState(
            hunger = 30,
            energy = 70,
            happiness = 80
        ),
        snackbarHostState = SnackbarHostState(),
        onIntent = {}
    )
}