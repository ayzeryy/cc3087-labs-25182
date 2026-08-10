package com.example.feed.data

import com.example.feed.model.Articulo

val articulos: List<Articulo> = listOf(
    Articulo(
        autor = "Valeria Soto",
        titulo = "Por qué una app sencilla puede sentirse lenta",
        extracto = "Pequeñas decisiones de desarrollo que terminan afectando la experiencia del usuario.",
        minutosLectura = 5,
        fecha = "12 dic"
    ),
    Articulo(
        autor = "Mateo Castillo",
        titulo = "Kotlin se entiende mejor cuando dejas de memorizar",
        extracto = "Una forma práctica de aprender programación construyendo proyectos y cometiendo errores.",
        minutosLectura = 7,
        fecha = "9 dic"
    ),
    Articulo(
        autor = "Camila Herrera",
        titulo = "Lo que aprendí creando mi primera interfaz en Compose",
        extracto = "Column, Row y Box parecen simples hasta que empiezas a combinarlos.",
        minutosLectura = 4,
        fecha = "3 dic"
    )
)