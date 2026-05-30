package com.example.lab3.screens


import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.lab3.viewmodel.BookViewModel

@Composable
fun DetailsBookScreen(
    navController: NavController,
    viewModel: BookViewModel,
    bookId: Int
) {

    val book = viewModel.getBookById(bookId)

    if (book == null) {
        Text("Книгу не знайдено")
        return
    }

    var sliderValue by remember {
        mutableStateOf(book.rating)
    }

    Scaffold { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {

            Text(
                text = book.title,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = book.author,
                fontSize = 20.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text("Рік видання: ${book.year}")

            Spacer(modifier = Modifier.height(16.dp))

            Text("Рейтинг: ${sliderValue.toInt()}")

            Slider(
                value = sliderValue,
                onValueChange = {
                    sliderValue = it
                    viewModel.updateRating(book.id, it)
                },
                valueRange = 1f..5f,
                steps = 3
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    navController.navigate("edit/${book.id}")
                }
            ) {
                Text("Редагувати")
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    viewModel.deleteBook(book.id)
                    navController.popBackStack()
                }
            ) {
                Text("Видалити")
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    navController.popBackStack()
                }
            ) {
                Text("Назад")
            }
        }
    }
}