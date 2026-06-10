package com.example.tamagotchiapp.presentation.ui.composable

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tamagotchiapp.R
import com.example.tamagotchiapp.domain.model.Food
import com.example.tamagotchiapp.presentation.model.FoodItem

@Composable
fun FoodItemCard(
    item: FoodItem,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .size(120.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFF4E8)
        ),
        onClick = onClick
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(item.imageRes),
                contentDescription = null,
                modifier = Modifier.size(56.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = item.food.name,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF5A4A42)
            )
            Spacer(modifier = Modifier.size(3.dp))
            Text(
                text = "🪙 ${item.food.price}",
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FoodItemCardPreview() {

    FoodItemCard(
        item = FoodItem(
            food = Food(
                id = 1,
                name = "Banana",
                price = 25,
                hungerRestore = 4
            ),
            imageRes = R.drawable.ic_coin
        ),
        onClick = {}
    )
}