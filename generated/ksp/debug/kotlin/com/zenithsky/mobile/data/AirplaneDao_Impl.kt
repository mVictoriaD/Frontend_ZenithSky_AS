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
public class AirplaneDao_Impl(
  __db: RoomDatabase,
) : AirplaneDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfAirplane: EntityInsertAdapter<Airplane>
  init {
    this.__db = __db
    this.__insertAdapterOfAirplane = object : EntityInsertAdapter<Airplane>() {
      protected override fun createQuery(): String = "INSERT OR REPLACE INTO `airplanes` (`airplaneId`,`capacity`,`typeId`,`typeIdentifier`,`airlineId`,`airlineIata`,`airlineName`) VALUES (?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: Airplane) {
        statement.bindLong(1, entity.airplaneId.toLong())
        statement.bindLong(2, entity.capacity.toLong())
        statement.bindLong(3, entity.typeId.toLong())
        statement.bindText(4, entity.typeIdentifier)
        statement.bindLong(5, entity.airlineId.toLong())
        statement.bindText(6, entity.airlineIata)
        statement.bindText(7, entity.airlineName)
      }
    }
  }

  public override suspend fun insertAll(items: List<Airplane>): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfAirplane.insert(_connection, items)
  }

  public override suspend fun replaceAll(items: List<Airplane>): Unit = performInTransactionSuspending(__db) {
    super@AirplaneDao_Impl.replaceAll(items)
  }

  public override fun getAll(): Flow<List<Airplane>> {
    val _sql: String = "SELECT * FROM airplanes ORDER BY airplaneId DESC"
    return createFlow(__db, false, arrayOf("airplanes")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfAirplaneId: Int = getColumnIndexOrThrow(_stmt, "airplaneId")
        val _columnIndexOfCapacity: Int = getColumnIndexOrThrow(_stmt, "capacity")
        val _columnIndexOfTypeId: Int = getColumnIndexOrThrow(_stmt, "typeId")
        val _columnIndexOfTypeIdentifier: Int = getColumnIndexOrThrow(_stmt, "typeIdentifier")
        val _columnIndexOfAirlineId: Int = getColumnIndexOrThrow(_stmt, "airlineId")
        val _columnIndexOfAirlineIata: Int = getColumnIndexOrThrow(_stmt, "airlineIata")
        val _columnIndexOfAirlineName: Int = getColumnIndexOrThrow(_stmt, "airlineName")
        val _result: MutableList<Airplane> = mutableListOf()
        while (_stmt.step()) {
          val _item: Airplane
          val _tmpAirplaneId: Int
          _tmpAirplaneId = _stmt.getLong(_columnIndexOfAirplaneId).toInt()
          val _tmpCapacity: Int
          _tmpCapacity = _stmt.getLong(_columnIndexOfCapacity).toInt()
          val _tmpTypeId: Int
          _tmpTypeId = _stmt.getLong(_columnIndexOfTypeId).toInt()
          val _tmpTypeIdentifier: String
          _tmpTypeIdentifier = _stmt.getText(_columnIndexOfTypeIdentifier)
          val _tmpAirlineId: Int
          _tmpAirlineId = _stmt.getLong(_columnIndexOfAirlineId).toInt()
          val _tmpAirlineIata: String
          _tmpAirlineIata = _stmt.getText(_columnIndexOfAirlineIata)
          val _tmpAirlineName: String
          _tmpAirlineName = _stmt.getText(_columnIndexOfAirlineName)
          _item = Airplane(_tmpAirplaneId,_tmpCapacity,_tmpTypeId,_tmpTypeIdentifier,_tmpAirlineId,_tmpAirlineIata,_tmpAirlineName)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun deleteAll() {
    val _sql: String = "DELETE FROM airplanes"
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
    val _sql: String = "DELETE FROM airplanes WHERE airplaneId = ?"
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
