package com.ansea.finance.data.dao

import androidx.room.*
import com.ansea.finance.data.entity.*
import kotlinx.coroutines.flow.Flow

// ==================== DAO: DEUDOR ====================
@Dao
interface DeudorDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(deudores: List<Deudor>)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(deudor: Deudor): Long
    
    @Update
    suspend fun update(deudor: Deudor)
    
    @Delete
    suspend fun delete(deudor: Deudor)
    
    @Query("SELECT * FROM deudor ORDER BY nombre_completo ASC")
    fun getAllDeudores(): Flow<List<Deudor>>
    
    @Query("SELECT * FROM deudor WHERE id = :id")
    suspend fun getDeudorById(id: Long): Deudor?
    
    // Consulta TEMPORAL para desbloquear la interfaz. Saldo = 0.
    @Query("""
        SELECT d.*, 
        0 AS saldo_pendiente 
        FROM deudor d 
        ORDER BY nombre_completo ASC
    """)
    fun getCarteraActiva(): Flow<List<DeudorConSaldo>>
}

// ==================== DAO: DEUDA ITEM ====================
@Dao
interface DeudaItemDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(deudaItems: List<DeudaItem>)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(deudaItem: DeudaItem): Long
    
    @Update
    suspend fun update(deudaItem: DeudaItem)
    
    @Delete
    suspend fun delete(deudaItem: DeudaItem)
    
    @Query("SELECT * FROM deuda_item WHERE id_deudor = :deudorId ORDER BY fecha DESC")
    fun getDeudasByDeudor(deudorId: Long): Flow<List<DeudaItem>>
    
    @Query("SELECT SUM(valor_inicial) FROM deuda_item WHERE id_deudor = :deudorId")
    suspend fun getTotalDeudasByDeudor(deudorId: Long): Long?
}

// ==================== DAO: ABONO ====================
@Dao
interface AbonoDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(abonos: List<Abono>)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(abono: Abono): Long
    
    @Update
    suspend fun update(abono: Abono)
    
    @Delete
    suspend fun delete(abono: Abono)
    
    @Query("SELECT * FROM abono WHERE id_deudor = :deudorId ORDER BY fecha DESC")
    fun getAbonosByDeudor(deudorId: Long): Flow<List<Abono>>
    
    @Query("SELECT SUM(valor_abono) FROM abono WHERE id_deudor = :deudorId")
    suspend fun getTotalAbonosByDeudor(deudorId: Long): Long?
}

// ==================== DAO: MOVIMIENTO CAJA ====================
@Dao
interface MovimientoCajaDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(movimientos: List<MovimientoCaja>)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(movimiento: MovimientoCaja): Long
    
    @Update
    suspend fun update(movimiento: MovimientoCaja)
    
    @Delete
    suspend fun delete(movimiento: MovimientoCaja)
    
    @Query("SELECT * FROM movimiento_caja ORDER BY fecha DESC")
    fun getAllMovimientos(): Flow<List<MovimientoCaja>>
    
    @Query("SELECT * FROM movimiento_caja WHERE tipo = :tipo ORDER BY fecha DESC")
    fun getMovimientosByTipo(tipo: String): Flow<List<MovimientoCaja>>
    
    @Query("""
        SELECT 
        COALESCE(SUM(CASE WHEN tipo = 'INGRESO' THEN valor ELSE 0 END), 0) -
        COALESCE(SUM(CASE WHEN tipo = 'EGRESO' THEN valor ELSE 0 END), 0) AS saldo
        FROM movimiento_caja
    """)
    suspend fun getSaldoCaja(): Long
}
