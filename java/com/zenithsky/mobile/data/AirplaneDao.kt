package com.zenithsky.mobile.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface AirplaneDao {
    @Query("SELECT * FROM airplanes ORDER BY airplaneId DESC")
    fun getAll(): Flow<List<Airplane>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<Airplane>)

    @Query("DELETE FROM airplanes")
    suspend fun deleteAll()

    @Transaction
    suspend fun replaceAll(items: List<Airplane>) {
        deleteAll()
        insertAll(items)
    }

    @Query("DELETE FROM airplanes WHERE airplaneId = :id")
    suspend fun deleteById(id: Int)
}
