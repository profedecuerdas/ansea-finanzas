package com.ansea.finance.data.dao;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\bH\'J\u001c\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\b2\u0006\u0010\u000b\u001a\u00020\fH\'J\u000e\u0010\r\u001a\u00020\u000eH\u00a7@\u00a2\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\u0011\u001a\u00020\u00032\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\tH\u00a7@\u00a2\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0015"}, d2 = {"Lcom/ansea/finance/data/dao/MovimientoCajaDao;", "", "delete", "", "movimiento", "Lcom/ansea/finance/data/entity/MovimientoCaja;", "(Lcom/ansea/finance/data/entity/MovimientoCaja;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllMovimientos", "Lkotlinx/coroutines/flow/Flow;", "", "getMovimientosByTipo", "tipo", "", "getSaldoCaja", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insert", "insertAll", "movimientos", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "app_debug"})
@androidx.room.Dao()
public abstract interface MovimientoCajaDao {
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertAll(@org.jetbrains.annotations.NotNull()
    java.util.List<com.ansea.finance.data.entity.MovimientoCaja> movimientos, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insert(@org.jetbrains.annotations.NotNull()
    com.ansea.finance.data.entity.MovimientoCaja movimiento, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object update(@org.jetbrains.annotations.NotNull()
    com.ansea.finance.data.entity.MovimientoCaja movimiento, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object delete(@org.jetbrains.annotations.NotNull()
    com.ansea.finance.data.entity.MovimientoCaja movimiento, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM movimiento_caja ORDER BY fecha DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.ansea.finance.data.entity.MovimientoCaja>> getAllMovimientos();
    
    @androidx.room.Query(value = "SELECT * FROM movimiento_caja WHERE tipo = :tipo ORDER BY fecha DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.ansea.finance.data.entity.MovimientoCaja>> getMovimientosByTipo(@org.jetbrains.annotations.NotNull()
    java.lang.String tipo);
    
    @androidx.room.Query(value = "\n        SELECT \n        COALESCE(SUM(CASE WHEN tipo = \'INGRESO\' THEN valor ELSE 0 END), 0) -\n        COALESCE(SUM(CASE WHEN tipo = \'EGRESO\' THEN valor ELSE 0 END), 0) AS saldo\n        FROM movimiento_caja\n    ")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getSaldoCaja(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
}