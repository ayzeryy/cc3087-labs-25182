package com.example.feed.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun FilaPestanas(
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(24.dp)
    ) {

        Text(
            text = "Para ti",
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF242424)
        )

        Text(
            text = "Siguiendo",
            fontSize = 14.sp,
            color = Color(0xFF777777)
        )

        Text(
            text = "Destacados",
            fontSize = 14.sp,
            color = Color(0xFF777777)
        )
    }
}