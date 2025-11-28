package com.example.booklibrary

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var bookViewModel: BookViewModel
    private lateinit var adapter: BookAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recycler = findViewById<RecyclerView>(R.id.recyclerBooks)
        val fabAdd = findViewById<FloatingActionButton>(R.id.fabAddBook)
        val edtSearch = findViewById<EditText>(R.id.edtSearch)

        adapter = BookAdapter(emptyList()) { book ->
            showDeleteConfirm(book)
        }

        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

        bookViewModel = ViewModelProvider(this)[BookViewModel::class.java]

        bookViewModel.allBooks.observe(this) { list ->
            adapter.updateBooks(list)
        }

        fabAdd.setOnClickListener { showAddDialog() }

        edtSearch.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) = Unit
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                adapter.filter(s.toString())
            }
        })
    }

    private fun showAddDialog() {
        val view = LayoutInflater.from(this)
            .inflate(R.layout.dialog_add_book, null)

        val edtTitle = view.findViewById<EditText>(R.id.edtTitle)
        val edtAuthor = view.findViewById<EditText>(R.id.edtAuthor)
        val edtYear = view.findViewById<EditText>(R.id.edtYear)
        val edtCategory = view.findViewById<EditText>(R.id.edtCategory)

        AlertDialog.Builder(this)
            .setTitle("Add Book")
            .setView(view)
            .setPositiveButton("Save") { _, _ ->
                val title = edtTitle.text.toString().trim()
                val author = edtAuthor.text.toString().trim()
                val year = edtYear.text.toString().trim()
                val category = edtCategory.text.toString().trim()

                if (title.isEmpty() || author.isEmpty()) {
                    Toast.makeText(this, "Title and Author required", Toast.LENGTH_SHORT).show()
                } else {
                    bookViewModel.addBook(title, author, year, category)
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }


    private fun showDeleteConfirm(book: Book) {
        AlertDialog.Builder(this)
            .setTitle("Delete book?")
            .setMessage("Are you sure you want to delete \"${book.title}\"?")
            .setPositiveButton("Delete") { _, _ ->
                bookViewModel.deleteBook(book)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}
