package com.example.examenjulian_greentrack

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.examenjulian_greentrack.databinding.ActivityNuevaPlantaBinding
import java.util.Calendar

class NuevaPlantaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNuevaPlantaBinding
    private var fechaSeleccionada = ""
    private var horaSeleccionada = ""
    private var imagenSeleccionada = R.drawable.ic_plant

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityNuevaPlantaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Flecha de volver atras puesta en la barra superior
        binding.toolbar.setNavigationOnClickListener { finish() }


        binding.imagenPlanta.setImageResource(imagenSeleccionada)
        binding.btnSeleccionarImagen.text = getString(R.string.seleccionar_imagen)
        binding.btnSeleccionarImagen.setOnClickListener { mostrarSelectorImagen() }
        binding.btnFecha.setOnClickListener { mostrarSelectorFecha() }
        binding.btnHora.setOnClickListener { mostrarSelectorHora() }
        binding.btnGuardar.setOnClickListener { guardarPlanta() }
    }

    // Desplegable con las imágenes disponibles para adjuntar a la nueva planta
    private fun mostrarSelectorImagen() {
        val nombres = listOf(
            getString(R.string.imagen_generica),
            getString(R.string.monstera),
            getString(R.string.sansevieria),
            getString(R.string.pothos),
            getString(R.string.ficus),
            getString(R.string.cactus)
        )
        val imagenes = listOf(
            R.drawable.ic_plant,
            R.drawable.planta_monstera,
            R.drawable.planta_sansevieria,
            R.drawable.planta_pothos,
            R.drawable.planta_ficus,
            R.drawable.planta_cactus
        )

        AlertDialog.Builder(this)
            .setTitle(R.string.seleccionar_imagen)
            .setItems(nombres.toTypedArray()) { _, posicion ->
                imagenSeleccionada = imagenes[posicion]
                binding.imagenPlanta.setImageResource(imagenSeleccionada)
                binding.btnSeleccionarImagen.text = nombres[posicion]
            }
            .show()
    }

    // Selector de fecha del último riego para adjuntar a la nueva planta
    private fun mostrarSelectorFecha() {
        val calendario = Calendar.getInstance()
        DatePickerDialog(
            this,
            { _, anio, mes, dia ->
                val mesTexto = (mes + 1).toString().padStart(2, '0')
                val diaTexto = dia.toString().padStart(2, '0')
                fechaSeleccionada = "$anio-$mesTexto-$diaTexto"
                binding.btnFecha.text = formatearFecha(fechaSeleccionada)
            },
            calendario.get(Calendar.YEAR),
            calendario.get(Calendar.MONTH),
            calendario.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    // Selector de hora del último riego para adjuntar a la nueva planta
    private fun mostrarSelectorHora() {
        val calendario = Calendar.getInstance()
        TimePickerDialog(
            this,
            { _, hora, minuto ->
                val horaTexto = hora.toString().padStart(2, '0')
                val minutoTexto = minuto.toString().padStart(2, '0')
                horaSeleccionada = "$horaTexto:$minutoTexto"
                binding.btnHora.text = horaSeleccionada
            },
            calendario.get(Calendar.HOUR_OF_DAY),
            calendario.get(Calendar.MINUTE),
            true
        ).show()
    }

    // Valida los campos y devuelve la planta nueva a MainActivity
    private fun guardarPlanta() {
        val nombre = binding.campoNombre.text.toString().trim()
        val ubicacion = binding.campoUbicacion.text.toString().trim()
        val notas = binding.campoNotas.text.toString().trim()

        if (nombre.isEmpty()) {
            Toast.makeText(this, R.string.error_nombre, Toast.LENGTH_SHORT).show()
            return
        }
        if (ubicacion.isEmpty()) {
            Toast.makeText(this, R.string.error_ubicacion, Toast.LENGTH_SHORT).show()
            return
        }
        if (fechaSeleccionada.isEmpty()) {
            Toast.makeText(this, R.string.error_fecha, Toast.LENGTH_SHORT).show()
            return
        }
        if (horaSeleccionada.isEmpty()) {
            Toast.makeText(this, R.string.error_hora, Toast.LENGTH_SHORT).show()
            return
        }

        val planta = Planta(
            id = "planta-${System.currentTimeMillis()}",
            nombre = nombre,
            ubicacion = ubicacion,
            notas = notas,
            fechaUltimoRiego = fechaSeleccionada,
            horaUltimoRiego = horaSeleccionada,
            estadoSalud = EstadoSalud.SALUDABLE,
            imagen = imagenSeleccionada
        )

        val intent = Intent().apply {
            putExtra(EXTRA_PLANTA_ID, planta.id)
            putExtra(EXTRA_PLANTA_NOMBRE, planta.nombre)
            putExtra(EXTRA_PLANTA_UBICACION, planta.ubicacion)
            putExtra(EXTRA_PLANTA_NOTAS, planta.notas)
            putExtra(EXTRA_PLANTA_FECHA, planta.fechaUltimoRiego)
            putExtra(EXTRA_PLANTA_HORA, planta.horaUltimoRiego)
            putExtra(EXTRA_PLANTA_ESTADO, planta.estadoSalud.name)
            putExtra(EXTRA_PLANTA_IMAGEN, planta.imagen)
        }

        setResult(RESULT_OK, intent)
        Toast.makeText(this, R.string.planta_guardada, Toast.LENGTH_SHORT).show()
        finish()
    }
}
