package prade.fitapp.pasos

import java.time.LocalDate

data class PasoDTO(
    val id: Long, val fecha: LocalDate, val totalPasos: Int, val distanciaRecorrida: Int, val caloriasQuemadas: Int
)

data class RegistrarPasosRequest(
    val fecha: LocalDate = LocalDate.now(), val totalPasos: Int, val distanciaRecorrida: Int, val caloriasQuemadas: Int
)

data class ActualizarPasosRequest(
    val totalPasos: Int? = null, val distanciaRecorrida: Int? = null, val caloriasQuemadas: Int? = null
)

fun PasoEntidad.aPasoDTO() = PasoDTO(
    id = requireNotNull(id),
    fecha = fecha,
    totalPasos = totalPasos,
    distanciaRecorrida = distanciaRecorrida,
    caloriasQuemadas = caloriasQuemadas
)