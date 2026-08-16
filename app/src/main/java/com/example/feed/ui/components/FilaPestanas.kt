package com.example.feed.ui.components

import androidx.compose.foundation.clickable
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
    selectedTab: String,
    onTabSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Text(
            text = "Para ti",
            fontSize = 14.sp,
            fontWeight = if (selectedTab == "Para ti") {
                FontWeight.Bold
            } else {
                FontWeight.Normal
            },
            color = if (selectedTab == "Para ti") {
                Color(0xFF242424)
            } else {
                Color(0xFF777777)
            },
            modifier = Modifier.clickable {
                onTabSelected("Para ti")
            }
        )

        Text(
            text = "Siguiendo",
            fontSize = 14.sp,
            fontWeight = if (selectedTab == "Siguiendo") {
                FontWeight.Bold
            } else {
                FontWeight.Normal
            },
            color = if (selectedTab == "Siguiendo") {
                Color(0xFF242424)
            } else {
                Color(0xFF777777)
            },
            modifier = Modifier.clickable {
                onTabSelected("Siguiendo")
            }
        )

        Text(
            text = "Destacados",
            fontSize = 14.sp,
            fontWeight = if (selectedTab == "Destacados") {
                FontWeight.Bold
            } else {
                FontWeight.Normal
            },
            color = if (selectedTab == "Destacados") {
                Color(0xFF242424)
            } else {
                Color(0xFF777777)
            },
            modifier = Modifier.clickable {
                onTabSelected("Destacados")
            }
        )
    }
}