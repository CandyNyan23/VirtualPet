package com.example.tamagotchiapp.domain.catalog

import com.example.tamagotchiapp.domain.model.Food

object FoodCatalog {

    val foods = listOf(

        Food(
            id = 1,
            name = "Strawberry",
            price = 5,
            hungerRestore = 10
        ),

        Food(
            id = 2,
            name = "Cookie",
            price = 10,
            hungerRestore = 20
        ),

        Food(
            id = 3,
            name = "Carrot",
            price = 15,
            hungerRestore = 30
        ),

        Food(
            id = 4,
            name = "Pizza",
            price = 25,
            hungerRestore = 50
        )
    )
}