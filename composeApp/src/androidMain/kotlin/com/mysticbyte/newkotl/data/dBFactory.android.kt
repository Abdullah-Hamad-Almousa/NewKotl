package com.mysticbyte.newkotl.data

import android.content.Context
import androidx.room.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import kotlinx.coroutines.Dispatchers

actual class dBfactory (
    private val context: Context
) {
    actual fun createDatabase(): NewkotlDatabase {

        val dbFile = context.getDatabasePath(dbFileName)
        return Room.databaseBuilder<NewkotlDatabase>(context, NewkotlDatabase::class.java,
            dbFile.absolutePath).setDriver(BundledSQLiteDriver())
            .setQueryCoroutineContext(Dispatchers.IO)
            .fallbackToDestructiveMigration()
            .build()

    }
}