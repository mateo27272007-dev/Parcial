package com.example.parcial_2

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetalleActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle)

        val tvOperacion: TextView = findViewById(R.id.tvDetalleOperacion)
        val ivIcono: ImageView = findViewById(R.id.ivDetalleIcono)
        val tvA: TextView = findViewById(R.id.tvDetalleA)
        val tvB: TextView = findViewById(R.id.tvDetalleB)
        val tvResultado: TextView = findViewById(R.id.tvDetalleResultado)
        val btnRegresar: Button = findViewById(R.id.btnRegresar)

        // Recuperar datos con las llaves exactas solicitadas
        val op = intent.getStringExtra("Operacion") ?: ""
        val a = intent.getDoubleExtra("a", 0.0)
        val b = intent.getDoubleExtra("b", 0.0)
        val res = intent.getDoubleExtra("resultado", 0.0)

        // Mostrar datos con formato
        tvOperacion.text = "OPERACIÓN: $op"
        tvA.text = "Número A: $a"
        tvB.text = "Número B: $b"
        tvResultado.text = "Resultado: $res"

        // Icono según la operación recibida
        when (op) {
            "POTENCIA" -> ivIcono.setImageResource(R.drawable.ic_power)
            "MODULO" -> ivIcono.setImageResource(R.drawable.ic_percent)
            "MAXIMO" -> ivIcono.setImageResource(R.drawable.ic_max)
        }

        btnRegresar.setOnClickListener {
            finish() // Cierra la activity y vuelve atrás
        }
    }
}
