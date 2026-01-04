package com.mysticbyte.newkotl.data

import androidx.room.Room
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import platform.Foundation.NSDocumentDirectory
import platform.Foundation.NSFileManager
import platform.Foundation.NSUserDomainMask

actual class dBfactory {
    @OptIn(ExperimentalForeignApi::class)
    actual fun createDatabase(): NewkotlDatabase {

        val documentDir = NSFileManager.defaultManager.URLForDirectory(
            directory =  NSDocumentDirectory,
            inDomain = NSUserDomainMask,
            appropriateForURL = null,
            create = false,
            error = null
        )

        val dbFile = documentDir?.path + dbFileName

        return Room.databaseBuilder<NewkotlDatabase>(
            dbFile,
        ).setDriver(androidx.sqlite.driver.bundled.BundledSQLiteDriver())
            .setQueryCoroutineContext(Dispatchers.IO)
            .fallbackToDestructiveMigration(
                dropAllTables = true
            )
            .build()
    }
}