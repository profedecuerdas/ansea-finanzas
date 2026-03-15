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
import com.ansea.finance.data.entity.Deudor;
import com.ansea.finance.data.entity.DeudorConSaldo;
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
public final class DeudorDao_Impl implements DeudorDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Deudor> __insertionAdapterOfDeudor;

  private final EntityDeletionOrUpdateAdapter<Deudor> __deletionAdapterOfDeudor;

  private final EntityDeletionOrUpdateAdapter<Deudor> __updateAdapterOfDeudor;

  public DeudorDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfDeudor = new EntityInsertionAdapter<Deudor>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `deudor` (`id`,`nombre_completo`) VALUES (nullif(?, 0),?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Deudor entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getNombreCompleto() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getNombreCompleto());
        }
      }
    };
    this.__deletionAdapterOfDeudor = new EntityDeletionOrUpdateAdapter<Deudor>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `deudor` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Deudor entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfDeudor = new EntityDeletionOrUpdateAdapter<Deudor>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `deudor` SET `id` = ?,`nombre_completo` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Deudor entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getNombreCompleto() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getNombreCompleto());
        }
        statement.bindLong(3, entity.getId());
      }
    };
  }

  @Override
  public Object insertAll(final List<Deudor> deudores,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfDeudor.insert(deudores);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insert(final Deudor deudor, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfDeudor.insertAndReturnId(deudor);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final Deudor deudor, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfDeudor.handle(deudor);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final Deudor deudor, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfDeudor.handle(deudor);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<Deudor>> getAllDeudores() {
    final String _sql = "SELECT * FROM deudor ORDER BY nombre_completo ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"deudor"}, new Callable<List<Deudor>>() {
      @Override
      @NonNull
      public List<Deudor> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfNombreCompleto = CursorUtil.getColumnIndexOrThrow(_cursor, "nombre_completo");
          final List<Deudor> _result = new ArrayList<Deudor>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Deudor _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpNombreCompleto;
            if (_cursor.isNull(_cursorIndexOfNombreCompleto)) {
              _tmpNombreCompleto = null;
            } else {
              _tmpNombreCompleto = _cursor.getString(_cursorIndexOfNombreCompleto);
            }
            _item = new Deudor(_tmpId,_tmpNombreCompleto);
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
  public Object getDeudorById(final long id, final Continuation<? super Deudor> $completion) {
    final String _sql = "SELECT * FROM deudor WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Deudor>() {
      @Override
      @Nullable
      public Deudor call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfNombreCompleto = CursorUtil.getColumnIndexOrThrow(_cursor, "nombre_completo");
          final Deudor _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpNombreCompleto;
            if (_cursor.isNull(_cursorIndexOfNombreCompleto)) {
              _tmpNombreCompleto = null;
            } else {
              _tmpNombreCompleto = _cursor.getString(_cursorIndexOfNombreCompleto);
            }
            _result = new Deudor(_tmpId,_tmpNombreCompleto);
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

  @Override
  public Flow<List<DeudorConSaldo>> getCarteraActiva() {
    final String _sql = "\n"
            + "        SELECT d.*, \n"
            + "        0 AS saldo_pendiente \n"
            + "        FROM deudor d \n"
            + "        ORDER BY nombre_completo ASC\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"deudor"}, new Callable<List<DeudorConSaldo>>() {
      @Override
      @NonNull
      public List<DeudorConSaldo> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfNombreCompleto = CursorUtil.getColumnIndexOrThrow(_cursor, "nombre_completo");
          final int _cursorIndexOfSaldoPendiente = CursorUtil.getColumnIndexOrThrow(_cursor, "saldo_pendiente");
          final List<DeudorConSaldo> _result = new ArrayList<DeudorConSaldo>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final DeudorConSaldo _item;
            final long _tmpSaldoPendiente;
            _tmpSaldoPendiente = _cursor.getLong(_cursorIndexOfSaldoPendiente);
            final Deudor _tmpDeudor;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpNombreCompleto;
            if (_cursor.isNull(_cursorIndexOfNombreCompleto)) {
              _tmpNombreCompleto = null;
            } else {
              _tmpNombreCompleto = _cursor.getString(_cursorIndexOfNombreCompleto);
            }
            _tmpDeudor = new Deudor(_tmpId,_tmpNombreCompleto);
            _item = new DeudorConSaldo(_tmpDeudor,_tmpSaldoPendiente);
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
