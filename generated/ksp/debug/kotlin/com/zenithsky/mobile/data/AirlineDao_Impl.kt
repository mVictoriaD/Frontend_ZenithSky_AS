package com.zenithsky.mobile.`data`

import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performInTransactionSuspending
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import javax.`annotation`.processing.Generated
import kotlin.Int
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class AirlineDao_Impl(
  __db: RoomDatabase,
) : AirlineDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfAirline: EntityInsertAdapter<Airline>
  init {
    this.__db = __db
    this.__insertAdapterOfAirline = object : EntityInsertAdapter<Airline>() {
      protected override fun createQuery(): String = "INSERT OR REPLACE INTO `airlines` (`airlineId`,`iata`,`airlineName`,`baseAirportId`,`baseAirportIata`,`baseAirportIcao`,`baseAirportName`) VALUES (?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: Airline) {
        statement.bindLong(1, entity.airlineId.toLong())
        statement.bindText(2, entity.iata)
        statement.bindText(3, entity.airlineName)
        statement.bindLong(4, entity.baseAirportId.toLong())
        statement.bindText(5, entity.baseAirportIata)
        statement.bindText(6, entity.baseAirportIcao)
        statement.bindText(7, entity.baseAirportName)
      }
    }
  }

  public override suspend fun insertAll(items: List<Airline>): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfAirline.insert(_connection, items)
  }

  public override suspend fun replaceAll(items: List<Airline>): Unit = performInTransactionSuspending(__db) {
    super@AirlineDao_Impl.replaceAll(items)
  }

  public override fun getAll(): Flow<List<Airline>> {
    val _sql: String = "SELECT * FROM airlines ORDER BY airlineName"
    return createFlow(__db, false, arrayOf("airlines")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfAirlineId: Int = getColumnIndexOrThrow(_stmt, "airlineId")
        val _columnIndexOfIata: Int = getColumnIndexOrThrow(_stmt, "iata")
        val _columnIndexOfAirlineName: Int = getColumnIndexOrThrow(_stmt, "airlineName")
        val _columnIndexOfBaseAirportId: Int = getColumnIndexOrThrow(_stmt, "baseAirportId")
        val _columnIndexOfBaseAirportIata: Int = getColumnIndexOrThrow(_stmt, "baseAirportIata")
        val _columnIndexOfBaseAirportIcao: Int = getColumnIndexOrThrow(_stmt, "baseAirportIcao")
        val _columnIndexOfBaseAirportName: Int = getColumnIndexOrThrow(_stmt, "baseAirportName")
        val _result: MutableList<Airline> = mutableListOf()
        while (_stmt.step()) {
          val _item: Airline
          val _tmpAirlineId: Int
          _tmpAirlineId = _stmt.getLong(_columnIndexOfAirlineId).toInt()
          val _tmpIata: String
          _tmpIata = _stmt.getText(_columnIndexOfIata)
          val _tmpAirlineName: String
          _tmpAirlineName = _stmt.getText(_columnIndexOfAirlineName)
          val _tmpBaseAirportId: Int
          _tmpBaseAirportId = _stmt.getLong(_columnIndexOfBaseAirportId).toInt()
          val _tmpBaseAirportIata: String
          _tmpBaseAirportIata = _stmt.getText(_columnIndexOfBaseAirportIata)
          val _tmpBaseAirportIcao: String
          _tmpBaseAirportIcao = _stmt.getText(_columnIndexOfBaseAirportIcao)
          val _tmpBaseAirportName: String
          _tmpBaseAirportName = _stmt.getText(_columnIndexOfBaseAirportName)
          _item = Airline(_tmpAirlineId,_tmpIata,_tmpAirlineName,_tmpBaseAirportId,_tmpBaseAirportIata,_tmpBaseAirportIcao,_tmpBaseAirportName)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun deleteAll() {
    val _sql: String = "DELETE FROM airlines"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun deleteById(id: Int) {
    val _sql: String = "DELETE FROM airlines WHERE airlineId = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, id.toLong())
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}
