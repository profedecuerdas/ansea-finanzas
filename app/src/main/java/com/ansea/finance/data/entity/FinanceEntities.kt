package com.ansea.finance.data.entity

import androidx.room.*

// ==================== ENTIDAD: DEUDOR ====================
@Entity(tableName = "deudor")
data class Deudor(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Long = 0,
    
    @ColumnInfo(name = "nombre_completo")
    val nombreCompleto: String
)

// ==================== ENTIDAD: DEUDA ITEM ====================
@Entity(
    tableName = "deuda_item",
    foreignKeys = [
        ForeignKey(
            entity = Deudor::class,
            parentColumns = ["id"],
            childColumns = ["id_deudor"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("id_deudor")]
)
data class DeudaItem(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Long = 0,
    
    @ColumnInfo(name = "id_deudor")
    val idDeudor: Long,
    
    @ColumnInfo(name = "descripcion")
    val descripcion: String,
    
    @ColumnInfo(name = "valor_inicial")
    val valorInicial: Long,
    
    @ColumnInfo(name = "fecha")
    val fecha: Long // Timestamp en milisegundos
)

// ==================== ENTIDAD: ABONO ====================
@Entity(
    tableName = "abono",
    foreignKeys = [
        ForeignKey(
            entity = Deudor::class,
            parentColumns = ["id"],
            childColumns = ["id_deudor"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("id_deudor")]
)
data class Abono(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Long = 0,
    
    @ColumnInfo(name = "id_deudor")
    val idDeudor: Long,
    
    @ColumnInfo(name = "valor_abono")
    val valorAbono: Long,
    
    @ColumnInfo(name = "fecha")
    val fecha: Long // Timestamp en milisegundos
)

// ==================== ENTIDAD: MOVIMIENTO CAJA ====================
@Entity(tableName = "movimiento_caja")
data class MovimientoCaja(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Long = 0,
    
    @ColumnInfo(name = "tipo")
    val tipo: String, // "INGRESO" o "EGRESO"
    
    @ColumnInfo(name = "concepto")
    val concepto: String,
    
    @ColumnInfo(name = "valor")
    val valor: Long,
    
    @ColumnInfo(name = "fecha")
    val fecha: Long // Timestamp en milisegundos
)

// ==================== DATA CLASS: DEUDOR CON SALDO ====================
// Usado para consultas que incluyen el cálculo del saldo
data class DeudorConSaldo(
    @Embedded val deudor: Deudor,
    @ColumnInfo(name = "saldo_pendiente")
    val saldoPendiente: Long
)
