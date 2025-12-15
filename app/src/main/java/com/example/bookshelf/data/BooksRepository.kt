package com.example.bookshelf.data

import com.example.bookshelf.network.Book
import com.example.bookshelf.network.BooksApi

interface BooksRepository {
    suspend fun getBooks(query: String): List<Book>?
}

class DefaultBooksRepository : BooksRepository {
    override suspend fun getBooks(query: String): List<Book>? {
        return try {
            val response = BooksApi.retrofitService.getBooks(query)
            response.items
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}
