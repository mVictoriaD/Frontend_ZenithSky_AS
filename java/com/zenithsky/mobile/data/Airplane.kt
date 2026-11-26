package com.zenithsky.mobile.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "airplanes")
data class Airplane(
    @PrimaryKey val airplaneId: Int,
    val capacity: Int,
    val typeId: Int,
    val typeIdentifier: String,
    val airlineId: Int,
    val airlineIata: String,
    val airlineName: String
)
