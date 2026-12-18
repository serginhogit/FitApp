package prade.fitapp.pesos

import java.time.LocalDate

data class PesoDTO(
    val id: Long, val peso: Int, val fecha: LocalDate
)

data class RegistrarPesoRequest(
    val peso: Int, val fecha: LocalDate = LocalDate.now()
)

data class ActualizarPesoRequest(
    val peso: Int
)

fun PesoEntidad.aPesoDTO() = PesoDTO(
    id = requireNotNull(id), peso = peso, fecha = fecha
)