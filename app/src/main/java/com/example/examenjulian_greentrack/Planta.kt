package com.example.examenjulian_greentrack

// Modelo de datos de una planta
data class Planta(
    val id: String,
    val nombre: String,
    val ubicacion: String,
    val notas: String,
    val fechaUltimoRiego: String,
    val horaUltimoRiego: String,
    val estadoSalud: EstadoSalud,
    val imagen: Int
)

// Estados posibles de salud de una planta
enum class EstadoSalud {
    SALUDABLE,
    NECESITA_ATENCION
}

// Devuelve el drawable que corresponde a cada nombre de imagen
object ImagenesPlanta {
    fun imagenDrawable(nombre: String): Int = when (nombre) {
        "planta_monstera" -> R.drawable.planta_monstera
        "planta_sansevieria" -> R.drawable.planta_sansevieria
        "planta_pothos" -> R.drawable.planta_pothos
        "planta_ficus" -> R.drawable.planta_ficus
        "planta_cactus" -> R.drawable.planta_cactus
        else -> R.drawable.ic_plant
    }
}

// Formateo de la fecha para que sea como en España
fun formatearFecha(fecha: String): String {
    val partes = fecha.split("-")
    return if (partes.size == 3) "${partes[2]}/${partes[1]}/${partes[0]}" else fecha
}

// Une la fecha y la hora para mostrarlas en la lista y en el detalle
fun formatearRiego(fecha: String, hora: String): String = "${formatearFecha(fecha)} · $hora"

// Enviar datos de una planta entre activities
const val EXTRA_PLANTA_ID = "extra_planta_id"
const val EXTRA_PLANTA_NOMBRE = "extra_planta_nombre"
const val EXTRA_PLANTA_UBICACION = "extra_planta_ubicacion"
const val EXTRA_PLANTA_NOTAS = "extra_planta_notas"
const val EXTRA_PLANTA_FECHA = "extra_planta_fecha"
const val EXTRA_PLANTA_HORA = "extra_planta_hora"
const val EXTRA_PLANTA_ESTADO = "extra_planta_estado"
const val EXTRA_PLANTA_IMAGEN = "extra_planta_imagen"
