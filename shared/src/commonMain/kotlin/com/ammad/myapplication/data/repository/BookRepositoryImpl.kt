package com.ammad.myapplication.data.repository

import com.ammad.myapplication.data.local.dao.BookDao
import com.ammad.myapplication.data.local.entity.toBook
import com.ammad.myapplication.data.local.entity.toBookEntity
import com.ammad.myapplication.domain.model.Book
import com.ammad.myapplication.domain.repository.BookRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class BookRepositoryImpl(
    private val dao: BookDao
) : BookRepository {

    override fun getAllBooks(userId: String?): Flow<List<Book>>? {
         return userId?.let {
             dao.getAllBooks(userId).map { rows -> rows.map { it.toBook() } }
         }
    }

    override suspend fun insertBook(book: Book) {
        return dao.insertBook(book.toBookEntity())
    }
}