package com.example.booklibrary

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import android.widget.ImageView


class BookAdapter(
    private var books: List<Book>,
    private val onLongClickDelete: (Book) -> Unit
) : RecyclerView.Adapter<BookAdapter.BookViewHolder>() {

    private var filteredBooks: List<Book> = books

    inner class BookViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtTitle: TextView = itemView.findViewById(R.id.txtTitle)
        val txtAuthor: TextView = itemView.findViewById(R.id.txtAuthor)
        val txtYear: TextView = itemView.findViewById(R.id.txtYear)
        val txtCategory: TextView = itemView.findViewById(R.id.txtCategory)
        val imgBook: ImageView = itemView.findViewById(R.id.imgBook)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_book, parent, false)
        return BookViewHolder(view)
    }

    override fun getItemCount(): Int = filteredBooks.size

    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {
        val book = filteredBooks[position]

        holder.txtTitle.text = book.title
        holder.txtAuthor.text = "by ${book.author}"
        holder.txtYear.text = book.year
        holder.txtCategory.text = book.category
        holder.imgBook.setImageResource(book.imageResId)

        holder.itemView.setOnLongClickListener {
            onLongClickDelete(book)
            true
        }
    }


    fun updateBooks(newList: List<Book>) {
        books = newList
        filteredBooks = newList
        notifyDataSetChanged()
    }

    fun filter(query: String) {
        filteredBooks = if (query.isBlank()) {
            books
        } else {
            val lower = query.lowercase()
            books.filter {
                it.title.lowercase().contains(lower) ||
                        it.author.lowercase().contains(lower) ||
                        it.category.lowercase().contains(lower)
            }
        }
        notifyDataSetChanged()
    }
}
