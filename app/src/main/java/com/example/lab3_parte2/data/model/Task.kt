package com.example.lab3_parte2.data.model

/** Uma tarefa da lista do Exercício 2. O id é passado ao ecrã de detalhe pela navegação. */
data class Task(
    val id: Int,
    val title: String,
    val description: String,
    val details: String
)
