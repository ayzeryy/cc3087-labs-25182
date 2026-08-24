package com.example.feed.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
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
    var applauseCount by rememberSaveable {
        mutableStateOf(0)
    }

    var selectedTab by rememberSaveable {
        mutableStateOf("Para ti")
    }

    var searchQuery by rememberSaveable {
        mutableStateOf("")
    }

    var showShortReadsOnly by rememberSaveable {
        mutableStateOf(false)
    }

    val visibleArticles = articleList.filter { article ->
        val matchesTab = when (selectedTab) {
            "Siguiendo" -> article.isAuthorFollowed
            "Destacados" -> article.isFeatured
            else -> true
        }

        val matchesSearch =
            article.title.contains(
                searchQuery,
                ignoreCase = true
            ) ||
                    article.author.contains(
                        searchQuery,
                        ignoreCase = true
                    )

        val matchesShortReads =
            !showShortReadsOnly ||
                    article.readingMinutes <= 5

        matchesTab &&
                matchesSearch &&
                matchesShortReads
    }

    FeedContent(
        visibleArticles = visibleArticles,
        searchQuery = searchQuery,
        onSearchQueryChange = {
            searchQuery = it
        },
        showShortReadsOnly = showShortReadsOnly,
        onShortReadsOnlyChange = {
            showShortReadsOnly = it
        },
        selectedTab = selectedTab,
        onTabSelected = {
            selectedTab = it
        },
        applauseCount = applauseCount,
        onApplaud = {
            applauseCount++
        },
        modifier = modifier
    )
}

@Composable
fun FeedContent(
    visibleArticles: List<Article>,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    showShortReadsOnly: Boolean,
    onShortReadsOnlyChange: (Boolean) -> Unit,
    selectedTab: String,
    onTabSelected: (String) -> Unit,
    applauseCount: Int,
    onApplaud: () -> Unit,
    modifier: Modifier = Modifier
) {
    val resultCount = visibleArticles.size

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        BarraSuperior(
            nombrePublicacion = "Código Diario"
        )

        FilaPestanas(
            selectedTab = selectedTab,
            onTabSelected = onTabSelected,
            modifier = Modifier.padding(vertical = 16.dp)
        )

        Separador()

        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchQueryChange,
            label = {
                Text("Buscar por título o autor")
            },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Switch(
                    checked = showShortReadsOnly,
                    onCheckedChange = onShortReadsOnlyChange
                )

                Text(
                    text = "Solo lecturas cortas",
                    modifier = Modifier.padding(start = 8.dp)
                )
            }

            Text(
                text = if (resultCount == 1) {
                    "1 resultado"
                } else {
                    "$resultCount resultados"
                }
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            TextButton(
                onClick = onApplaud
            ) {
                Text(
                    text = "Aplaudir · $applauseCount"
                )
            }
        }

        Separador()

        if (visibleArticles.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 40.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "No se encontraron artículos"
                )

                Text(
                    text = "Cambia la pestaña, la búsqueda o el filtro.",
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        } else {
            Column(
                modifier = Modifier.padding(vertical = 20.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                visibleArticles.forEach { article ->
                    ArticleItem(
                        article = article
                    )
                }
            }
        }
    }
}

@Preview(
    showBackground = true,
    name = "Feed con resultados"
)
@Composable
fun FeedContentWithResultsPreview() {
    FeedTheme {
        FeedContent(
            visibleArticles = articles,
            searchQuery = "app",
            onSearchQueryChange = {},
            showShortReadsOnly = false,
            onShortReadsOnlyChange = {},
            selectedTab = "Para ti",
            onTabSelected = {},
            applauseCount = 3,
            onApplaud = {}
        )
    }
}

@Preview(
    showBackground = true,
    name = "Feed sin resultados"
)
@Composable
fun FeedContentEmptyPreview() {
    FeedTheme {
        FeedContent(
            visibleArticles = emptyList(),
            searchQuery = "sin coincidencia",
            onSearchQueryChange = {},
            showShortReadsOnly = true,
            onShortReadsOnlyChange = {},
            selectedTab = "Destacados",
            onTabSelected = {},
            applauseCount = 3,
            onApplaud = {}
        )
    }
}