package com.ansea.finance.data.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.ansea.finance.data.entity.Abono;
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
public final class AbonoDao_Impl implements AbonoDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Abono> __insertionAdapterOfAbono;

  private final EntityDeletionOrUpdateAdapter<Abono> __deletionAdapterOfAbono;

  private final EntityDeletionOrUpdateAdapter<Abono> __updateAdapterOfAbono;

  public AbonoDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfAbono = new EntityInsertionAdapter<Abono>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `abono` (`id`,`id_deudor`,`valor_abono`,`fecha`) VALUES (nullif(?, 0),?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Abono entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getIdDeudor());
        statement.bindLong(3, entity.getValorAbono());
        statement.bindLong(4, entity.getFecha());
      }
    };
    this.__deletionAdapterOfAbono = new EntityDeletionOrUpdateAdapter<Abono>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `abono` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Abono entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfAbono = new EntityDeletionOrUpdateAdapter<Abono>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `abono` SET `id` = ?,`id_deudor` = ?,`valor_abono` = ?,`fecha` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Abono entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getIdDeudor());
        statement.bindLong(3, entity.getValorAbono());
        statement.bindLong(4, entity.getFecha());
        statement.bindLong(5, entity.getId());
      }
    };
  }

  @Override
  public Object insertAll(final List<Abono> abonos, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfAbono.insert(abonos);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insert(final Abono abono, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfAbono.insertAndReturnId(abono);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final Abono abono, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfAbono.handle(abono);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final Abono abono, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfAbono.handle(abono);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<Abono>> getAbonosByDeudor(final long deudorId) {
    final String _sql = "SELECT * FROM abono WHERE id_deudor = ? ORDER BY fecha DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, deudorId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"abono"}, new Callable<List<Abono>>() {
      @Override
      @NonNull
      public List<Abono> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfIdDeudor = CursorUtil.getColumnIndexOrThrow(_cursor, "id_deudor");
          final int _cursorIndexOfValorAbono = CursorUtil.getColumnIndexOrThrow(_cursor, "valor_abono");
          final int _cursorIndexOfFecha = CursorUtil.getColumnIndexOrThrow(_cursor, "fecha");
          final List<Abono> _result = new ArrayList<Abono>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Abono _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpIdDeudor;
            _tmpIdDeudor = _cursor.getLong(_cursorIndexOfIdDeudor);
            final long _tmpValorAbono;
            _tmpValorAbono = _cursor.getLong(_cursorIndexOfValorAbono);
            final long _tmpFecha;
            _tmpFecha = _cursor.getLong(_cursorIndexOfFecha);
            _item = new Abono(_tmpId,_tmpIdDeudor,_tmpValorAbono,_tmpFecha);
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
  public Object getTotalAbonosByDeudor(final long deudorId,
      final Continuation<? super Long> $completion) {
    final String _sql = "SELECT SUM(valor_abono) FROM abono WHERE id_deudor = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, deudorId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Long>() {
      @Override
      @Nullable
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
