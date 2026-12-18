package prade.fitapp.pesos

import java.time.LocalDate
import java.util.*

interface IPesoServicio {
    fun devolverHistorialPeso(usuarioUUID: UUID): List<PesoDTO>
    fun registrarPeso(usuarioUUID: UUID, request: RegistrarPesoRequest): PesoDTO
    fun actualizarPeso(usuarioUUID: UUID, fecha: LocalDate, request: ActualizarPesoRequest): PesoDTO
    fun eliminarPeso(usuarioUUID: UUID, fecha: LocalDate)
}