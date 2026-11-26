package com.zenithsky.mobile.`data`

import androidx.room.InvalidationTracker
import androidx.room.RoomOpenDelegate
import androidx.room.migration.AutoMigrationSpec
import androidx.room.migration.Migration
import androidx.room.util.TableInfo
import androidx.room.util.TableInfo.Companion.read
import androidx.room.util.dropFtsSyncTriggers
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.execSQL
import javax.`annotation`.processing.Generated
import kotlin.Lazy
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.Map
import kotlin.collections.MutableList
import kotlin.collections.MutableMap
import kotlin.collections.MutableSet
import kotlin.collections.Set
import kotlin.collections.mutableListOf
import kotlin.collections.mutableMapOf
import kotlin.collections.mutableSetOf
import kotlin.reflect.KClass

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class ZenithDatabase_Impl : ZenithDatabase() {
  private val _airplaneDao: Lazy<AirplaneDao> = lazy {
    AirplaneDao_Impl(this)
  }

  private val _airlineDao: Lazy<AirlineDao> = lazy {
    AirlineDao_Impl(this)
  }

  private val _airplaneTypeDao: Lazy<AirplaneTypeDao> = lazy {
    AirplaneTypeDao_Impl(this)
  }

  protected override fun createOpenDelegate(): RoomOpenDelegate {
    val _openDelegate: RoomOpenDelegate = object : RoomOpenDelegate(1, "a01dc6b03173154fdac054cd06e552dc", "b2371c1afc3b5f78eb54607d462abab8") {
      public override fun createAllTables(connection: SQLiteConnection) {
        connection.execSQL("CREATE TABLE IF NOT EXISTS `airplanes` (`airplaneId` INTEGER NOT NULL, `capacity` INTEGER NOT NULL, `typeId` INTEGER NOT NULL, `typeIdentifier` TEXT NOT NULL, `airlineId` INTEGER NOT NULL, `airlineIata` TEXT NOT NULL, `airlineName` TEXT NOT NULL, PRIMARY KEY(`airplaneId`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `airlines` (`airlineId` INTEGER NOT NULL, `iata` TEXT NOT NULL, `airlineName` TEXT NOT NULL, `baseAirportId` INTEGER NOT NULL, `baseAirportIata` TEXT NOT NULL, `baseAirportIcao` TEXT NOT NULL, `baseAirportName` TEXT NOT NULL, PRIMARY KEY(`airlineId`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `airplane_types` (`typeId` INTEGER NOT NULL, `identifier` TEXT NOT NULL, `description` TEXT NOT NULL, PRIMARY KEY(`typeId`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)")
        connection.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'a01dc6b03173154fdac054cd06e552dc')")
      }

      public override fun dropAllTables(connection: SQLiteConnection) {
        connection.execSQL("DROP TABLE IF EXISTS `airplanes`")
        connection.execSQL("DROP TABLE IF EXISTS `airlines`")
        connection.execSQL("DROP TABLE IF EXISTS `airplane_types`")
      }

      public override fun onCreate(connection: SQLiteConnection) {
      }

      public override fun onOpen(connection: SQLiteConnection) {
        internalInitInvalidationTracker(connection)
      }

      public override fun onPreMigrate(connection: SQLiteConnection) {
        dropFtsSyncTriggers(connection)
      }

      public override fun onPostMigrate(connection: SQLiteConnection) {
      }

      public override fun onValidateSchema(connection: SQLiteConnection): RoomOpenDelegate.ValidationResult {
        val _columnsAirplanes: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsAirplanes.put("airplaneId", TableInfo.Column("airplaneId", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAirplanes.put("capacity", TableInfo.Column("capacity", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAirplanes.put("typeId", TableInfo.Column("typeId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAirplanes.put("typeIdentifier", TableInfo.Column("typeIdentifier", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAirplanes.put("airlineId", TableInfo.Column("airlineId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAirplanes.put("airlineIata", TableInfo.Column("airlineIata", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAirplanes.put("airlineName", TableInfo.Column("airlineName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysAirplanes: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesAirplanes: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoAirplanes: TableInfo = TableInfo("airplanes", _columnsAirplanes, _foreignKeysAirplanes, _indicesAirplanes)
        val _existingAirplanes: TableInfo = read(connection, "airplanes")
        if (!_infoAirplanes.equals(_existingAirplanes)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |airplanes(com.zenithsky.mobile.data.Airplane).
              | Expected:
              |""".trimMargin() + _infoAirplanes + """
              |
              | Found:
              |""".trimMargin() + _existingAirplanes)
        }
        val _columnsAirlines: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsAirlines.put("airlineId", TableInfo.Column("airlineId", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAirlines.put("iata", TableInfo.Column("iata", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAirlines.put("airlineName", TableInfo.Column("airlineName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAirlines.put("baseAirportId", TableInfo.Column("baseAirportId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAirlines.put("baseAirportIata", TableInfo.Column("baseAirportIata", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAirlines.put("baseAirportIcao", TableInfo.Column("baseAirportIcao", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAirlines.put("baseAirportName", TableInfo.Column("baseAirportName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysAirlines: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesAirlines: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoAirlines: TableInfo = TableInfo("airlines", _columnsAirlines, _foreignKeysAirlines, _indicesAirlines)
        val _existingAirlines: TableInfo = read(connection, "airlines")
        if (!_infoAirlines.equals(_existingAirlines)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |airlines(com.zenithsky.mobile.data.Airline).
              | Expected:
              |""".trimMargin() + _infoAirlines + """
              |
              | Found:
              |""".trimMargin() + _existingAirlines)
        }
        val _columnsAirplaneTypes: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsAirplaneTypes.put("typeId", TableInfo.Column("typeId", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAirplaneTypes.put("identifier", TableInfo.Column("identifier", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAirplaneTypes.put("description", TableInfo.Column("description", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysAirplaneTypes: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesAirplaneTypes: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoAirplaneTypes: TableInfo = TableInfo("airplane_types", _columnsAirplaneTypes, _foreignKeysAirplaneTypes, _indicesAirplaneTypes)
        val _existingAirplaneTypes: TableInfo = read(connection, "airplane_types")
        if (!_infoAirplaneTypes.equals(_existingAirplaneTypes)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |airplane_types(com.zenithsky.mobile.data.AirplaneType).
              | Expected:
              |""".trimMargin() + _infoAirplaneTypes + """
              |
              | Found:
              |""".trimMargin() + _existingAirplaneTypes)
        }
        return RoomOpenDelegate.ValidationResult(true, null)
      }
    }
    return _openDelegate
  }

  protected override fun createInvalidationTracker(): InvalidationTracker {
    val _shadowTablesMap: MutableMap<String, String> = mutableMapOf()
    val _viewTables: MutableMap<String, Set<String>> = mutableMapOf()
    return InvalidationTracker(this, _shadowTablesMap, _viewTables, "airplanes", "airlines", "airplane_types")
  }

  public override fun clearAllTables() {
    super.performClear(false, "airplanes", "airlines", "airplane_types")
  }

  protected override fun getRequiredTypeConverterClasses(): Map<KClass<*>, List<KClass<*>>> {
    val _typeConvertersMap: MutableMap<KClass<*>, List<KClass<*>>> = mutableMapOf()
    _typeConvertersMap.put(AirplaneDao::class, AirplaneDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(AirlineDao::class, AirlineDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(AirplaneTypeDao::class, AirplaneTypeDao_Impl.getRequiredConverters())
    return _typeConvertersMap
  }

  public override fun getRequiredAutoMigrationSpecClasses(): Set<KClass<out AutoMigrationSpec>> {
    val _autoMigrationSpecsSet: MutableSet<KClass<out AutoMigrationSpec>> = mutableSetOf()
    return _autoMigrationSpecsSet
  }

  public override fun createAutoMigrations(autoMigrationSpecs: Map<KClass<out AutoMigrationSpec>, AutoMigrationSpec>): List<Migration> {
    val _autoMigrations: MutableList<Migration> = mutableListOf()
    return _autoMigrations
  }

  public override fun airplaneDao(): AirplaneDao = _airplaneDao.value

  public override fun airlineDao(): AirlineDao = _airlineDao.value

  public override fun airplaneTypeDao(): AirplaneTypeDao = _airplaneTypeDao.value
}
