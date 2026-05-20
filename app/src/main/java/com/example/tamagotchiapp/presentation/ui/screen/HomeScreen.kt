package com.example.tamagotchiapp.presentation.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.tamagotchiapp.R
import com.example.tamagotchiapp.presentation.intent.PetIntent
import com.example.tamagotchiapp.presentation.intent.PetState
import com.example.tamagotchiapp.presentation.ui.composable.PetSection
import com.example.tamagotchiapp.presentation.ui.composable.StatBar
import com.example.tamagotchiapp.presentation.viewmodel.PetViewModel

@Composable
fun HomeScreen(viewModel: PetViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsState()
    HomeScreenContent(
        state = state,
        onIntent = { viewModel.processIntent(it) }
    )
}

@Composable
fun HomeScreenContent(
    state: PetState,
    onIntent: (PetIntent) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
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
                StatBar(iconRes = R.drawable.ic_coin, value = 545, color = Color.LightGray)
            }
        }

        //Pet
        PetSection(
            petName = "Hammy",
            imageRes = R.drawable.pet
        )

        // Buttons (Bottom)
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(onClick = { onIntent(PetIntent.Feed) }) {
                Text("Feed \uD83C\uDF54")
            }

            Button(onClick = { onIntent(PetIntent.Play) }) {
                Text("Play 🎮")
            }

            Button(onClick = { onIntent(PetIntent.Sleep) }) {
                Text("Sleep 😴")
            }
        }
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
        onIntent = {}
    )
}