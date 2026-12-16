package com.example.lab3_parte2.data.model

import java.util.Date
import java.util.UUID

/** Model (MVVM): os dados de uma nota. */
data class Note(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val content: String,
    val timestamp: Date = Date()
)
