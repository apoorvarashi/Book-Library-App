package com.example.booklibrary

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class BookViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: BookRepository
    val allBooks: LiveData<List<Book>>

    init {
        val dao = AppDatabase.getInstance(application).bookDao()
        repository = BookRepository(dao)
        allBooks = repository.allBooks
    }

    fun addBook(title: String, author: String, year: String, category: String) {
        val images = listOf(
            R.drawable.book1,
            R.drawable.book2,
            R.drawable.book3,
            R.drawable.book4,
            R.drawable.book5,
            R.drawable.book6,
            R.drawable.book7,
            R.drawable.book8,
            R.drawable.book9,
            R.drawable.book10
        )

        val randomImage = images.random()

        val book = Book(
            title = title,
            author = author,
            year = year.ifBlank { "—" },
            category = category.ifBlank { "General" },
            imageResId = randomImage
        )


        viewModelScope.launch(Dispatchers.IO) {
            repository.insert(book)
        }
    }


    fun deleteBook(book: Book) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.delete(book)
        }
    }
}
