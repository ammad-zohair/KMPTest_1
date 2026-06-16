package com.ammad.myapplication.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.ammad.myapplication.domain.model.Book

@Entity(tableName = "books")
data class BookEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val userId: String,
    val title: String,
    val author: String,
    val year: String
)

//mappers
fun BookEntity.toBook(): Book {
    return Book(
        userId = userId,
        title = title,
        author = author,
        year = year
    )
}

fun Book.toBookEntity(): BookEntity {
    return BookEntity(
        userId = userId,
        title = title,
        author = author,
        year = year
    )
}