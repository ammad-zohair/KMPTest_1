package com.ammad.myapplication.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.ammad.myapplication.data.local.entity.BookEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BookDao {

    @Query("SELECT * FROM books WHERE userId = :userId")
    fun getAllBooks(userId: String): Flow<List<BookEntity>>

    @Insert
    suspend fun insertBook(book: BookEntity)
}