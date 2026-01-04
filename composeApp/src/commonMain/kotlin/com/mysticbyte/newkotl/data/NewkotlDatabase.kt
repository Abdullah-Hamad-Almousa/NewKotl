package com.mysticbyte.newkotl.data

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor

@Database(entities = [NoteEntity::class], version = 3, exportSchema = true)
@ConstructedBy(NewkotlDatabaseConstructor::class)
abstract class NewkotlDatabase: RoomDatabase() {

    abstract fun notesDao(): NotesDao

}

@Suppress("NO_ACTUAL_FOR_EXPECT")
expect object NewkotlDatabaseConstructor: RoomDatabaseConstructor<NewkotlDatabase> {

    override fun initialize(): NewkotlDatabase

}

internal const val dbFileName = "kmp_room_app_db.db"