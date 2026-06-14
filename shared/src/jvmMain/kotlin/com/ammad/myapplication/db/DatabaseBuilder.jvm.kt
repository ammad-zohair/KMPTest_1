package com.ammad.myapplication.db

import androidx.room.Room
import androidx.room.RoomDatabase
import com.ammad.myapplication.data.local.db.BookDatabase
import java.io.File

fun getDatabaseBuilder(): RoomDatabase.Builder<BookDatabase> {
    val dbFile = File(System.getProperty("java.io.tmpdir"), "book_database.db")
    return Room.databaseBuilder<BookDatabase>(name = dbFile.absolutePath)
}
