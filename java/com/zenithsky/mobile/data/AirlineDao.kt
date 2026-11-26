package com.zenithsky.mobile.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface AirlineDao {
    @Query("SELECT * FROM airlines ORDER BY airlineName")
    fun getAll(): Flow<List<Airline>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<Airline>)

    @Query("DELETE FROM airlines")
    suspend fun deleteAll()

    @Transaction
    suspend fun replaceAll(items: List<Airline>) {
        deleteAll()
        insertAll(items)
    }

    @Query("DELETE FROM airlines WHERE airlineId = :id")
    suspend fun deleteById(id: Int)

}
