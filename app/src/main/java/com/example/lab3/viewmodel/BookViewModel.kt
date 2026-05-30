package com.example.lab3.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.lab3.model.Book

class BookViewModel : ViewModel() {

    private val _books = mutableStateListOf(
        Book(1, "Війна і мир", "Лев Толстой", 1869, 5f),
        Book(2, "1984", "Джордж Орвелл", 1949, 4f),
        Book(3, "Над прірвою", "Джей Сінгер", 1951, 3f)
    )

    val books: List<Book> = _books

    fun addBook(book: Book) {
        _books.add(book)
    }

    fun deleteBook(id: Int) {
        _books.removeIf { it.id == id }
    }

    fun getBookById(id: Int): Book? {
        return _books.find { it.id == id }
    }

    fun updateBook(updatedBook: Book) {
        val index = _books.indexOfFirst { it.id == updatedBook.id }
        if (index != -1) {
            _books[index] = updatedBook
        }
    }

    fun updateRating(id: Int, rating: Float) {
        _books.find { it.id == id }?.rating = rating
    }
}