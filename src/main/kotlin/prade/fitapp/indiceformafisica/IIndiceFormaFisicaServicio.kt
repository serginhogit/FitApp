package prade.fitapp.indiceformafisica

import java.time.LocalDate
import java.util.*

interface IIndiceFormaFisicaServicio {
    fun devolverHistorico(usuarioUUID: UUID): List<IndiceFormaFisicaDTO>
    fun devolverPorFecha(usuarioUUID: UUID, fecha: LocalDate): IndiceFormaFisicaDTO?
    fun calcularActual(usuarioUUID: UUID): IndiceFormaFisicaDTO
    fun guardarOActualizarIndice(usuarioUUID: UUID, fecha: LocalDate = LocalDate.now()): IndiceFormaFisicaDTO
    fun eliminarIndice(usuarioUUID: UUID, fecha: LocalDate)
}