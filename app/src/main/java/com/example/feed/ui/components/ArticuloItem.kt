package com.example.feed.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.feed.model.Articulo

@Composable
fun ArticuloItem(
    articulo: Articulo,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {

        // Columna que ocupa el espacio disponible
        Column(
            modifier = Modifier.weight(1f)
        ) {

            // ROW 1: avatar + autor
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF6C8EBF))
                )

                Text(
                    text = articulo.autor,
                    fontSize = 12.sp,
                    color = Color(0xFF444444)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = articulo.titulo,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF242424)
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = articulo.extracto,
                fontSize = 14.sp,
                color = Color(0xFF666666)
            )

            Spacer(modifier = Modifier.height(8.dp))

            // ROW 2: metadata
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${articulo.minutosLectura} min de lectura",
                    fontSize = 12.sp,
                    color = Color(0xFF777777)
                )

                Text(
                    text = " · ",
                    fontSize = 12.sp,
                    color = Color(0xFF777777)
                )

                Text(
                    text = articulo.fecha,
                    fontSize = 12.sp,
                    color = Color(0xFF777777)
                )
            }
        }

        Spacer(modifier = Modifier.width(16.dp))

        // Miniatura
        Box(
            modifier = Modifier
                .size(80.dp)
                .background(Color(0xFFD9C7B8))
        )
    }
}