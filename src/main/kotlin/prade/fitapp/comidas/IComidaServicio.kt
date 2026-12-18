package prade.fitapp.comidas

import java.time.LocalDate
import java.util.*

interface IComidaServicio {
    fun devolverComidasUsuario(usuarioUUID: UUID, fecha: LocalDate? = null): List<ComidaDTO>

    fun crearComidaUsuario(usuarioUUID: UUID, request: CrearComidaRequest): ComidaDTO

    fun actualizarComidaUsuario(
        usuarioUUID: UUID, comidaUuid: UUID, request: ActualizarComidaRequest
    ): ComidaDTO

    fun eliminarComida(usuarioUUID: UUID, comidaUuid: UUID)
}