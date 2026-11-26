package com.zenithsky.mobile.repository

import android.content.Context
import com.zenithsky.mobile.data.Airplane
import com.zenithsky.mobile.data.Airline
import com.zenithsky.mobile.data.AirplaneType
import com.zenithsky.mobile.data.ZenithDatabase
import com.zenithsky.mobile.network.AirlineRequestDto
import com.zenithsky.mobile.network.AirplaneRequestDto
import com.zenithsky.mobile.network.RetrofitClient
import com.zenithsky.mobile.network.ZenithApi
import kotlinx.coroutines.flow.Flow
import retrofit2.Response

class ZenithRepository(
    private val api: ZenithApi,
    private val database: ZenithDatabase
) {
    val airplanes: Flow<List<Airplane>> = database.airplaneDao().getAll()
    val airlines: Flow<List<Airline>> = database.airlineDao().getAll()
    val airplaneTypes: Flow<List<AirplaneType>> = database.airplaneTypeDao().getAll()

    suspend fun refreshAirplanes() {
        val remote = api.getAirplanes().map { dto ->
            Airplane(
                airplaneId = dto.airplaneId,
                capacity = dto.capacity,
                typeId = dto.type?.typeId ?: 0,
                typeIdentifier = dto.type?.identifier ?: "Tipo no disponible",
                airlineId = dto.airline?.airlineId ?: 0,
                airlineIata = dto.airline?.iata ?: "--",
                airlineName = dto.airline?.airlineName ?: "Aerolínea no disponible"
            )
        }
        database.airplaneDao().replaceAll(remote)
    }

    suspend fun refreshAirlines() {
        val remote = api.getAirlines().map { dto ->
            val airport = dto.baseAirport
            Airline(
                airlineId = dto.airlineId,
                iata = dto.iata,
                airlineName = dto.airlineName,
                baseAirportId = airport?.airportId ?: 0,
                baseAirportIata = airport?.iata ?: "--",
                baseAirportIcao = airport?.icao ?: "--",
                baseAirportName = airport?.name ?: "Aeropuerto no disponible"
            )
        }
        database.airlineDao().replaceAll(remote)
    }


    suspend fun refreshAirplaneTypes() {
        val remote = api.getAirplaneTypes().map { dto ->
            AirplaneType(
                typeId = dto.typeId,
                identifier = dto.identifier,
                description = dto.description ?: "Sin descripción"
            )
        }

        database.airplaneTypeDao().replaceAll(remote)
    }
    suspend fun refreshCatalogs() {
        refreshAirlines()
        refreshAirplaneTypes()
    }
    suspend fun createAirplane(capacity: Int, typeId: Int, airlineId: Int) {
        api.createAirplane(AirplaneRequestDto(capacity, typeId, airlineId))
            .checkSuccess("Registrar avión")
        refreshAirplanes()
    }

    suspend fun updateAirplane(id: Int, capacity: Int, typeId: Int, airlineId: Int) {
        api.updateAirplane(id, AirplaneRequestDto(capacity, typeId, airlineId))
            .checkSuccess("Actualizar avión")
        refreshAirplanes()
    }

    suspend fun deleteAirplane(id: Int) {
        api.deleteAirplane(id).checkSuccess("Eliminar avión")
        database.airplaneDao().deleteById(id)
        refreshAirplanes()
    }

    suspend fun createAirline(iata: String, name: String, baseAirportId: Int) {
        api.createAirline(AirlineRequestDto(iata, name, baseAirportId))
            .checkSuccess("Registrar aerolínea")
        refreshAirlines()
    }

    suspend fun updateAirline(id: Int, iata: String, name: String, baseAirportId: Int) {
        api.updateAirline(id, AirlineRequestDto(iata, name, baseAirportId))
            .checkSuccess("Actualizar aerolínea")
        refreshAirlines()
    }

    suspend fun deleteAirline(id: Int) {
        api.deleteAirline(id).checkSuccess("Eliminar aerolínea")
        database.airlineDao().deleteById(id)
        refreshAirlines()
    }

    private fun <T> Response<T>.checkSuccess(operation: String) {
        if (!isSuccessful) {
            val detail = errorBody()?.string()?.takeIf { it.isNotBlank() }
            throw IllegalStateException(
                "$operation falló (HTTP ${code()}): ${detail ?: message()}"
            )
        }
    }

    companion object {
        fun create(context: Context): ZenithRepository {
            return ZenithRepository(
                api = RetrofitClient.api,
                database = ZenithDatabase.getDatabase(context)
            )
        }
    }
}
