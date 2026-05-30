package com.example.lab3.screens

import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.lab3.model.Book
import com.example.lab3.viewmodel.BookViewModel

@Composable
fun AddBookScreen(
    navController: NavController,
    viewModel: BookViewModel,
    bookId: Int? = null
) {

    val editingBook = bookId?.let {
        viewModel.getBookById(it)
    }

    var title by remember {
        mutableStateOf(editingBook?.title ?: "")
    }

    var author by remember {
        mutableStateOf(editingBook?.author ?: "")
    }

    var year by remember {
        mutableStateOf(editingBook?.year?.toString() ?: "")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        OutlinedTextField(
            value = title,
            onValueChange = {
                title = it
            },
            label = { Text("Назва книги") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = author,
            onValueChange = {
                author = it
            },
            label = { Text("Автор") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = year,
            onValueChange = {
                year = it
            },
            label = { Text("Рік") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {

                if (bookId == null) {

                    viewModel.addBook(
                        Book(
                            id = viewModel.books.size + 1,
                            title = title,
                            author = author,
                            year = year.toIntOrNull() ?: 0
                        )
                    )

                } else {

                    viewModel.updateBook(
                        Book(
                            id = bookId,
                            title = title,
                            author = author,
                            year = year.toIntOrNull() ?: 0,
                            rating = editingBook?.rating ?: 0f
                        )
                    )
                }

                navController.popBackStack()
            }
        ) {
            Text("Додати")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                navController.popBackStack()
            }
        ) {
            Text("Скасувати")
        }
    }
}