package com.ammad.myapplication.data.local.db

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor
import com.ammad.myapplication.data.local.dao.BookDao
import com.ammad.myapplication.data.local.entity.BookEntity


@Database(
    entities = [
        BookEntity::class
    ],
    version = 1,
    exportSchema = true,
)
@ConstructedBy(BookDatabaseConstructor::class)
abstract class BookDatabase : RoomDatabase() {
    abstract fun bookDao(): BookDao
}

@Suppress("NO_ACTUAL_FOR_EXPECT")
expect object BookDatabaseConstructor : RoomDatabaseConstructor<BookDatabase> {
    override fun initialize(): BookDatabase
}
