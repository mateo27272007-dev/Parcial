package com.example.parcial_2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.pow

class MainActivity : AppCompatActivity() {

    private lateinit var etNumA: EditText
    private lateinit var etNumB: EditText
    private lateinit var tvResultado: TextView
    private lateinit var ivOperacion: ImageView

    private var operacionSeleccionada: String = ""
    private var valorA: Double = 0.0
    private var valorB: Double = 0.0
    private var resultadoCalculado: Double = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicialización de UI
        etNumA = findViewById(R.id.etNumA)
        etNumB = findViewById(R.id.etNumB)
        tvResultado = findViewById(R.id.tvResultado)
        ivOperacion = findViewById(R.id.ivOperacion)

        val btnPotencia: Button = findViewById(R.id.btnPotencia)
        val btnModulo: Button = findViewById(R.id.btnModulo)
        val btnMaximo: Button = findViewById(R.id.btnMaximo)
        val btnLimpiar: Button = findViewById(R.id.btnLimpiar)
        val btnVerDetalle: Button = findViewById(R.id.btnVerDetalle)

        // Eventos OnClickListener
        btnPotencia.setOnClickListener {
            if (validarEntradas()) {
                operacionSeleccionada = "POTENCIA"
                resultadoCalculado = valorA.pow(valorB)
                actualizarUI(R.drawable.ic_power)
            }
        }

        btnModulo.setOnClickListener {
            if (validarEntradas()) {
                if (valorB != 0.0) {
                    operacionSeleccionada = "MODULO"
                    resultadoCalculado = valorA % valorB
                    actualizarUI(R.drawable.ic_percent)
                } else {
                    Toast.makeText(this, "Número B no puede ser 0 para módulo", Toast.LENGTH_SHORT).show()
                }
            }
        }

        btnMaximo.setOnClickListener {
            if (validarEntradas()) {
                operacionSeleccionada = "MAXIMO"
                resultadoCalculado = if (valorA >= valorB) valorA else valorB
                actualizarUI(R.drawable.ic_max)
            }
        }

        btnLimpiar.setOnClickListener {
            etNumA.text.clear()
            etNumB.text.clear()
            tvResultado.text = "Resultado: "
            ivOperacion.setImageDrawable(null)
            operacionSeleccionada = ""
            valorA = 0.0
            valorB = 0.0
            resultadoCalculado = 0.0
        }

        btnVerDetalle.setOnClickListener {
            if (operacionSeleccionada.isNotEmpty()) {
                val intent = Intent(this, DetalleActivity::class.java).apply {
                    putExtra("Operacion", operacionSeleccionada)
                    putExtra("a", valorA)
                    putExtra("b", valorB)
                    putExtra("resultado", resultadoCalculado)
                }
                startActivity(intent)
            } else {
                Toast.makeText(this, "Realiza una operación primero", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun validarEntradas(): Boolean {
        val aStr = etNumA.text.toString()
        val bStr = etNumB.text.toString()

        if (aStr.isEmpty() || bStr.isEmpty()) {
            Toast.makeText(this, "Por favor ingresa ambos números", Toast.LENGTH_SHORT).show()
            return false
        }

        return try {
            valorA = aStr.toDouble()
            valorB = bStr.toDouble()
            true
        } catch (e: NumberFormatException) {
            Toast.makeText(this, "Entradas no válidas", Toast.LENGTH_SHORT).show()
            false
        }
    }

    private fun actualizarUI(resId: Int) {
        tvResultado.text = "Resultado: $resultadoCalculado"
        ivOperacion.setImageResource(resId)
    }
}
