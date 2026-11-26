package com.zenithsky.mobile.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [Airplane::class, Airline::class, AirplaneType::class],
    version = 1,
    exportSchema = false
)
abstract class ZenithDatabase : RoomDatabase() {
    abstract fun airplaneDao(): AirplaneDao
    abstract fun airlineDao(): AirlineDao
    abstract fun airplaneTypeDao(): AirplaneTypeDao

    companion object {
        const val DB_NAME = "ZenithSky.db"

        @Volatile
        private var INSTANCE: ZenithDatabase? = null

        fun getDatabase(context: Context): ZenithDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ZenithDatabase::class.java,
                    DB_NAME
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
