package com.ansea.finance.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.ansea.finance.R
import com.ansea.finance.data.dao.AppDatabase
import com.ansea.finance.data.repository.FinanceRepository
import com.ansea.finance.ui.viewmodel.FinanceViewModel
import com.ansea.finance.ui.viewmodel.FinanceViewModelFactory
import kotlinx.coroutines.launch
import java.text.NumberFormat
import java.util.*

class ReporteFragment : Fragment() {

    private lateinit var tvSaldoCaja: TextView
    private lateinit var tvCarteraPendiente: TextView
    private lateinit var tvTotalActivos: TextView

    private val viewModel: FinanceViewModel by viewModels {
        val database = AppDatabase.getDatabase(requireContext())
        val repository = FinanceRepository(
            database.deudorDao(),
            database.deudaItemDao(),
            database.abonoDao(),
            database.movimientoCajaDao()
        )
        FinanceViewModelFactory(repository)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_reporte, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        tvSaldoCaja = view.findViewById(R.id.tvSaldoCaja)
        tvCarteraPendiente = view.findViewById(R.id.tvCarteraPendiente)
        tvTotalActivos = view.findViewById(R.id.tvTotalActivos)

        loadReporteData()
    }

    private fun loadReporteData() {
        viewLifecycleOwner.lifecycleScope.launch {
            val reporte = viewModel.getReporteGeneral()
            
            tvSaldoCaja.text = formatCurrency(reporte.saldoCaja)
            tvCarteraPendiente.text = formatCurrency(reporte.carteraPendiente)
            tvTotalActivos.text = formatCurrency(reporte.totalActivos)
        }
    }

    private fun formatCurrency(amount: Long): String {
        val format = NumberFormat.getCurrencyInstance(Locale("es", "CO"))
        return format.format(amount)
    }

    override fun onResume() {
        super.onResume()
        // Recargar datos cuando el fragment vuelve a ser visible
        loadReporteData()
    }
}
