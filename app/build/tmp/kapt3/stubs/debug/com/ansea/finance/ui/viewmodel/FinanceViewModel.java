package com.ansea.finance.ui.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010\u0014J\u000e\u0010\u0015\u001a\u00020\u0016H\u0086@\u00a2\u0006\u0002\u0010\u0017J\u000e\u0010\u0018\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010\u0017J \u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u00122\b\b\u0002\u0010\u001c\u001a\u00020\u0012J(\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00122\b\b\u0002\u0010\u001c\u001a\u00020\u0012J\u000e\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u001fJ(\u0010#\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\u00122\b\b\u0002\u0010\u001c\u001a\u00020\u0012R\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\n\u00a8\u0006\'"}, d2 = {"Lcom/ansea/finance/ui/viewmodel/FinanceViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/ansea/finance/data/repository/FinanceRepository;", "(Lcom/ansea/finance/data/repository/FinanceRepository;)V", "carteraActiva", "Landroidx/lifecycle/LiveData;", "", "Lcom/ansea/finance/data/entity/DeudorConSaldo;", "getCarteraActiva", "()Landroidx/lifecycle/LiveData;", "movimientos", "Lcom/ansea/finance/data/entity/MovimientoCaja;", "getMovimientos", "todosLosDeudores", "Lcom/ansea/finance/data/entity/Deudor;", "getTodosLosDeudores", "calcularSaldoPendiente", "", "deudorId", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getReporteGeneral", "Lcom/ansea/finance/ui/viewmodel/ReporteGeneral;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSaldoCaja", "insertAbono", "Lkotlinx/coroutines/Job;", "valorAbono", "fecha", "insertDeudaItem", "descripcion", "", "valorInicial", "insertDeudor", "nombreCompleto", "insertMovimientoCaja", "tipo", "concepto", "valor", "app_debug"})
public final class FinanceViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.ansea.finance.data.repository.FinanceRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.ansea.finance.data.entity.DeudorConSaldo>> carteraActiva = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.ansea.finance.data.entity.Deudor>> todosLosDeudores = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.ansea.finance.data.entity.MovimientoCaja>> movimientos = null;
    
    public FinanceViewModel(@org.jetbrains.annotations.NotNull()
    com.ansea.finance.data.repository.FinanceRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.ansea.finance.data.entity.DeudorConSaldo>> getCarteraActiva() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.ansea.finance.data.entity.Deudor>> getTodosLosDeudores() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.ansea.finance.data.entity.MovimientoCaja>> getMovimientos() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job insertDeudor(@org.jetbrains.annotations.NotNull()
    java.lang.String nombreCompleto) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object calcularSaldoPendiente(long deudorId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job insertDeudaItem(long deudorId, @org.jetbrains.annotations.NotNull()
    java.lang.String descripcion, long valorInicial, long fecha) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job insertAbono(long deudorId, long valorAbono, long fecha) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job insertMovimientoCaja(@org.jetbrains.annotations.NotNull()
    java.lang.String tipo, @org.jetbrains.annotations.NotNull()
    java.lang.String concepto, long valor, long fecha) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getSaldoCaja(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getReporteGeneral(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.ansea.finance.ui.viewmodel.ReporteGeneral> $completion) {
        return null;
    }
}