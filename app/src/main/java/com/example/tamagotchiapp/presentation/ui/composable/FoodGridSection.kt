package com.example.tamagotchiapp.presentation.ui.composable

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tamagotchiapp.R
import com.example.tamagotchiapp.domain.model.FoodItem

@Composable
fun FoodGridSection() {

    val foodItems = listOf(
        FoodItem(
            "Cookie", R.drawable.ic_coin,
            price = 5,
            hungerRestore = 10
        ),
        FoodItem(
            "Pizza", R.drawable.ic_coin,
            price = 10,
            hungerRestore = 15
        ),
        FoodItem(
            "Strawberry", R.drawable.ic_coin,
            price = 10,
            hungerRestore = 15
        ),
        FoodItem(
            "Carrot", R.drawable.ic_coin,
            price = 15,
            hungerRestore = 15
        )
    )

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.height(300.dp),
        contentPadding = PaddingValues(8.dp)
    ) {
        items(foodItems) {item ->
            FoodItemCard(
                item = item,
                onClick = {}
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FoodGridSectionPreview() {
    FoodGridSection()
}