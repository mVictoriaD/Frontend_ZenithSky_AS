package com.zenithsky.mobile.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface AirplaneTypeDao {
    @Query("SELECT * FROM airplane_types ORDER BY identifier")
    fun getAll(): Flow<List<AirplaneType>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<AirplaneType>)

    @Query("DELETE FROM airplane_types")
    suspend fun deleteAll()

    @Transaction
    suspend fun replaceAll(items: List<AirplaneType>) {
        deleteAll()
        insertAll(items)
    }
}
