package com.example.lab3_parte2.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.lab3_parte2.ui.screens.CalculatorScreen
import com.example.lab3_parte2.ui.screens.DetailScreen
import com.example.lab3_parte2.ui.screens.HomeScreen
import com.example.lab3_parte2.ui.screens.MenuScreen
import com.example.lab3_parte2.ui.screens.NotesScreen
import com.example.lab3_parte2.ui.screens.SettingsScreen

private const val TASK_ID_ARGUMENT = "itemId"

/** Todas as rotas da aplicação. O Detail recebe o id da tarefa dentro da própria rota. */
sealed class Screen(val route: String) {
    data object Menu : Screen("menu")
    data object Calculator : Screen("calculator")
    data object Home : Screen("home")
    data object Detail : Screen("detail/{$TASK_ID_ARGUMENT}") {
        fun createRoute(taskId: Int) = "detail/$taskId"
    }
    data object Settings : Screen("settings")
    data object Notes : Screen("notes")
}

/** NavHost com todos os destinos e as ligações entre eles. */
@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val goBack: () -> Unit = { navController.popBackStack() }

    NavHost(
        navController = navController,
        startDestination = Screen.Menu.route
    ) {
        composable(Screen.Menu.route) {
            MenuScreen(
                onCalculatorClick = { navController.navigate(Screen.Calculator.route) },
                onTasksClick = { navController.navigate(Screen.Home.route) },
                onNotesClick = { navController.navigate(Screen.Notes.route) }
            )
        }

        composable(Screen.Calculator.route) {
            CalculatorScreen(onBackClick = goBack)
        }

        composable(Screen.Home.route) {
            HomeScreen(
                onTaskClick = { taskId -> navController.navigate(Screen.Detail.createRoute(taskId)) },
                onSettingsClick = { navController.navigate(Screen.Settings.route) },
                onBackClick = goBack
            )
        }

        composable(
            route = Screen.Detail.route,
            arguments = listOf(navArgument(TASK_ID_ARGUMENT) { type = NavType.IntType })
        ) { backStackEntry ->
            val taskId = backStackEntry.arguments?.getInt(TASK_ID_ARGUMENT) ?: -1
            DetailScreen(taskId = taskId, onBackClick = goBack)
        }

        composable(Screen.Settings.route) {
            SettingsScreen(
                onBackClick = goBack,
                onSaveClick = {
                    // Depois de guardar, volta à lista de tarefas e limpa as Definições da pilha.
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Notes.route) {
            NotesScreen(onBackClick = goBack)
        }
    }
}
