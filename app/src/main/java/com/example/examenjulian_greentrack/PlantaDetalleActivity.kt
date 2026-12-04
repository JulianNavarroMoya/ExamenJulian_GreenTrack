package com.example.examenjulian_greentrack

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.examenjulian_greentrack.databinding.ActivityPlantaDetalleBinding

class PlantaDetalleActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPlantaDetalleBinding
    private lateinit var planta: Planta
    private var estadoActual = EstadoSalud.SALUDABLE

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityPlantaDetalleBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Flecha de volver de la barra superior
        binding.toolbar.setNavigationOnClickListener { finish() }

        // Recupera la planta enviada desde MainActivity
        planta = plantaDesdeIntent(intent)
        estadoActual = planta.estadoSalud

        binding.imagenPlanta.setImageResource(planta.imagen)
        binding.imagenPlanta.contentDescription = planta.nombre
        binding.nombrePlanta.text = planta.nombre
        binding.ubicacionPlanta.text =
            getString(R.string.ubicacion_detalle, planta.ubicacion)
        binding.textoRiego.text = getString(
            R.string.ultimo_riego,
            formatearRiego(planta.fechaUltimoRiego, planta.horaUltimoRiego)
        )
        binding.textoNotas.text = getString(
            R.string.notas_detalle,
            if (planta.notas.isEmpty()) getString(R.string.sin_notas) else planta.notas
        )

        mostrarEstado()

        // Cambia entre Saludable y Necesita atención
        binding.btnCambiarEstado.setOnClickListener {
            estadoActual = if (estadoActual == EstadoSalud.SALUDABLE) {
                EstadoSalud.NECESITA_ATENCION
            } else {
                EstadoSalud.SALUDABLE
            }
            mostrarEstado()
        }

        binding.btnGuardarCambios.setOnClickListener { guardarCambios() }
    }

    // Muestra el estado actual en la pastilla de color
    private fun mostrarEstado() {
        val esSaludable = estadoActual == EstadoSalud.SALUDABLE

        binding.estadoSalud.text = getString(
            if (esSaludable) R.string.estado_saludable else R.string.estado_necesita_atencion
        )
        binding.estadoSalud.setBackgroundResource(
            if (esSaludable) R.drawable.bg_status_healthy else R.drawable.bg_status_warning
        )
        binding.estadoSalud.setTextColor(
            getColor(if (esSaludable) R.color.exito_texto else R.color.aviso_texto)
        )
    }

    // Devuelve la planta actualizada a MainActivity
    private fun guardarCambios() {
        val actualizada = planta.copy(estadoSalud = estadoActual)

        val intent = Intent().apply {
            putExtra(EXTRA_PLANTA_ID, actualizada.id)
            putExtra(EXTRA_PLANTA_NOMBRE, actualizada.nombre)
            putExtra(EXTRA_PLANTA_UBICACION, actualizada.ubicacion)
            putExtra(EXTRA_PLANTA_NOTAS, actualizada.notas)
            putExtra(EXTRA_PLANTA_FECHA, actualizada.fechaUltimoRiego)
            putExtra(EXTRA_PLANTA_HORA, actualizada.horaUltimoRiego)
            putExtra(EXTRA_PLANTA_ESTADO, actualizada.estadoSalud.name)
            putExtra(EXTRA_PLANTA_IMAGEN, actualizada.imagen)
        }

        setResult(RESULT_OK, intent)
        Toast.makeText(this, R.string.cambios_guardados, Toast.LENGTH_SHORT).show()
        finish()
    }

    // Construye la planta a partir de lo recibido anteriormente
    private fun plantaDesdeIntent(intent: Intent): Planta = Planta(
        id = intent.getStringExtra(EXTRA_PLANTA_ID) ?: "",
        nombre = intent.getStringExtra(EXTRA_PLANTA_NOMBRE) ?: "",
        ubicacion = intent.getStringExtra(EXTRA_PLANTA_UBICACION) ?: "",
        notas = intent.getStringExtra(EXTRA_PLANTA_NOTAS) ?: "",
        fechaUltimoRiego = intent.getStringExtra(EXTRA_PLANTA_FECHA) ?: "",
        horaUltimoRiego = intent.getStringExtra(EXTRA_PLANTA_HORA) ?: "",
        estadoSalud = if (intent.getStringExtra(EXTRA_PLANTA_ESTADO) == EstadoSalud.NECESITA_ATENCION.name) {
            EstadoSalud.NECESITA_ATENCION
        } else {
            EstadoSalud.SALUDABLE
        },
        imagen = intent.getIntExtra(EXTRA_PLANTA_IMAGEN, R.drawable.ic_plant)
    )
}
