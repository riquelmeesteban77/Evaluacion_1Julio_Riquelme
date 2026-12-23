package com.example.evaluacion_1julio_riquelme

import android.os.Bundle
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.doAfterTextChanged
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var cuentaMesa: CuentaMesa
    private lateinit var pastelItem: ItemMesa
    private lateinit var cazuelaItem: ItemMesa

    private lateinit var etCantidadPastel: EditText
    private lateinit var etCantidadCazuela: EditText
    private lateinit var tvSubtotalPastel: TextView
    private lateinit var tvSubtotalCazuela: TextView
    private lateinit var tvTotalComida: TextView
    private lateinit var swPropina: Switch
    private lateinit var tvTotalPropina: TextView
    private lateinit var tvTotalFinal: TextView

    private val formatoCLP: NumberFormat by lazy {
        NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CL")).apply {
            maximumFractionDigits = 0
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left + v.paddingLeft,
                systemBars.top + v.paddingTop,
                systemBars.right + v.paddingRight,
                systemBars.bottom + v.paddingBottom
            )
            insets
        }

        enlazarVistas()
        inicializarCuenta()
        configurarEventos()
        actualizarVista()
    }

    private fun enlazarVistas() {
        etCantidadPastel = findViewById(R.id.etCantidadPastel)
        etCantidadCazuela = findViewById(R.id.etCantidadCazuela)
        tvSubtotalPastel = findViewById(R.id.tvSubtotalPastel)
        tvSubtotalCazuela = findViewById(R.id.tvSubtotalCazuela)
        tvTotalComida = findViewById(R.id.tvTotalComida)
        swPropina = findViewById(R.id.swPropina)
        tvTotalPropina = findViewById(R.id.tvTotalPropina)
        tvTotalFinal = findViewById(R.id.tvTotalFinal)
    }

    private fun inicializarCuenta() {
        val pastelMenu = ItemMenu(nombre = "Pastel de Choclo", precio = "12000")
        val cazuelaMenu = ItemMenu(nombre = "Cazuela", precio = "10000")

        pastelItem = ItemMesa(cantidad = 3, itemMenu = pastelMenu)
        cazuelaItem = ItemMesa(cantidad = 1, itemMenu = cazuelaMenu)

        cuentaMesa = CuentaMesa(mesa = 1).apply {
            agregarItem(pastelItem)
            agregarItem(cazuelaItem)
            aceptaPropina = swPropina.isChecked
        }

        etCantidadPastel.setText(pastelItem.cantidad.toString())
        etCantidadCazuela.setText(cazuelaItem.cantidad.toString())
    }

    private fun configurarEventos() {
        etCantidadPastel.doAfterTextChanged { texto ->
            pastelItem.cantidad = texto?.toString()?.toIntOrNull() ?: 0
            actualizarVista()
        }

        etCantidadCazuela.doAfterTextChanged { texto ->
            cazuelaItem.cantidad = texto?.toString()?.toIntOrNull() ?: 0
            actualizarVista()
        }

        swPropina.setOnCheckedChangeListener { _, isChecked ->
            cuentaMesa.aceptaPropina = isChecked
            actualizarVista()
        }
    }

    private fun actualizarVista() {
        tvSubtotalPastel.text = formatoCLP.format(pastelItem.calcularSubtotal())
        tvSubtotalCazuela.text = formatoCLP.format(cazuelaItem.calcularSubtotal())
        tvTotalComida.text = formatoCLP.format(cuentaMesa.calcularTotalSinPropina())
        tvTotalPropina.text = formatoCLP.format(cuentaMesa.calcularPropina())
        tvTotalFinal.text = formatoCLP.format(cuentaMesa.calcularTotalConPropina())
    }
}