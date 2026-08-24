package com.example.feed.data

import com.example.feed.model.Article

val articles: List<Article> = listOf(
    Article(
        author = "Valeria Soto",
        title = "Por qué una app sencilla puede sentirse lenta",
        excerpt = "Pequeñas decisiones de desarrollo que terminan afectando la experiencia del usuario.",
        readingMinutes = 5,
        date = "12 dic",
        isAuthorFollowed = true,
        isFeatured = false
    ),
    Article(
        author = "Mateo Castillo",
        title = "Kotlin se entiende mejor cuando dejas de memorizar",
        excerpt = "Una forma práctica de aprender programación construyendo proyectos y cometiendo errores.",
        readingMinutes = 7,
        date = "9 dic",
        isAuthorFollowed = false,
        isFeatured = true
    ),
    Article(
        author = "Camila Herrera",
        title = "Lo que aprendí creando mi primera interfaz en Compose",
        excerpt = "Column, Row y Box parecen simples hasta que empiezas a combinarlos.",
        readingMinutes = 4,
        date = "3 dic",
        isAuthorFollowed = true,
        isFeatured = true
    )
)