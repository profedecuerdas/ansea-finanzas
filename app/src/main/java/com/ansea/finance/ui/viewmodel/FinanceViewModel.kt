package com.ansea.finance.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.ansea.finance.data.entity.*
import com.ansea.finance.data.repository.FinanceRepository
import kotlinx.coroutines.launch

class FinanceViewModel(private val repository: FinanceRepository) : ViewModel() {
    
    // ==================== LIVE DATA ====================
    val carteraActiva = repository.getCarteraActiva().asLiveData()
    val todosLosDeudores = repository.getAllDeudores().asLiveData()
    val movimientos = repository.getAllMovimientos().asLiveData()
    
    // ==================== OPERACIONES DEUDOR ====================
    fun insertDeudor(nombreCompleto: String) = viewModelScope.launch {
        val deudor = Deudor(nombreCompleto = nombreCompleto)
        repository.insertDeudor(deudor)
    }
    
    suspend fun calcularSaldoPendiente(deudorId: Long): Long {
        return repository.calcularSaldoPendiente(deudorId)
    }
    
    // ==================== OPERACIONES DEUDA ====================
    fun insertDeudaItem(
        deudorId: Long,
        descripcion: String,
        valorInicial: Long,
        fecha: Long = System.currentTimeMillis()
    ) = viewModelScope.launch {
        val deudaItem = DeudaItem(
            idDeudor = deudorId,
            descripcion = descripcion,
            valorInicial = valorInicial,
            fecha = fecha
        )
        repository.insertDeudaItem(deudaItem)
    }
    
    // ==================== OPERACIONES ABONO ====================
    fun insertAbono(
        deudorId: Long,
        valorAbono: Long,
        fecha: Long = System.currentTimeMillis()
    ) = viewModelScope.launch {
        val abono = Abono(
            idDeudor = deudorId,
            valorAbono = valorAbono,
            fecha = fecha
        )
        repository.insertAbono(abono)
    }
    
    // ==================== OPERACIONES CAJA ====================
    fun insertMovimientoCaja(
        tipo: String,
        concepto: String,
        valor: Long,
        fecha: Long = System.currentTimeMillis()
    ) = viewModelScope.launch {
        val movimiento = MovimientoCaja(
            tipo = tipo,
            concepto = concepto,
            valor = valor,
            fecha = fecha
        )
        repository.insertMovimientoCaja(movimiento)
    }
    
    suspend fun getSaldoCaja(): Long {
        return repository.getSaldoCaja()
    }
    
    // ==================== DATOS PARA REPORTE ====================
    suspend fun getReporteGeneral(): ReporteGeneral {
        val saldoCaja = repository.getSaldoCaja()
        // Para obtener cartera total necesitamos sumar todos los saldos
        val cartera = carteraActiva.value?.sumOf { it.saldoPendiente } ?: 0L
        val totalActivos = saldoCaja + cartera
        
        return ReporteGeneral(
            saldoCaja = saldoCaja,
            carteraPendiente = cartera,
            totalActivos = totalActivos
        )
    }
}

// Data class para el reporte
data class ReporteGeneral(
    val saldoCaja: Long,
    val carteraPendiente: Long,
    val totalActivos: Long
)

// Factory para crear el ViewModel
class FinanceViewModelFactory(
    private val repository: FinanceRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(FinanceViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return FinanceViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
