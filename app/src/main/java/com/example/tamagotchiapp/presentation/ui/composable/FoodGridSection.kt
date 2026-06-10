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
import com.example.tamagotchiapp.domain.catalog.FoodCatalog
import com.example.tamagotchiapp.domain.model.Food
import com.example.tamagotchiapp.presentation.model.FoodItem

@Composable
fun FoodGridSection(
    items: List<FoodItem>,
    onFoodClick: (Food) -> Unit
) {

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.height(300.dp),
        contentPadding = PaddingValues(8.dp)
    ) {
        items(items) {item ->
            FoodItemCard(
                item = item,
                onClick = {
                    onFoodClick(item.food)
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FoodGridSectionPreview() {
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
    FoodGridSection(foodItems, onFoodClick = {})
}