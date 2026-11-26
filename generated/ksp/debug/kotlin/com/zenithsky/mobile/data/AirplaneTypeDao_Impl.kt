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
public class AirplaneTypeDao_Impl(
  __db: RoomDatabase,
) : AirplaneTypeDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfAirplaneType: EntityInsertAdapter<AirplaneType>
  init {
    this.__db = __db
    this.__insertAdapterOfAirplaneType = object : EntityInsertAdapter<AirplaneType>() {
      protected override fun createQuery(): String = "INSERT OR REPLACE INTO `airplane_types` (`typeId`,`identifier`,`description`) VALUES (?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: AirplaneType) {
        statement.bindLong(1, entity.typeId.toLong())
        statement.bindText(2, entity.identifier)
        statement.bindText(3, entity.description)
      }
    }
  }

  public override suspend fun insertAll(items: List<AirplaneType>): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfAirplaneType.insert(_connection, items)
  }

  public override suspend fun replaceAll(items: List<AirplaneType>): Unit = performInTransactionSuspending(__db) {
    super@AirplaneTypeDao_Impl.replaceAll(items)
  }

  public override fun getAll(): Flow<List<AirplaneType>> {
    val _sql: String = "SELECT * FROM airplane_types ORDER BY identifier"
    return createFlow(__db, false, arrayOf("airplane_types")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfTypeId: Int = getColumnIndexOrThrow(_stmt, "typeId")
        val _columnIndexOfIdentifier: Int = getColumnIndexOrThrow(_stmt, "identifier")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _result: MutableList<AirplaneType> = mutableListOf()
        while (_stmt.step()) {
          val _item: AirplaneType
          val _tmpTypeId: Int
          _tmpTypeId = _stmt.getLong(_columnIndexOfTypeId).toInt()
          val _tmpIdentifier: String
          _tmpIdentifier = _stmt.getText(_columnIndexOfIdentifier)
          val _tmpDescription: String
          _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          _item = AirplaneType(_tmpTypeId,_tmpIdentifier,_tmpDescription)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun deleteAll() {
    val _sql: String = "DELETE FROM airplane_types"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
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
