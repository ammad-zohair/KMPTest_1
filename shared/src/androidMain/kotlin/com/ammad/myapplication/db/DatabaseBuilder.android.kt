package com.ammad.myapplication.db

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import com.ammad.myapplication.data.local.db.BookDatabase

fun getDatabaseBuilder(context: Context) : RoomDatabase.Builder<BookDatabase> {
    val dbFile = context.getDatabasePath("book_database")
    return Room.databaseBuilder(
        context = context,
        name = dbFile.absolutePath
    )
}
