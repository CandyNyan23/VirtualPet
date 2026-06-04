package com.example.tamagotchiapp.presentation.ui.composable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.tamagotchiapp.R

@Composable
fun ButtonsSection(
    onFeedClick: () -> Unit,
    onPlayClick: () -> Unit,
    onSleepClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        BaseButton(
            text = "Feed",
            imageRes = R.drawable.ic_hunger,
            backgroundColor = Color(0xFFFFB347),
            onClick = onFeedClick
        )

        BaseButton(
            text = "Play",
            imageRes = R.drawable.ic_coin,
            backgroundColor = Color(0xFF77DD77),
            onClick = onPlayClick
        )

        BaseButton(
            text = "Sleep",
            imageRes = R.drawable.ic_energy,
            backgroundColor = Color(0xFF89CFF0),
            onClick = onSleepClick
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ButtonsSectionPreview() {
    ButtonsSection(
        onFeedClick = {},
        onPlayClick = {},
        onSleepClick = {}
    )
}