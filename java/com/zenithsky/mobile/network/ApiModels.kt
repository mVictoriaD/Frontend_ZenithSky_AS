package com.zenithsky.mobile.network

import com.google.gson.annotations.SerializedName

// DTOs de respuesta: representan el JSON que devuelve ZenithSky.API.
data class AirplaneDto(
    @SerializedName("airplaneId") val airplaneId: Int,
    @SerializedName("capacity") val capacity: Int,
    @SerializedName("type") val type: AirplaneTypeSummaryDto?,
    @SerializedName("airline") val airline: AirlineSummaryDto?
)

data class AirplaneTypeSummaryDto(
    @SerializedName("typeId") val typeId: Int,
    @SerializedName("identifier") val identifier: String,
    @SerializedName("description") val description: String?
)

data class AirlineSummaryDto(
    @SerializedName("airlineId") val airlineId: Int,
    @SerializedName("iata") val iata: String,
    @SerializedName("airlineName") val airlineName: String
)

data class AirlineDto(
    @SerializedName("airlineId") val airlineId: Int,
    @SerializedName("iata") val iata: String,
    @SerializedName("airlineName") val airlineName: String,
    @SerializedName("baseAirport") val baseAirport: AirportSummaryDto?
)

data class AirportSummaryDto(
    @SerializedName("airportId") val airportId: Int,
    @SerializedName("iata") val iata: String,
    @SerializedName("icao") val icao: String,
    @SerializedName("name") val name: String
)

data class AirplaneTypeDto(
    @SerializedName("typeId")
    val typeId: Int,

    @SerializedName("identifier")
    val identifier: String,

    @SerializedName("description")
    val description: String?
)

// DTOs de petición: coinciden con AirplaneRequestDto y AirlineRequestDto del backend.
data class AirplaneRequestDto(
    @SerializedName("capacity") val capacity: Int,
    @SerializedName("typeId") val typeId: Int,
    @SerializedName("airlineId") val airlineId: Int
)

data class AirlineRequestDto(
    @SerializedName("iata") val iata: String,
    @SerializedName("airlineName") val airlineName: String,
    @SerializedName("baseAirport") val baseAirport: Int
)
