package com.ansea.finance.data.dao;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile DeudorDao _deudorDao;

  private volatile DeudaItemDao _deudaItemDao;

  private volatile AbonoDao _abonoDao;

  private volatile MovimientoCajaDao _movimientoCajaDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `deudor` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `nombre_completo` TEXT NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `deuda_item` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `id_deudor` INTEGER NOT NULL, `descripcion` TEXT NOT NULL, `valor_inicial` INTEGER NOT NULL, `fecha` INTEGER NOT NULL, FOREIGN KEY(`id_deudor`) REFERENCES `deudor`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_deuda_item_id_deudor` ON `deuda_item` (`id_deudor`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `abono` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `id_deudor` INTEGER NOT NULL, `valor_abono` INTEGER NOT NULL, `fecha` INTEGER NOT NULL, FOREIGN KEY(`id_deudor`) REFERENCES `deudor`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_abono_id_deudor` ON `abono` (`id_deudor`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `movimiento_caja` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `tipo` TEXT NOT NULL, `concepto` TEXT NOT NULL, `valor` INTEGER NOT NULL, `fecha` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'cb1ec4e26355d5ff8c2cf1b611f455e6')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `deudor`");
        db.execSQL("DROP TABLE IF EXISTS `deuda_item`");
        db.execSQL("DROP TABLE IF EXISTS `abono`");
        db.execSQL("DROP TABLE IF EXISTS `movimiento_caja`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        db.execSQL("PRAGMA foreign_keys = ON");
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsDeudor = new HashMap<String, TableInfo.Column>(2);
        _columnsDeudor.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDeudor.put("nombre_completo", new TableInfo.Column("nombre_completo", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysDeudor = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesDeudor = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoDeudor = new TableInfo("deudor", _columnsDeudor, _foreignKeysDeudor, _indicesDeudor);
        final TableInfo _existingDeudor = TableInfo.read(db, "deudor");
        if (!_infoDeudor.equals(_existingDeudor)) {
          return new RoomOpenHelper.ValidationResult(false, "deudor(com.ansea.finance.data.entity.Deudor).\n"
                  + " Expected:\n" + _infoDeudor + "\n"
                  + " Found:\n" + _existingDeudor);
        }
        final HashMap<String, TableInfo.Column> _columnsDeudaItem = new HashMap<String, TableInfo.Column>(5);
        _columnsDeudaItem.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDeudaItem.put("id_deudor", new TableInfo.Column("id_deudor", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDeudaItem.put("descripcion", new TableInfo.Column("descripcion", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDeudaItem.put("valor_inicial", new TableInfo.Column("valor_inicial", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDeudaItem.put("fecha", new TableInfo.Column("fecha", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysDeudaItem = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysDeudaItem.add(new TableInfo.ForeignKey("deudor", "CASCADE", "NO ACTION", Arrays.asList("id_deudor"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesDeudaItem = new HashSet<TableInfo.Index>(1);
        _indicesDeudaItem.add(new TableInfo.Index("index_deuda_item_id_deudor", false, Arrays.asList("id_deudor"), Arrays.asList("ASC")));
        final TableInfo _infoDeudaItem = new TableInfo("deuda_item", _columnsDeudaItem, _foreignKeysDeudaItem, _indicesDeudaItem);
        final TableInfo _existingDeudaItem = TableInfo.read(db, "deuda_item");
        if (!_infoDeudaItem.equals(_existingDeudaItem)) {
          return new RoomOpenHelper.ValidationResult(false, "deuda_item(com.ansea.finance.data.entity.DeudaItem).\n"
                  + " Expected:\n" + _infoDeudaItem + "\n"
                  + " Found:\n" + _existingDeudaItem);
        }
        final HashMap<String, TableInfo.Column> _columnsAbono = new HashMap<String, TableInfo.Column>(4);
        _columnsAbono.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAbono.put("id_deudor", new TableInfo.Column("id_deudor", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAbono.put("valor_abono", new TableInfo.Column("valor_abono", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAbono.put("fecha", new TableInfo.Column("fecha", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysAbono = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysAbono.add(new TableInfo.ForeignKey("deudor", "CASCADE", "NO ACTION", Arrays.asList("id_deudor"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesAbono = new HashSet<TableInfo.Index>(1);
        _indicesAbono.add(new TableInfo.Index("index_abono_id_deudor", false, Arrays.asList("id_deudor"), Arrays.asList("ASC")));
        final TableInfo _infoAbono = new TableInfo("abono", _columnsAbono, _foreignKeysAbono, _indicesAbono);
        final TableInfo _existingAbono = TableInfo.read(db, "abono");
        if (!_infoAbono.equals(_existingAbono)) {
          return new RoomOpenHelper.ValidationResult(false, "abono(com.ansea.finance.data.entity.Abono).\n"
                  + " Expected:\n" + _infoAbono + "\n"
                  + " Found:\n" + _existingAbono);
        }
        final HashMap<String, TableInfo.Column> _columnsMovimientoCaja = new HashMap<String, TableInfo.Column>(5);
        _columnsMovimientoCaja.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMovimientoCaja.put("tipo", new TableInfo.Column("tipo", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMovimientoCaja.put("concepto", new TableInfo.Column("concepto", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMovimientoCaja.put("valor", new TableInfo.Column("valor", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMovimientoCaja.put("fecha", new TableInfo.Column("fecha", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysMovimientoCaja = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesMovimientoCaja = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoMovimientoCaja = new TableInfo("movimiento_caja", _columnsMovimientoCaja, _foreignKeysMovimientoCaja, _indicesMovimientoCaja);
        final TableInfo _existingMovimientoCaja = TableInfo.read(db, "movimiento_caja");
        if (!_infoMovimientoCaja.equals(_existingMovimientoCaja)) {
          return new RoomOpenHelper.ValidationResult(false, "movimiento_caja(com.ansea.finance.data.entity.MovimientoCaja).\n"
                  + " Expected:\n" + _infoMovimientoCaja + "\n"
                  + " Found:\n" + _existingMovimientoCaja);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "cb1ec4e26355d5ff8c2cf1b611f455e6", "88853209b77cab968e5e2b62b31219ff");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "deudor","deuda_item","abono","movimiento_caja");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    final boolean _supportsDeferForeignKeys = android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP;
    try {
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = FALSE");
      }
      super.beginTransaction();
      if (_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA defer_foreign_keys = TRUE");
      }
      _db.execSQL("DELETE FROM `deudor`");
      _db.execSQL("DELETE FROM `deuda_item`");
      _db.execSQL("DELETE FROM `abono`");
      _db.execSQL("DELETE FROM `movimiento_caja`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = TRUE");
      }
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(DeudorDao.class, DeudorDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(DeudaItemDao.class, DeudaItemDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(AbonoDao.class, AbonoDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(MovimientoCajaDao.class, MovimientoCajaDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public DeudorDao deudorDao() {
    if (_deudorDao != null) {
      return _deudorDao;
    } else {
      synchronized(this) {
        if(_deudorDao == null) {
          _deudorDao = new DeudorDao_Impl(this);
        }
        return _deudorDao;
      }
    }
  }

  @Override
  public DeudaItemDao deudaItemDao() {
    if (_deudaItemDao != null) {
      return _deudaItemDao;
    } else {
      synchronized(this) {
        if(_deudaItemDao == null) {
          _deudaItemDao = new DeudaItemDao_Impl(this);
        }
        return _deudaItemDao;
      }
    }
  }

  @Override
  public AbonoDao abonoDao() {
    if (_abonoDao != null) {
      return _abonoDao;
    } else {
      synchronized(this) {
        if(_abonoDao == null) {
          _abonoDao = new AbonoDao_Impl(this);
        }
        return _abonoDao;
      }
    }
  }

  @Override
  public MovimientoCajaDao movimientoCajaDao() {
    if (_movimientoCajaDao != null) {
      return _movimientoCajaDao;
    } else {
      synchronized(this) {
        if(_movimientoCajaDao == null) {
          _movimientoCajaDao = new MovimientoCajaDao_Impl(this);
        }
        return _movimientoCajaDao;
      }
    }
  }
}
