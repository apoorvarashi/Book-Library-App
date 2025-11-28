package com.example.booklibrary

class BookRepository(private val bookDao: BookDao) {

    val allBooks = bookDao.getAllBooks()

    suspend fun insert(book: Book) = bookDao.insert(book)

    suspend fun delete(book: Book) = bookDao.delete(book)

    suspend fun update(book: Book) = bookDao.update(book)
}