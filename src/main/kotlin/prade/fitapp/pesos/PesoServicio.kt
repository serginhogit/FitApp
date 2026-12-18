package prade.fitapp.pesos

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import prade.fitapp.usuarios.UsuarioRepositorio
import java.time.LocalDate
import java.util.*

@Service
class PesoServicio(
    private val pesoRepositorio: PesoRepositorio, private val usuarioRepositorio: UsuarioRepositorio
) : IPesoServicio {

    @Transactional(readOnly = true)
    override fun devolverHistorialPeso(usuarioUUID: UUID): List<PesoDTO> {
        require(usuarioRepositorio.existsByUuid(usuarioUUID)) { "El usuario no existe" }
        return pesoRepositorio.findByUsuarioUuidOrderByFechaDesc(usuarioUUID).map { it.aPesoDTO() }
    }

    @Transactional
    override fun registrarPeso(usuarioUUID: UUID, request: RegistrarPesoRequest): PesoDTO {
        require(request.peso > 0) { "El peso debe ser mayor que 0" }
        val usuario = requireNotNull(usuarioRepositorio.findByUuid(usuarioUUID)) { "El usuario no existe" }
        require(!pesoRepositorio.existsByUsuarioUuidAndFecha(usuarioUUID, request.fecha)) {
            "Ya existe un registro de peso para la fecha ${request.fecha}"
        }
        val guardado = pesoRepositorio.save(
            PesoEntidad(
                peso = request.peso, fecha = request.fecha, usuario = usuario
            )
        )
        sincronizarPesoActualUsuario(usuarioUUID)
        return guardado.aPesoDTO()
    }

    @Transactional
    override fun actualizarPeso(
        usuarioUUID: UUID, fecha: LocalDate, request: ActualizarPesoRequest
    ): PesoDTO {
        require(request.peso > 0) { "El peso debe ser mayor que 0" }
        val registro = requireNotNull(pesoRepositorio.findByUsuarioUuidAndFecha(usuarioUUID, fecha)) {
            "No existe un registro de peso para la fecha $fecha"
        }
        registro.peso = request.peso
        val guardado = pesoRepositorio.save(registro)
        sincronizarPesoActualUsuario(usuarioUUID)
        return guardado.aPesoDTO()
    }

    @Transactional
    override fun eliminarPeso(usuarioUUID: UUID, fecha: LocalDate) {
        val registro = requireNotNull(pesoRepositorio.findByUsuarioUuidAndFecha(usuarioUUID, fecha)) {
            "No existe un registro de peso para la fecha $fecha"
        }
        pesoRepositorio.delete(registro)
        pesoRepositorio.flush()
        sincronizarPesoActualUsuario(usuarioUUID)
    }

    private fun sincronizarPesoActualUsuario(usuarioUUID: UUID) {
        val usuario = usuarioRepositorio.findByUuid(usuarioUUID) ?: return
        pesoRepositorio.findFirstByUsuarioUuidOrderByFechaDesc(usuarioUUID)?.let {
            usuario.peso = it.peso
        }
    }
}