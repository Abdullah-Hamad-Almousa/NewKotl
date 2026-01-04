package com.mysticbyte.newkotl.data

import androidx.room.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import kotlinx.coroutines.Dispatchers
import java.io.File

actual class dBfactory {
    actual fun createDatabase(): NewkotlDatabase {

        val dbFile = File(System.getProperty("java.io.tmpDir"))

        return Room.databaseBuilder<NewkotlDatabase>(
            dbFile.absolutePath
        ).setDriver(BundledSQLiteDriver())
            .setQueryCoroutineContext(Dispatchers.IO)
            .fallbackToDestructiveMigration(
                dropAllTables = true
            )
            .build()

    }
}