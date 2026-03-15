package com.ansea.finance.data.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u000eJ\u001a\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00102\u0006\u0010\r\u001a\u00020\fJ\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00110\u0010J\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00110\u0010J\u0012\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00110\u0010J\u001a\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00110\u00102\u0006\u0010\r\u001a\u00020\fJ\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001c\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u000eJ\u000e\u0010\u001d\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u001eJ\u000e\u0010\u001f\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u001eJ\u000e\u0010 \u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u001eJ\u0016\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010#J\u0016\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u001aH\u0086@\u00a2\u0006\u0002\u0010&J\u0016\u0010\'\u001a\u00020\f2\u0006\u0010(\u001a\u00020\u0014H\u0086@\u00a2\u0006\u0002\u0010)J\u0016\u0010*\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u0016H\u0086@\u00a2\u0006\u0002\u0010,R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006-"}, d2 = {"Lcom/ansea/finance/data/repository/FinanceRepository;", "", "deudorDao", "Lcom/ansea/finance/data/dao/DeudorDao;", "deudaItemDao", "Lcom/ansea/finance/data/dao/DeudaItemDao;", "abonoDao", "Lcom/ansea/finance/data/dao/AbonoDao;", "movimientoCajaDao", "Lcom/ansea/finance/data/dao/MovimientoCajaDao;", "(Lcom/ansea/finance/data/dao/DeudorDao;Lcom/ansea/finance/data/dao/DeudaItemDao;Lcom/ansea/finance/data/dao/AbonoDao;Lcom/ansea/finance/data/dao/MovimientoCajaDao;)V", "calcularSaldoPendiente", "", "deudorId", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAbonosByDeudor", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/ansea/finance/data/entity/Abono;", "getAllDeudores", "Lcom/ansea/finance/data/entity/Deudor;", "getAllMovimientos", "Lcom/ansea/finance/data/entity/MovimientoCaja;", "getCarteraActiva", "Lcom/ansea/finance/data/entity/DeudorConSaldo;", "getDeudasByDeudor", "Lcom/ansea/finance/data/entity/DeudaItem;", "getDeudorById", "id", "getSaldoCaja", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTotalActivos", "getTotalCarteraPendiente", "insertAbono", "abono", "(Lcom/ansea/finance/data/entity/Abono;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertDeudaItem", "deudaItem", "(Lcom/ansea/finance/data/entity/DeudaItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertDeudor", "deudor", "(Lcom/ansea/finance/data/entity/Deudor;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertMovimientoCaja", "movimiento", "(Lcom/ansea/finance/data/entity/MovimientoCaja;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class FinanceRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.ansea.finance.data.dao.DeudorDao deudorDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.ansea.finance.data.dao.DeudaItemDao deudaItemDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.ansea.finance.data.dao.AbonoDao abonoDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.ansea.finance.data.dao.MovimientoCajaDao movimientoCajaDao = null;
    
    public FinanceRepository(@org.jetbrains.annotations.NotNull()
    com.ansea.finance.data.dao.DeudorDao deudorDao, @org.jetbrains.annotations.NotNull()
    com.ansea.finance.data.dao.DeudaItemDao deudaItemDao, @org.jetbrains.annotations.NotNull()
    com.ansea.finance.data.dao.AbonoDao abonoDao, @org.jetbrains.annotations.NotNull()
    com.ansea.finance.data.dao.MovimientoCajaDao movimientoCajaDao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.ansea.finance.data.entity.DeudorConSaldo>> getCarteraActiva() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.ansea.finance.data.entity.Deudor>> getAllDeudores() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object insertDeudor(@org.jetbrains.annotations.NotNull()
    com.ansea.finance.data.entity.Deudor deudor, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getDeudorById(long id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.ansea.finance.data.entity.Deudor> $completion) {
        return null;
    }
    
    /**
     * Calcula el saldo pendiente de un deudor específico
     * Saldo = Total Deudas - Total Abonos
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object calcularSaldoPendiente(long deudorId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object insertDeudaItem(@org.jetbrains.annotations.NotNull()
    com.ansea.finance.data.entity.DeudaItem deudaItem, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.ansea.finance.data.entity.DeudaItem>> getDeudasByDeudor(long deudorId) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object insertAbono(@org.jetbrains.annotations.NotNull()
    com.ansea.finance.data.entity.Abono abono, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.ansea.finance.data.entity.Abono>> getAbonosByDeudor(long deudorId) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object insertMovimientoCaja(@org.jetbrains.annotations.NotNull()
    com.ansea.finance.data.entity.MovimientoCaja movimiento, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.ansea.finance.data.entity.MovimientoCaja>> getAllMovimientos() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getSaldoCaja(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    /**
     * Calcula el total de cartera pendiente (suma de todos los saldos pendientes)
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getTotalCarteraPendiente(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    /**
     * Calcula el total de activos (Saldo en Caja + Cartera Pendiente)
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getTotalActivos(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
}