package com.example.lab3_parte2.data.repository

import com.example.lab3_parte2.data.model.Task

/** Fonte de dados fixa das tarefas (Exercício 2). Não há base de dados: a lista vive em memória. */
object TaskRepository {

    val tasks: List<Task> = listOf(
        Task(
            id = 1,
            title = "Estudar Jetpack Compose",
            description = "Rever composables, estado e recomposição.",
            details = "Ler a documentação oficial e refazer os exemplos de remember e mutableStateOf."
        ),
        Task(
            id = 2,
            title = "Configurar a navegação",
            description = "Criar o NavHost e as rotas da aplicação.",
            details = "Definir uma sealed class Screen com as rotas e passar o id da tarefa como argumento."
        ),
        Task(
            id = 3,
            title = "Aplicar o padrão MVVM",
            description = "Separar Model, View e ViewModel.",
            details = "Criar o repositório, o ViewModel com StateFlow e os ecrãs que observam o estado."
        ),
        Task(
            id = 4,
            title = "Testar a aplicação",
            description = "Verificar a pilha de navegação e os argumentos.",
            details = "Abrir cada tarefa, voltar atrás e confirmar que o id recebido é o correto."
        ),
        Task(
            id = 5,
            title = "Escrever o memorando",
            description = "Documentar a experiência do laboratório.",
            details = "Incluir capturas de ecrã, o wireframe e os detalhes de implementação."
        ),
        Task(
            id = 6,
            title = "Publicar no GitHub",
            description = "Enviar o código para o repositório.",
            details = "Fazer push dos commits e convidar o docente como colaborador."
        )
    )

    fun findTaskById(taskId: Int): Task? = tasks.find { it.id == taskId }
}
