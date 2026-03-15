package com.ansea.finance

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.ansea.finance.R
import com.ansea.finance.data.dao.AppDatabase
import com.ansea.finance.data.repository.FinanceRepository
import com.ansea.finance.databinding.ActivityMainBinding
import com.ansea.finance.ui.adapter.CarteraAdapter
import com.ansea.finance.ui.viewmodel.FinanceViewModel
import com.ansea.finance.ui.viewmodel.FinanceViewModelFactory
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: CarteraAdapter
    
    private val viewModel: FinanceViewModel by viewModels {
        val database = AppDatabase.getDatabase(applicationContext)
        val repository = FinanceRepository(
            database.deudorDao(),
            database.deudaItemDao(),
            database.abonoDao(),
            database.movimientoCajaDao()
        )
        FinanceViewModelFactory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupRecyclerView()
        setupFab()
        observeData()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
    }

    private fun setupRecyclerView() {
        adapter = CarteraAdapter { deudorConSaldo ->
            // Al hacer clic en un deudor, mostrar detalles
            Toast.makeText(
                this,
                "Deudor: ${deudorConSaldo.deudor.nombreCompleto}",
                Toast.LENGTH_SHORT
            ).show()
        }

        binding.recyclerViewCartera.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = this@MainActivity.adapter
        }
    }

    private fun setupFab() {
        binding.fabAddDeudor.setOnClickListener {
            showAddDeudorDialog()
        }
    }

    private fun observeData() {
        viewModel.carteraActiva.observe(this) { cartera ->
            adapter.submitList(cartera)
        }
    }

    private fun showAddDeudorDialog() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_add_deudor, null)
        val etNombre = dialogView.findViewById<TextInputEditText>(R.id.etNombreDeudor)

        AlertDialog.Builder(this)
            .setTitle("Agregar Deudor")
            .setView(dialogView)
            .setPositiveButton("Agregar") { _, _ ->
                val nombre = etNombre.text.toString().trim()
                if (nombre.isNotEmpty()) {
                    viewModel.insertDeudor(nombre)
                    Toast.makeText(this, "Deudor agregado", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "Ingrese un nombre", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}
