package com.zenithsky.mobile.network

import com.google.gson.JsonObject
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ZenithApi {
    // Aviones
    @GET("api/airplanes")
    suspend fun getAirplanes(): List<AirplaneDto>

    @GET("api/airplanes/{id}")
    suspend fun getAirplane(@Path("id") id: Int): AirplaneDto

    @POST("api/airplanes")
    suspend fun createAirplane(@Body request: AirplaneRequestDto): Response<JsonObject>

    @PUT("api/airplanes/{id}")
    suspend fun updateAirplane(
        @Path("id") id: Int,
        @Body request: AirplaneRequestDto
    ): Response<JsonObject>

    @DELETE("api/airplanes/{id}")
    suspend fun deleteAirplane(@Path("id") id: Int): Response<JsonObject>

    // Aerolíneas
    @GET("api/airlines")
    suspend fun getAirlines(): List<AirlineDto>

    @GET("api/airlines/{id}")
    suspend fun getAirline(@Path("id") id: Int): AirlineDto

    @POST("api/airlines")
    suspend fun createAirline(@Body request: AirlineRequestDto): Response<JsonObject>

    @PUT("api/airlines/{id}")
    suspend fun updateAirline(
        @Path("id") id: Int,
        @Body request: AirlineRequestDto
    ): Response<JsonObject>

    @DELETE("api/airlines/{id}")
    suspend fun deleteAirline(@Path("id") id: Int): Response<JsonObject>

    // Catálogo de tipos. Se consulta porque el backend se definió como catálogo.
    @GET("api/airplane-types")
    suspend fun getAirplaneTypes(): List<AirplaneTypeDto>
}
