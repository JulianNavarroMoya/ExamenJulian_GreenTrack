package com.example.examenjulian_greentrack

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.examenjulian_greentrack.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private val plantas = mutableListOf<Planta>()
    private lateinit var adaptador: PlantaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Preparar la lista de plantas
        adaptador = PlantaAdapter { planta -> abrirDetalle(planta) }
        binding.listaPlantas.layoutManager = LinearLayoutManager(this)
        binding.listaPlantas.setHasFixedSize(true)
        binding.listaPlantas.adapter = adaptador

        // Cargar las plantas de ejemplo y las ordena
        plantas.addAll(obtenerPlantasDeEjemplo())
        ordenarYMostrar()

        // Botón para añadir una planta nueva
        binding.btnAgregar.setOnClickListener { abrirFormulario() }

        // Al swipear se ordena la lista
        binding.swipeRefresh.setOnRefreshListener {
            ordenarYMostrar()
            binding.swipeRefresh.isRefreshing = false
        }
    }

    // Abre el formulario para crear una nueva planta
    private fun abrirFormulario() {
        val intent = Intent(this, NuevaPlantaActivity::class.java)
        startActivityForResult(intent, REQUEST_NUEVA_PLANTA)
    }

    // Abre el detalle enviando los datos de la planta
    private fun abrirDetalle(planta: Planta) {
        val intent = Intent(this, PlantaDetalleActivity::class.java).apply {
            putExtra(EXTRA_PLANTA_ID, planta.id)
            putExtra(EXTRA_PLANTA_NOMBRE, planta.nombre)
            putExtra(EXTRA_PLANTA_UBICACION, planta.ubicacion)
            putExtra(EXTRA_PLANTA_NOTAS, planta.notas)
            putExtra(EXTRA_PLANTA_FECHA, planta.fechaUltimoRiego)
            putExtra(EXTRA_PLANTA_HORA, planta.horaUltimoRiego)
            putExtra(EXTRA_PLANTA_ESTADO, planta.estadoSalud.name)
            putExtra(EXTRA_PLANTA_IMAGEN, planta.imagen)
        }
        startActivityForResult(intent, REQUEST_DETALLE)
    }

    // Ordena primero las plantas que necesitan atención
    private fun ordenarYMostrar() {
        val ordenadas = plantas.sortedWith(
            compareBy<Planta> {
                if (it.estadoSalud == EstadoSalud.NECESITA_ATENCION) 0 else 1
            }.thenBy { it.fechaUltimoRiego }
                .thenBy { it.horaUltimoRiego }
        )
        adaptador.submitList(ordenadas)
    }

    // Recibe la planta nueva o la planta actualizada desde otra activity
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (resultCode != RESULT_OK || data == null) return

        val planta = plantaDesdeIntent(data)
        when (requestCode) {
            REQUEST_NUEVA_PLANTA -> plantas.add(planta)
            REQUEST_DETALLE -> {
                val indice = plantas.indexOfFirst { it.id == planta.id }
                if (indice >= 0) plantas[indice] = planta
            }
        }
        ordenarYMostrar()
    }

    // Construye una planta a partir de las cosas ya creadas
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

    companion object {
        private const val REQUEST_NUEVA_PLANTA = 1
        private const val REQUEST_DETALLE = 2
    }
}
