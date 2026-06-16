package com.ammad.myapplication.domain.repository

import com.ammad.myapplication.domain.model.Book
import kotlinx.coroutines.flow.Flow

interface BookRepository {
    fun getAllBooks(userId: String?): Flow<List<Book>>?
    suspend fun insertBook(book: Book)
}