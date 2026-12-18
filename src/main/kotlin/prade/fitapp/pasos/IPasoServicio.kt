package prade.fitapp.pasos

import java.time.LocalDate
import java.util.*

interface IPasoServicio {
    fun devolverPasosUsuario(usuarioUUID: UUID): List<PasoDTO>
    fun devolverPasosPorFecha(usuarioUUID: UUID, fecha: LocalDate): PasoDTO?
    fun registrarPasos(usuarioUUID: UUID, request: RegistrarPasosRequest): PasoDTO
    fun actualizarPasos(usuarioUUID: UUID, fecha: LocalDate, request: ActualizarPasosRequest): PasoDTO
    fun eliminarPasos(usuarioUUID: UUID, fecha: LocalDate)
}