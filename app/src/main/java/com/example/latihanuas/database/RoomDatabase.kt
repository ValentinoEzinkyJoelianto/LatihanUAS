package com.example.latihanuas

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Note::class], version = 1)
abstract class AppDatabase : RoomDatabase() {

    abstract fun funnoteDao() : NoteDao

    companion object {
        @Volatile
        private var INSTANCE : AppDatabase? = null

        @JvmStatic
        fun getDatabase(context: Context) : AppDatabase {
            if (INSTANCE == null) {
                synchronized(lock = AppDatabase::class.java) {
                    INSTANCE = Room.databaseBuilder(
                        context.applicationContext,
                        AppDatabase::class.java,
                        "note_db"
                    ).allowMainThreadQueries()
                        .build()
                }
            }
            return INSTANCE as AppDatabase
        }
    }
}