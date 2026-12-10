package com.renal.perpustakaanmini.viewmodel

import com.renal.perpustakaanmini.model.Book

/**
 * Satu representasi state yang diperlukan antarmuka.
 */
data class LibraryUiState(
    val books: List<Book> = emptyList(),
    val searchQuery: String = "",
    val favoriteIds: Set<String> = emptySet(),
    val onlyAvailable: Boolean = false
) {
    val visibleBooks: List<Book>
        get() = books.filter { book ->

            val matchesSearch =
                book.title.contains(searchQuery, ignoreCase = true) ||
                        book.author.contains(searchQuery, ignoreCase = true)

            val matchesAvailability =
                !onlyAvailable || book.stock > 0

            matchesSearch && matchesAvailability
        }

    val favoriteBooks: List<Book>
        get() = books.filter { it.id in favoriteIds }
}
