package com.ansea.finance.data

import android.content.Context
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.ansea.finance.R
import com.ansea.finance.data.dao.AppDatabase
import com.ansea.finance.data.entity.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.io.BufferedReader
import java.io.InputStreamReader

class DatabaseImporter(private val context: Context, private val scope: CoroutineScope) {

    // CORRECCIÓN: Eliminamos la inicialización inmediata de 'db' aquí.
    // La obtendremos solo cuando sea seguro hacerlo (dentro del coroutine).

    val prepopulateCallback: RoomDatabase.Callback
        get() = object : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                // Ejecutamos la importación en el hilo de IO
                scope.launch(Dispatchers.IO) {
                    importAllData()
                }
            }
        }

    private suspend fun importAllData() {
        println("System.out: Iniciando prepopulación de la base de datos...")
        
        // CORRECCIÓN: Obtenemos la instancia de la base de datos AQUÍ, 
        // cuando ya es seguro porque onCreate ya ha sido llamado.
        val db = AppDatabase.getDatabase(context)
        
        // 1. Deudores
        val deudores = parseDeudores(R.raw.deudores_data)
        db.deudorDao().insertAll(deudores)
        println("System.out: Deudores importados: ${deudores.size}")

        // 2. Abonos
        val abonos = parseAbonos(R.raw.abonos_data)
        db.abonoDao().insertAll(abonos)
        println("System.out: Abonos importados: ${abonos.size}")

        // 3. Transacciones (Deuda Items)
        val transacciones = parseDeudaItems(R.raw.transacciones_data)
        db.deudaItemDao().insertAll(transacciones)
        println("System.out: Transacciones importadas: ${transacciones.size}")

        // 4. Caja (Movimientos de Caja)
        val movimientosCaja = parseMovimientosCaja(R.raw.caja_data)
        db.movimientoCajaDao().insertAll(movimientosCaja)
        println("System.out: Movimientos de Caja importados: ${movimientosCaja.size}")

        println("System.out: ✅ Prepopulación de la base de datos completada.")
    }

    // =========================================================================
    // PARSING: DEUDORES
    // =========================================================================
    private fun parseDeudores(resourceId: Int): List<Deudor> {
        val reader = BufferedReader(InputStreamReader(context.resources.openRawResource(resourceId)))
        return reader.lineSequence()
            .drop(1) 
            .filter { it.isNotBlank() }
            .map { line ->
                val tokens = line.split(',')
                Deudor(
                    id = tokens.getOrNull(0)?.toLongOrNull() ?: 0L,
                    nombreCompleto = tokens.getOrNull(2)?.trim() ?: "" 
                )
            }.toList()
    }

    // =========================================================================
    // PARSING: DEUDA ITEMS (TRANSACCIONES)
    // =========================================================================
    private fun parseDeudaItems(resourceId: Int): List<DeudaItem> {
        val reader = BufferedReader(InputStreamReader(context.resources.openRawResource(resourceId)))
        return reader.lineSequence()
            .drop(1)
            .filter { it.isNotBlank() }
            .map { line ->
                val tokens = line.split(',')
                DeudaItem(
                    id = tokens.getOrNull(0)?.toLongOrNull() ?: 0L,
                    idDeudor = tokens.getOrNull(1)?.toLongOrNull() ?: 0L,
                    descripcion = tokens.getOrNull(2)?.trim() ?: "N/A",
                    valorInicial = tokens.getOrNull(3)?.toFloatOrNull()?.toLong() ?: 0L,
                    fecha = System.currentTimeMillis()
                )
            }.toList()
    }
    
    // =========================================================================
    // PARSING: ABONOS
    // =========================================================================
    private fun parseAbonos(resourceId: Int): List<Abono> {
        val reader = BufferedReader(InputStreamReader(context.resources.openRawResource(resourceId)))
        return reader.lineSequence()
            .drop(1)
            .filter { it.isNotBlank() }
            .map { line ->
                val tokens = line.split(',')
                Abono(
                    id = tokens.getOrNull(0)?.toLongOrNull() ?: 0L,
                    idDeudor = tokens.getOrNull(1)?.toLongOrNull() ?: 0L,
                    valorAbono = tokens.getOrNull(3)?.toFloatOrNull()?.toLong() ?: 0L,
                    fecha = dateToTimestamp(tokens.getOrNull(4)?.trim())
                )
            }.toList()
    }
    
    // =========================================================================
    // PARSING: MOVIMIENTOS CAJA
    // =========================================================================
    private fun parseMovimientosCaja(resourceId: Int): List<MovimientoCaja> {
        val reader = BufferedReader(InputStreamReader(context.resources.openRawResource(resourceId)))
        return reader.lineSequence()
            .drop(1)
            .filter { it.isNotBlank() }
            .mapNotNull { line ->
                val tokens = line.split(',')
                val conceptoCSV = tokens.getOrNull(0)?.trim() ?: return@mapNotNull null
                val ingresoStr = tokens.getOrNull(1)?.trim()
                val egresoStr = tokens.getOrNull(2)?.trim()
                val fechaStr = tokens.getOrNull(3)?.trim()

                val valor: Long
                val tipo: String

                if (!ingresoStr.isNullOrBlank()) {
                    valor = ingresoStr.replace(".", "").replace(",", "").toLongOrNull() ?: return@mapNotNull null
                    tipo = "INGRESO"
                } else if (!egresoStr.isNullOrBlank()) {
                    valor = egresoStr.replace(".", "").replace(",", "").toLongOrNull() ?: return@mapNotNull null
                    tipo = "EGRESO"
                } else {
                    return@mapNotNull null
                }

                MovimientoCaja(
                    id = 0L, 
                    tipo = tipo, 
                    concepto = conceptoCSV,
                    valor = valor,
                    fecha = dateToTimestamp(fechaStr)
                )
            }.toList()
    }

    // =========================================================================
    // MÉTODO UTILITARIO PARA CONVERSIÓN DE FECHA
    // =========================================================================
    private fun dateToTimestamp(dateStr: String?): Long {
        if (dateStr.isNullOrBlank()) return System.currentTimeMillis()
        try {
            val format = java.text.SimpleDateFormat("dd/MM/yyyy", java.util.Locale.getDefault())
            format.isLenient = false
            return format.parse(dateStr)?.time ?: System.currentTimeMillis()
        } catch (e: Exception) {
            try {
                val formatAlt = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault())
                formatAlt.isLenient = false
                return formatAlt.parse(dateStr)?.time ?: System.currentTimeMillis()
            } catch (eAlt: Exception) {
                println("Error parsing date: $dateStr. Using current time. Error: ${e.message}")
                return System.currentTimeMillis()
            }
        }
    }
}
