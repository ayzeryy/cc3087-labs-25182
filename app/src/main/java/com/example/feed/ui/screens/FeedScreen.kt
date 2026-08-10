package com.example.feed.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.feed.data.articulos
import com.example.feed.model.Articulo
import com.example.feed.ui.components.ArticuloItem
import com.example.feed.ui.components.BarraSuperior
import com.example.feed.ui.components.FilaPestanas
import com.example.feed.ui.components.Separador
import com.example.feed.ui.theme.FeedTheme

@Composable
fun FeedScreen(
    listaArticulos: List<Articulo>,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {

        BarraSuperior(
            nombrePublicacion = "Código Diario"
        )

        FilaPestanas(
            modifier = Modifier.padding(vertical = 16.dp)
        )

        Separador()

        Column(
            modifier = Modifier.padding(vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            listaArticulos.forEach { articulo ->

                ArticuloItem(
                    articulo = articulo
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FeedScreenPreview() {
    FeedTheme {
        FeedScreen(
            listaArticulos = articulos
        )
    }
}