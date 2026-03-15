package com.ansea.finance.data.entity;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015"}, d2 = {"Lcom/ansea/finance/data/entity/DeudorConSaldo;", "", "deudor", "Lcom/ansea/finance/data/entity/Deudor;", "saldoPendiente", "", "(Lcom/ansea/finance/data/entity/Deudor;J)V", "getDeudor", "()Lcom/ansea/finance/data/entity/Deudor;", "getSaldoPendiente", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_debug"})
public final class DeudorConSaldo {
    @androidx.room.Embedded()
    @org.jetbrains.annotations.NotNull()
    private final com.ansea.finance.data.entity.Deudor deudor = null;
    @androidx.room.ColumnInfo(name = "saldo_pendiente")
    private final long saldoPendiente = 0L;
    
    public DeudorConSaldo(@org.jetbrains.annotations.NotNull()
    com.ansea.finance.data.entity.Deudor deudor, long saldoPendiente) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.ansea.finance.data.entity.Deudor getDeudor() {
        return null;
    }
    
    public final long getSaldoPendiente() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.ansea.finance.data.entity.Deudor component1() {
        return null;
    }
    
    public final long component2() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.ansea.finance.data.entity.DeudorConSaldo copy(@org.jetbrains.annotations.NotNull()
    com.ansea.finance.data.entity.Deudor deudor, long saldoPendiente) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}