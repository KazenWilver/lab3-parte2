# Memorando

*Aplicações Móveis, 2026/2027*

**De:** _nome do(a) estudante_
**Nº de Matrícula:** _…_

**Assunto:** Laboratório 3 – Parte 2: Jetpack Compose, Navegação & MVVM
**Data:** 16/12/2026

---

## 1. Introdução

Este laboratório teve como objetivo explorar o desenvolvimento Android moderno com **Jetpack Compose** (interface declarativa), **Navigation Compose** (fluxo entre ecrãs) e a arquitetura **MVVM** (separação entre dados, lógica de interface e apresentação).

Os três exercícios foram reunidos numa única aplicação (`Lab3-Parte2`). O primeiro ecrã é um menu com um atalho para cada exercício:

1. **Calculadora** – estado local com `remember` e `mutableStateOf`.
2. **Gestão de Tarefas** – navegação entre lista, detalhe e definições, com passagem de argumentos.
3. **Notas** – aplicação MVVM com `ViewModel`, repositório e `StateFlow`.

**Restrições e observações:**

- Ambiente: Android Studio, Kotlin, AGP 9.2.1, Gradle 9.4.1, `minSdk 24`, `targetSdk 36`.
- Foi necessário subir o `compileSdk` para **37**: as versões atuais de `core-ktx` (1.19.1) e `lifecycle` (2.11.1) exigem compilar com a API 37.
- As dependências `navigation-fragment` e `navigation-ui` sugeridas no enunciado não foram adicionadas, porque só servem para Views/Fragments e a aplicação usa apenas Compose.
- Os dados (tarefas e notas) ficam em memória; ao fechar a aplicação perdem-se.

## 2. Experiências Realizadas

### 2.1. Configuração do projeto

O projeto foi criado com o modelo **Empty Compose Activity**. As dependências foram declaradas no catálogo de versões (`gradle/libs.versions.toml`) e usadas em `app/build.gradle.kts`:

```kotlin
// Exercício 2 - Navegação
implementation(libs.androidx.navigation.compose)          // 2.9.8
implementation(libs.androidx.compose.material.icons.extended)

// Exercício 3 - MVVM (ViewModel no Compose)
implementation(libs.androidx.lifecycle.viewmodel.compose) // 2.11.1
implementation(libs.androidx.lifecycle.runtime.compose)   // 2.11.1
```

Build e testes executados com:

```
./gradlew :app:testDebugUnitTest :app:assembleDebug
```

> **[Figura 1 – Build bem-sucedido no Android Studio]** _(inserir captura)_

### 2.2. Exercício 1 – Calculadora com Jetpack Compose

O ecrã `CalculatorScreen` tem dois `TextField` (Valor A e Valor B), quatro botões (+, −, ×, ÷) e um `Text` com o resultado. O estado é guardado com `remember { mutableStateOf(...) }`:

```kotlin
var valueA by remember { mutableStateOf("") }
var valueB by remember { mutableStateOf("") }
var selectedOperation by remember { mutableStateOf<Operation?>(null) }
var result by remember { mutableStateOf("") }
```

Sempre que um destes valores muda, o Compose **recompõe** apenas as partes da interface que os leem. O botão da operação escolhida fica destacado.

A lógica de cálculo foi separada da interface no objeto `Calculator`, o que permite testá-la sem ecrã. A validação trata:

- **entrada vazia ou inválida** → "Introduza dois números válidos";
- **divisão por zero** → "Não é possível dividir por zero";
- vírgula ou ponto como separador decimal (`1,5` e `1.5`);
- resultado inteiro mostrado sem casas decimais (`5` em vez de `5.0`).

![Figura 2](capturas/02-calculadora-multiplicacao.png)

*Figura 2 – Calculadora: 12 × 4 = 48.*
![Figura 3](capturas/03-calculadora-divisao-zero.png)

*Figura 3 – Mensagem de divisão por zero.*

### 2.3. Exercício 2 – Navegação com Jetpack Compose

As rotas foram definidas no ficheiro `Navigation.kt` com uma `sealed class`:

```kotlin
sealed class Screen(val route: String) {
    data object Menu : Screen("menu")
    data object Calculator : Screen("calculator")
    data object Home : Screen("home")
    data object Detail : Screen("detail/{itemId}") {
        fun createRoute(taskId: Int) = "detail/$taskId"
    }
    data object Settings : Screen("settings")
    data object Notes : Screen("notes")
}
```

O `NavHost` (função `AppNavigation`) liga cada rota ao seu ecrã. O id da tarefa é passado na própria rota e lido como `NavType.IntType`:

```kotlin
composable(
    route = Screen.Detail.route,
    arguments = listOf(navArgument("itemId") { type = NavType.IntType })
) { backStackEntry ->
    val taskId = backStackEntry.arguments?.getInt("itemId") ?: -1
    DetailScreen(taskId = taskId, onBackClick = goBack)
}
```

- **Ecrã inicial (`HomeScreen`)**: mensagem de boas-vindas, título "Gestão de Tarefas", lista de 6 tarefas (id, título e descrição) e botão de definições na barra superior.
- **Detalhe (`DetailScreen`)**: mostra o id recebido pela navegação e os dados completos da tarefa, com botão "Voltar" (`popBackStack()`).
- **Definições (`SettingsScreen`)**: dois interruptores (*Tema escuro*, *Notificações*) e botões de opção para o *Idioma*. O botão "Guardar definições" mostra um `Toast` e volta à lista com `popUpTo(Home) { inclusive = true }`, para que as Definições saiam da pilha.

Os ecrãs não conhecem o `NavController`: recebem apenas *callbacks* (`onTaskClick`, `onBackClick`, …). Assim ficam independentes da navegação e podem ser vistos no *Preview*.

O botão de retrocesso do sistema é tratado automaticamente pelo `NavHost`, que remove o destino atual da pilha.

**Testes realizados:** abrir tarefas diferentes e confirmar o id mostrado; voltar pela seta, pelo botão "Voltar" e pelo botão do sistema; guardar as definições e confirmar que o retrocesso já não volta às Definições.

![Figura 4](capturas/04-menu.png)

*Figura 4 – Menu inicial.*
![Figura 5](capturas/05-lista-tarefas.png)

*Figura 5 – Lista de tarefas.*
![Figura 6](capturas/06-detalhe-tarefa-3.png)

*Figura 6 – Detalhe da tarefa com o ID recebido (3).*
![Figura 7](capturas/07-definicoes.png)

*Figura 7 – Ecrã de definições.*

### 2.4. Exercício 3 – Aplicação de Notas com MVVM

| Camada | Ficheiro | Responsabilidade |
|---|---|---|
| Model | `data/model/Note.kt` | Dados de uma nota (id, título, conteúdo, data). |
| Model | `data/repository/NoteRepository.kt` | Guarda a lista num `MutableStateFlow` e expõe `addNote` e `deleteNote`. |
| ViewModel | `viewmodel/NotesViewModel.kt` | Guarda o texto escrito, valida e cria notas, expõe o estado como `StateFlow`. |
| View | `ui/screens/NotesScreen.kt`, `ui/components/NoteInput.kt`, `ui/components/NoteItem.kt` | Desenha o estado e envia as ações do utilizador ao ViewModel. |

*Tabela 1 – Camadas MVVM da aplicação de notas.*

A View observa o ViewModel com `collectAsStateWithLifecycle()`, que só recolhe o fluxo enquanto o ecrã está visível:

```kotlin
val notes by viewModel.notes.collectAsStateWithLifecycle()
val noteTitle by viewModel.noteTitle.collectAsStateWithLifecycle()
```

O fluxo de dados é **unidirecional**: o utilizador escreve → a View chama `viewModel.updateNoteTitle(...)` → o ViewModel atualiza o `StateFlow` → a View recompõe-se com o novo valor. Ao guardar, o ViewModel ignora notas vazias, adiciona a nota ao repositório e limpa os campos.

Como o `ViewModel` sobrevive a mudanças de configuração (por exemplo, rodar o ecrã), o texto e as notas não se perdem.

![Figura 8](capturas/08-notas.png)

*Figura 8 – Ecrã de notas depois de adicionar três notas e apagar uma.*

### 2.5. Testes unitários

Foram criados testes JUnit para a lógica sem interface:

- `CalculatorTest` – as quatro operações, decimais com vírgula, divisão por zero e entrada vazia.
- `NoteRepositoryTest` – adicionar e apagar notas.

Todos os testes passam.

> **[Figura 9 – Resultado dos testes unitários]** _(inserir captura)_

## 3. Desafios

A aplicação foi organizada por responsabilidades, seguindo a estrutura proposta no enunciado:

```
com.example.lab3_parte2/
├── MainActivity.kt              ← arranca o tema e a navegação
├── navigation/
│   └── Navigation.kt            ← sealed class Screen + NavHost
├── data/
│   ├── model/                   ← Note, Task, Operation, Calculator
│   └── repository/              ← NoteRepository, TaskRepository
├── viewmodel/
│   └── NotesViewModel.kt
└── ui/
    ├── components/              ← BackTopAppBar, TaskItem, NoteItem, NoteInput
    ├── screens/                 ← Menu, Calculator, Home, Detail, Settings, Notes
    └── theme/
```

### 3.1. Desenho da interface móvel

*Figura 10 – Wireframe de atividade da aplicação.*

```
                    ┌──────────────────────┐
                    │ Laboratório 3 - P2   │
                    │ ┌──────────────────┐ │
                    │ │ Ex. 1 Calculadora│─┼──────────────┐
                    │ ├──────────────────┤ │              ▼
                    │ │ Ex. 2 Tarefas    │─┼──┐   ┌──────────────────┐
                    │ ├──────────────────┤ │  │   │ ← Calculadora    │
                    │ │ Ex. 3 Notas      │─┼┐ │   │ [ Valor A      ] │
                    │ └──────────────────┘ ││ │   │ [ Valor B      ] │
                    └──────────────────────┘│ │   │ [+][−][×][÷]     │
                                            │ │   │ Resultado: 5     │
          ┌─────────────────────────────────┘ │   └──────────────────┘
          ▼                                   ▼
┌──────────────────┐            ┌──────────────────────┐   ⚙   ┌──────────────────┐
│ ← Notas          │            │ ← Gestão de Tarefas ⚙│──────▶│ ← Definições     │
│ [ Título       ] │            │ Bem-vindo!           │       │ Tema escuro  (o) │
│ [ Nota         ] │            │ ┌──────────────────┐ │       │ Notificações (o) │
│      [+ Adicionar]│           │ │ ID 1 · Título    │─┼──┐    │ Idioma           │
│ ──────────────── │            │ └──────────────────┘ │  │    │ (•) Português    │
│ ┌──────────────┐ │            │ ┌──────────────────┐ │  │    │ ( ) English      │
│ │ Título    🗑 │ │            │ │ ID 2 · Título    │ │  │    │ [   Guardar    ] │
│ │ texto · data │ │            │ └──────────────────┘ │  │    └──────────────────┘
│ └──────────────┘ │            └──────────────────────┘  │       Guardar → volta à lista
└──────────────────┘                                      ▼ detail/{itemId}
                                              ┌──────────────────────┐
                                              │ ← Detalhes da tarefa │
                                              │ ID recebido: 1       │
                                              │ Título / descrição   │
                                              │ [       Voltar     ] │
                                              └──────────────────────┘
```

O **Menu** é o destino inicial e dá acesso aos três exercícios. Em **Gestão de Tarefas**, tocar num cartão abre o **Detalhe** com o id da tarefa; o ícone ⚙ abre as **Definições**. Todos os ecrãs secundários têm uma seta "Voltar" na barra superior.

### 3.2. Detalhes de implementação

- **Arquitetura:** MVVM no exercício de notas; nos outros ecrãs o estado é simples e fica no próprio composable (`remember`/`rememberSaveable`).
- **Estruturas de dados:**
  - `data class Note(id: String, title: String, content: String, timestamp: Date)` – o id é um `UUID`, usado também como `key` na `LazyColumn` para o Compose reconhecer cada item.
  - `data class Task(id: Int, title: String, description: String, details: String)`.
  - `enum class Operation(symbol)` – as quatro operações; os botões são gerados com `Operation.entries`.
  - `List<Note>` imutável dentro de um `MutableStateFlow`; cada alteração cria uma lista nova (`currentNotes + note`), o que faz o Compose detetar a mudança.
- **State hoisting:** os componentes (`NoteInput`, `TaskItem`, `NoteItem`) não guardam estado; recebem valores e devolvem eventos por *callbacks*. Isto torna-os reutilizáveis e fáceis de pré-visualizar.
- **Componente reutilizável:** `BackTopAppBar` evita repetir a barra superior com a seta de voltar em cinco ecrãs.
- **Navegação:** rotas centralizadas numa `sealed class`; o argumento `itemId` é tipado como inteiro.

## 4. Referências Bibliográficas

1. Android Developers – *Jetpack Compose: State and Jetpack Compose*. https://developer.android.com/develop/ui/compose/state
2. Android Developers – *Navigation with Compose*. https://developer.android.com/develop/ui/compose/navigation
3. Android Developers – *ViewModel overview*. https://developer.android.com/topic/libraries/architecture/viewmodel
4. Android Developers – *Guide to app architecture*. https://developer.android.com/topic/architecture
5. Kotlin – *StateFlow and SharedFlow*. https://kotlinlang.org/docs/flow.html
6. J. J. da Costa – *Aplicações Móveis, Laboratório 3 – Parte 2*. https://github.com/joaojdacosta/APLM/tree/main/aplm-lab3

## 5. Repositório GitHub

_Link do repositório:_ https://github.com/KazenWilver/lab3-parte2

Convite de colaborador enviado ao utilizador **joaojdacosta**.
