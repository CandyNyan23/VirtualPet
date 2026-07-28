package com.example.tamagotchiapp.presentation.ui.composable

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tamagotchiapp.R

@Composable
fun PetSection(
    petName: String,
    imageRes: Int,
    message: String,
    onPetClick: () -> Unit = {}
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {

        Text(
            text = if (petName.isEmpty()) "Unnamed Pet" else petName,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF3A2E2E)
        )

        val infiniteTransition = rememberInfiniteTransition(label = "")

        val offsetY by infiniteTransition.animateFloat(
            initialValue = 0f,
            targetValue = 10f,
            animationSpec = infiniteRepeatable(
                animation = tween(1500),
                repeatMode = RepeatMode.Reverse
            ),
            label = ""
        )

        AnimatedContent(
            targetState = imageRes,
            transitionSpec = {
                scaleIn() + fadeIn() togetherWith
                scaleOut() + fadeOut()
            },
            label = "pet_image"
        ) { image ->
            Image(
                painter = painterResource(image),
                contentDescription = null,
                modifier = Modifier
                    .size(300.dp)
                    .offset(y = offsetY.dp)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = onPetClick
                    )
            )
        }

//        Image(
//            painter = painterResource(imageRes),
//            contentDescription = null,
//            modifier = Modifier
//                .size(300.dp)
//                .offset(y = offsetY.dp)
//        )

        Text(
            text = message,
            fontSize = 16.sp,
            textAlign = TextAlign.Center
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PetSectionPreview() {
    PetSection(
        "Hammy",
        R.drawable.pet,
        message = "I'm happy!"
    )
}