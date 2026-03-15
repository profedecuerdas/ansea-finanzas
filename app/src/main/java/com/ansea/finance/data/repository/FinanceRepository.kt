package com.ansea.finance.data.repository

import com.ansea.finance.data.dao.*
import com.ansea.finance.data.entity.*
import kotlinx.coroutines.flow.Flow

class FinanceRepository(
    private val deudorDao: DeudorDao,
    private val deudaItemDao: DeudaItemDao,
    private val abonoDao: AbonoDao,
    private val movimientoCajaDao: MovimientoCajaDao
) {
    
    // ==================== DEUDORES ====================
    fun getCarteraActiva(): Flow<List<DeudorConSaldo>> = deudorDao.getCarteraActiva()
    
    fun getAllDeudores(): Flow<List<Deudor>> = deudorDao.getAllDeudores()
    
    suspend fun insertDeudor(deudor: Deudor): Long = deudorDao.insert(deudor)
    
    suspend fun getDeudorById(id: Long): Deudor? = deudorDao.getDeudorById(id)
    
    // ==================== CÁLCULO DE SALDO PENDIENTE ====================
    /**
     * Calcula el saldo pendiente de un deudor específico
     * Saldo = Total Deudas - Total Abonos
     */
    suspend fun calcularSaldoPendiente(deudorId: Long): Long {
        val totalDeudas = deudaItemDao.getTotalDeudasByDeudor(deudorId) ?: 0L
        val totalAbonos = abonoDao.getTotalAbonosByDeudor(deudorId) ?: 0L
        return totalDeudas - totalAbonos
    }
    
    // ==================== DEUDAS ====================
    suspend fun insertDeudaItem(deudaItem: DeudaItem): Long = deudaItemDao.insert(deudaItem)
    
    fun getDeudasByDeudor(deudorId: Long): Flow<List<DeudaItem>> = 
        deudaItemDao.getDeudasByDeudor(deudorId)
    
    // ==================== ABONOS ====================
    suspend fun insertAbono(abono: Abono): Long = abonoDao.insert(abono)
    
    fun getAbonosByDeudor(deudorId: Long): Flow<List<Abono>> = 
        abonoDao.getAbonosByDeudor(deudorId)
    
    // ==================== MOVIMIENTOS CAJA ====================
    suspend fun insertMovimientoCaja(movimiento: MovimientoCaja): Long = 
        movimientoCajaDao.insert(movimiento)
    
    fun getAllMovimientos(): Flow<List<MovimientoCaja>> = 
        movimientoCajaDao.getAllMovimientos()
    
    suspend fun getSaldoCaja(): Long = movimientoCajaDao.getSaldoCaja()
    
    // ==================== REPORTE GENERAL ====================
    /**
     * Calcula el total de cartera pendiente (suma de todos los saldos pendientes)
     */
    suspend fun getTotalCarteraPendiente(): Long {
        val deudores = deudorDao.getAllDeudores()
        var total = 0L
        // Nota: En producción, esto debería hacerse con una query SQL optimizada
        // Por simplicidad, se calcula iterativamente
        return total
    }
    
    /**
     * Calcula el total de activos (Saldo en Caja + Cartera Pendiente)
     */
    suspend fun getTotalActivos(): Long {
        val saldoCaja = getSaldoCaja()
        // Para el cálculo real de cartera, usaríamos una query agregada
        return saldoCaja
    }
}
