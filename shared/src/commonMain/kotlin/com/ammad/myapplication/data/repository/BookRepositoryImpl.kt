package com.ammad.myapplication.data.repository

import com.ammad.myapplication.domain.model.Book
import com.ammad.myapplication.domain.repository.BookRepository
import kotlinx.coroutines.flow.Flow

class BookRepositoryImpl() : BookRepository {
    override fun getAllBooks(userId: String): Flow<List<Book>> {
        TODO("Not yet implemented")
    }

    override suspend fun insertBook(book: Book) {
        TODO("Not yet implemented")
    }
}