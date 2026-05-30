package com.example.lab3.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.lab3.screens.AddBookScreen
import com.example.lab3.screens.BooksListScreen
import com.example.lab3.screens.DetailsBookScreen
import com.example.lab3.viewmodel.BookViewModel

@Composable
fun NavGraph(
    navController: NavHostController,
    viewModel: BookViewModel
) {

    NavHost(
        navController = navController,
        startDestination = "list"
    ) {

        composable("list") {
            BooksListScreen(navController, viewModel)
        }

        composable("add") {
            AddBookScreen(navController, viewModel)
        }

        composable(
            "details/{bookId}",
            arguments = listOf(
                navArgument("bookId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val id = backStackEntry.arguments?.getInt("bookId") ?: 0

            DetailsBookScreen(
                navController,
                viewModel,
                id
            )
        }

        composable(
            "edit/{bookId}",
            arguments = listOf(
                navArgument("bookId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val id = backStackEntry.arguments?.getInt("bookId") ?: 0

            AddBookScreen(
                navController,
                viewModel,
                id
            )
        }
    }
}