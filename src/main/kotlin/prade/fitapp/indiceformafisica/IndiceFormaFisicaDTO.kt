package prade.fitapp.indiceformafisica

import java.time.LocalDate

data class IndiceFormaFisicaDTO(
    val id: Long?,
    val fecha: LocalDate,
    val puntuacion: Int,
    val categoria: Categoria,
    val imc: Int,
    val tmb: Int,
    val nivelActividad: Int
)

fun IndiceFormaFisicaEntidad.aDTO() = IndiceFormaFisicaDTO(
    id = id,
    fecha = fecha,
    puntuacion = puntuacion,
    categoria = categoria,
    imc = imc,
    tmb = tmb,
    nivelActividad = nivelActividad
)