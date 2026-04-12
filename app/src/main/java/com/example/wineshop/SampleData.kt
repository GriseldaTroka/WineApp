package com.example.wineshop

fun sampleWines(): List<Wine> = listOf(
    Wine(
        id = "saperavi",
        name = "Saperavi",
        subtitle = "Dry Red Wine",
        description = "Alc. 12%\nRed Semi-Dry\nEnjoy at 14°–16°C\nBest with:\nFruits, Nuts, Sweet Desserts.",
        price = 20.0,
        imageRes = R.drawable.wine1
    ),
    Wine(
        id = "saperavi_rose",
        name = "Saperavi Rose",
        subtitle = "Rose Wine",
        description = "Fresh and fruity.\nEnjoy chilled.",
        price = 15.0,
        imageRes = R.drawable.wine2
    ),
    Wine(
        id = "pirosmani",
        name = "Pirosmani Red",
        subtitle = "Semi-Dry",
        description = "Alc. 12%\nRed Semi-Dry\nEnjoy at 14°–16°C\nBest with:\nFruits, Nuts, Sweet Desserts.",
        price = 29.0,
        imageRes = R.drawable.wine3
    )
)