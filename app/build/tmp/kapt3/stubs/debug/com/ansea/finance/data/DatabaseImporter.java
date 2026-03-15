package com.ansea.finance.data;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002J\u000e\u0010\u000f\u001a\u00020\u0010H\u0082@\u00a2\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b8F\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"}, d2 = {"Lcom/ansea/finance/data/DatabaseImporter;", "", "context", "Landroid/content/Context;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "(Landroid/content/Context;Lkotlinx/coroutines/CoroutineScope;)V", "prepopulateCallback", "Landroidx/room/RoomDatabase$Callback;", "getPrepopulateCallback", "()Landroidx/room/RoomDatabase$Callback;", "dateToTimestamp", "", "dateStr", "", "importAllData", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseAbonos", "", "Lcom/ansea/finance/data/entity/Abono;", "resourceId", "", "parseDeudaItems", "Lcom/ansea/finance/data/entity/DeudaItem;", "parseDeudores", "Lcom/ansea/finance/data/entity/Deudor;", "parseMovimientosCaja", "Lcom/ansea/finance/data/entity/MovimientoCaja;", "app_debug"})
public final class DatabaseImporter {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.CoroutineScope scope = null;
    
    public DatabaseImporter(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    kotlinx.coroutines.CoroutineScope scope) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.room.RoomDatabase.Callback getPrepopulateCallback() {
        return null;
    }
    
    private final java.lang.Object importAllData(kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    private final java.util.List<com.ansea.finance.data.entity.Deudor> parseDeudores(int resourceId) {
        return null;
    }
    
    private final java.util.List<com.ansea.finance.data.entity.DeudaItem> parseDeudaItems(int resourceId) {
        return null;
    }
    
    private final java.util.List<com.ansea.finance.data.entity.Abono> parseAbonos(int resourceId) {
        return null;
    }
    
    private final java.util.List<com.ansea.finance.data.entity.MovimientoCaja> parseMovimientosCaja(int resourceId) {
        return null;
    }
    
    private final long dateToTimestamp(java.lang.String dateStr) {
        return 0L;
    }
}