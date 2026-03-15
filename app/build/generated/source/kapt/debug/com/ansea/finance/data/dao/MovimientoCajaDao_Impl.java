package com.ansea.finance.data.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.ansea.finance.data.entity.MovimientoCaja;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class MovimientoCajaDao_Impl implements MovimientoCajaDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<MovimientoCaja> __insertionAdapterOfMovimientoCaja;

  private final EntityDeletionOrUpdateAdapter<MovimientoCaja> __deletionAdapterOfMovimientoCaja;

  private final EntityDeletionOrUpdateAdapter<MovimientoCaja> __updateAdapterOfMovimientoCaja;

  public MovimientoCajaDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfMovimientoCaja = new EntityInsertionAdapter<MovimientoCaja>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `movimiento_caja` (`id`,`tipo`,`concepto`,`valor`,`fecha`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final MovimientoCaja entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getTipo() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getTipo());
        }
        if (entity.getConcepto() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getConcepto());
        }
        statement.bindLong(4, entity.getValor());
        statement.bindLong(5, entity.getFecha());
      }
    };
    this.__deletionAdapterOfMovimientoCaja = new EntityDeletionOrUpdateAdapter<MovimientoCaja>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `movimiento_caja` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final MovimientoCaja entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfMovimientoCaja = new EntityDeletionOrUpdateAdapter<MovimientoCaja>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `movimiento_caja` SET `id` = ?,`tipo` = ?,`concepto` = ?,`valor` = ?,`fecha` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final MovimientoCaja entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getTipo() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getTipo());
        }
        if (entity.getConcepto() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getConcepto());
        }
        statement.bindLong(4, entity.getValor());
        statement.bindLong(5, entity.getFecha());
        statement.bindLong(6, entity.getId());
      }
    };
  }

  @Override
  public Object insertAll(final List<MovimientoCaja> movimientos,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfMovimientoCaja.insert(movimientos);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insert(final MovimientoCaja movimiento,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfMovimientoCaja.insertAndReturnId(movimiento);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final MovimientoCaja movimiento,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfMovimientoCaja.handle(movimiento);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final MovimientoCaja movimiento,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfMovimientoCaja.handle(movimiento);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<MovimientoCaja>> getAllMovimientos() {
    final String _sql = "SELECT * FROM movimiento_caja ORDER BY fecha DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"movimiento_caja"}, new Callable<List<MovimientoCaja>>() {
      @Override
      @NonNull
      public List<MovimientoCaja> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTipo = CursorUtil.getColumnIndexOrThrow(_cursor, "tipo");
          final int _cursorIndexOfConcepto = CursorUtil.getColumnIndexOrThrow(_cursor, "concepto");
          final int _cursorIndexOfValor = CursorUtil.getColumnIndexOrThrow(_cursor, "valor");
          final int _cursorIndexOfFecha = CursorUtil.getColumnIndexOrThrow(_cursor, "fecha");
          final List<MovimientoCaja> _result = new ArrayList<MovimientoCaja>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final MovimientoCaja _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTipo;
            if (_cursor.isNull(_cursorIndexOfTipo)) {
              _tmpTipo = null;
            } else {
              _tmpTipo = _cursor.getString(_cursorIndexOfTipo);
            }
            final String _tmpConcepto;
            if (_cursor.isNull(_cursorIndexOfConcepto)) {
              _tmpConcepto = null;
            } else {
              _tmpConcepto = _cursor.getString(_cursorIndexOfConcepto);
            }
            final long _tmpValor;
            _tmpValor = _cursor.getLong(_cursorIndexOfValor);
            final long _tmpFecha;
            _tmpFecha = _cursor.getLong(_cursorIndexOfFecha);
            _item = new MovimientoCaja(_tmpId,_tmpTipo,_tmpConcepto,_tmpValor,_tmpFecha);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<MovimientoCaja>> getMovimientosByTipo(final String tipo) {
    final String _sql = "SELECT * FROM movimiento_caja WHERE tipo = ? ORDER BY fecha DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (tipo == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, tipo);
    }
    return CoroutinesRoom.createFlow(__db, false, new String[] {"movimiento_caja"}, new Callable<List<MovimientoCaja>>() {
      @Override
      @NonNull
      public List<MovimientoCaja> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTipo = CursorUtil.getColumnIndexOrThrow(_cursor, "tipo");
          final int _cursorIndexOfConcepto = CursorUtil.getColumnIndexOrThrow(_cursor, "concepto");
          final int _cursorIndexOfValor = CursorUtil.getColumnIndexOrThrow(_cursor, "valor");
          final int _cursorIndexOfFecha = CursorUtil.getColumnIndexOrThrow(_cursor, "fecha");
          final List<MovimientoCaja> _result = new ArrayList<MovimientoCaja>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final MovimientoCaja _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTipo;
            if (_cursor.isNull(_cursorIndexOfTipo)) {
              _tmpTipo = null;
            } else {
              _tmpTipo = _cursor.getString(_cursorIndexOfTipo);
            }
            final String _tmpConcepto;
            if (_cursor.isNull(_cursorIndexOfConcepto)) {
              _tmpConcepto = null;
            } else {
              _tmpConcepto = _cursor.getString(_cursorIndexOfConcepto);
            }
            final long _tmpValor;
            _tmpValor = _cursor.getLong(_cursorIndexOfValor);
            final long _tmpFecha;
            _tmpFecha = _cursor.getLong(_cursorIndexOfFecha);
            _item = new MovimientoCaja(_tmpId,_tmpTipo,_tmpConcepto,_tmpValor,_tmpFecha);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getSaldoCaja(final Continuation<? super Long> $completion) {
    final String _sql = "\n"
            + "        SELECT \n"
            + "        COALESCE(SUM(CASE WHEN tipo = 'INGRESO' THEN valor ELSE 0 END), 0) -\n"
            + "        COALESCE(SUM(CASE WHEN tipo = 'EGRESO' THEN valor ELSE 0 END), 0) AS saldo\n"
            + "        FROM movimiento_caja\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Long _result;
          if (_cursor.moveToFirst()) {
            final Long _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(0);
            }
            _result = _tmp;
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
