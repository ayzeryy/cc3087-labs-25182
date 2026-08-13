package com.example.feed.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.feed.data.articles
import com.example.feed.model.Article
import com.example.feed.ui.components.ArticleItem
import com.example.feed.ui.components.BarraSuperior
import com.example.feed.ui.components.FilaPestanas
import com.example.feed.ui.components.Separador
import com.example.feed.ui.theme.FeedTheme

@Composable
fun FeedScreen(
    articleList: List<Article>,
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
            articleList.forEach { article ->
                ArticleItem(
                    article = article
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
            articleList = articles
        )
    }
}

