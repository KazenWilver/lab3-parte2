package com.example.lab3_parte2.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lab3_parte2.data.model.Task
import com.example.lab3_parte2.data.repository.TaskRepository
import com.example.lab3_parte2.ui.components.BackTopAppBar
import com.example.lab3_parte2.ui.theme.Lab3Parte2Theme

/** Exercício 2: mostra a tarefa cujo id chegou como argumento de navegação. */
@Composable
fun DetailScreen(
    taskId: Int,
    onBackClick: () -> Unit
) {
    val task = TaskRepository.findTaskById(taskId)

    Scaffold(
        topBar = { BackTopAppBar(title = "Detalhes da tarefa", onBackClick = onBackClick) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "ID recebido: $taskId",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )

            if (task != null) {
                TaskDetails(task)
            } else {
                Text("Tarefa não encontrada.")
            }

            Button(onClick = onBackClick, modifier = Modifier.fillMaxWidth()) {
                Text("Voltar")
            }
        }
    }
}

@Composable
private fun TaskDetails(task: Task) {
    Text(text = task.title, style = MaterialTheme.typography.headlineSmall)
    Text(text = task.description, style = MaterialTheme.typography.bodyLarge)
    Text(text = task.details, style = MaterialTheme.typography.bodyMedium)
}

@Preview(showBackground = true)
@Composable
private fun DetailScreenPreview() {
    Lab3Parte2Theme {
        DetailScreen(taskId = 1, onBackClick = {})
    }
}
