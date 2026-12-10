
package com.renal.perpustakaanmini.data

import com.renal.perpustakaanmini.model.Book

/** Repository sementara: data masih berasal dari memori. */
class BookRepository {
    fun getAllBooks(): List<Book> = sampleBooks
}
