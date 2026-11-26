package com.zenithsky.mobile.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "airlines")
data class Airline(
    @PrimaryKey val airlineId: Int,
    val iata: String,
    val airlineName: String,
    val baseAirportId: Int,
    val baseAirportIata: String,
    val baseAirportIcao: String,
    val baseAirportName: String
)
