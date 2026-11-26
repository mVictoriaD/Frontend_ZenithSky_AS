package com.zenithsky.mobile.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "airplane_types")
data class AirplaneType(
    @PrimaryKey val typeId: Int,
    val identifier: String,
    val description: String
)
