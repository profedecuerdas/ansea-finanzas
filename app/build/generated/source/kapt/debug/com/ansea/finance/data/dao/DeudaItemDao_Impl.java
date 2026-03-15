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
import com.ansea.finance.data.entity.DeudaItem;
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
public final class DeudaItemDao_Impl implements DeudaItemDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<DeudaItem> __insertionAdapterOfDeudaItem;

  private final EntityDeletionOrUpdateAdapter<DeudaItem> __deletionAdapterOfDeudaItem;

  private final EntityDeletionOrUpdateAdapter<DeudaItem> __updateAdapterOfDeudaItem;

  public DeudaItemDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfDeudaItem = new EntityInsertionAdapter<DeudaItem>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `deuda_item` (`id`,`id_deudor`,`descripcion`,`valor_inicial`,`fecha`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final DeudaItem entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getIdDeudor());
        if (entity.getDescripcion() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getDescripcion());
        }
        statement.bindLong(4, entity.getValorInicial());
        statement.bindLong(5, entity.getFecha());
      }
    };
    this.__deletionAdapterOfDeudaItem = new EntityDeletionOrUpdateAdapter<DeudaItem>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `deuda_item` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final DeudaItem entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfDeudaItem = new EntityDeletionOrUpdateAdapter<DeudaItem>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `deuda_item` SET `id` = ?,`id_deudor` = ?,`descripcion` = ?,`valor_inicial` = ?,`fecha` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final DeudaItem entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getIdDeudor());
        if (entity.getDescripcion() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getDescripcion());
        }
        statement.bindLong(4, entity.getValorInicial());
        statement.bindLong(5, entity.getFecha());
        statement.bindLong(6, entity.getId());
      }
    };
  }

  @Override
  public Object insertAll(final List<DeudaItem> deudaItems,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfDeudaItem.insert(deudaItems);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insert(final DeudaItem deudaItem, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfDeudaItem.insertAndReturnId(deudaItem);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final DeudaItem deudaItem, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfDeudaItem.handle(deudaItem);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final DeudaItem deudaItem, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfDeudaItem.handle(deudaItem);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<DeudaItem>> getDeudasByDeudor(final long deudorId) {
    final String _sql = "SELECT * FROM deuda_item WHERE id_deudor = ? ORDER BY fecha DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, deudorId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"deuda_item"}, new Callable<List<DeudaItem>>() {
      @Override
      @NonNull
      public List<DeudaItem> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfIdDeudor = CursorUtil.getColumnIndexOrThrow(_cursor, "id_deudor");
          final int _cursorIndexOfDescripcion = CursorUtil.getColumnIndexOrThrow(_cursor, "descripcion");
          final int _cursorIndexOfValorInicial = CursorUtil.getColumnIndexOrThrow(_cursor, "valor_inicial");
          final int _cursorIndexOfFecha = CursorUtil.getColumnIndexOrThrow(_cursor, "fecha");
          final List<DeudaItem> _result = new ArrayList<DeudaItem>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final DeudaItem _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpIdDeudor;
            _tmpIdDeudor = _cursor.getLong(_cursorIndexOfIdDeudor);
            final String _tmpDescripcion;
            if (_cursor.isNull(_cursorIndexOfDescripcion)) {
              _tmpDescripcion = null;
            } else {
              _tmpDescripcion = _cursor.getString(_cursorIndexOfDescripcion);
            }
            final long _tmpValorInicial;
            _tmpValorInicial = _cursor.getLong(_cursorIndexOfValorInicial);
            final long _tmpFecha;
            _tmpFecha = _cursor.getLong(_cursorIndexOfFecha);
            _item = new DeudaItem(_tmpId,_tmpIdDeudor,_tmpDescripcion,_tmpValorInicial,_tmpFecha);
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
  public Object getTotalDeudasByDeudor(final long deudorId,
      final Continuation<? super Long> $completion) {
    final String _sql = "SELECT SUM(valor_inicial) FROM deuda_item WHERE id_deudor = ?";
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
