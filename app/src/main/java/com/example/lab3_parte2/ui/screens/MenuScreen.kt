package com.example.lab3_parte2.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lab3_parte2.ui.theme.Lab3Parte2Theme

/** Primeiro ecrã da aplicação: um atalho para cada exercício do laboratório. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuScreen(
    onCalculatorClick: () -> Unit,
    onTasksClick: () -> Unit,
    onNotesClick: () -> Unit
) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Laboratório 3 - Parte 2") }) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ExerciseCard(
                title = "Exercício 1 - Calculadora",
                description = "Jetpack Compose com remember e mutableStateOf.",
                onClick = onCalculatorClick
            )
            ExerciseCard(
                title = "Exercício 2 - Gestão de Tarefas",
                description = "Navegação entre ecrãs com passagem de argumentos.",
                onClick = onTasksClick
            )
            ExerciseCard(
                title = "Exercício 3 - Notas",
                description = "Arquitetura MVVM com ViewModel e StateFlow.",
                onClick = onNotesClick
            )
        }
    }
}

@Composable
private fun ExerciseCard(title: String, description: String, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = title, style = MaterialTheme.typography.titleMedium)
            Text(text = description, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MenuScreenPreview() {
    Lab3Parte2Theme {
        MenuScreen(onCalculatorClick = {}, onTasksClick = {}, onNotesClick = {})
    }
}
