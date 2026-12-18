package prade.fitapp.pasos

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import prade.fitapp.usuarios.UsuarioRepositorio
import java.time.LocalDate
import java.util.*

@Service
class PasoServicio(
    private val pasoRepositorio: PasoRepositorio, private val usuarioRepositorio: UsuarioRepositorio
) : IPasoServicio {

    @Transactional(readOnly = true)
    override fun devolverPasosUsuario(usuarioUUID: UUID): List<PasoDTO> {
        require(usuarioRepositorio.existsByUuid(usuarioUUID)) { "El usuario no existe" }
        return pasoRepositorio.findByUsuarioUuidOrderByFechaDesc(usuarioUUID).map { it.aPasoDTO() }
    }

    @Transactional(readOnly = true)
    override fun devolverPasosPorFecha(usuarioUUID: UUID, fecha: LocalDate): PasoDTO? {
        require(usuarioRepositorio.existsByUuid(usuarioUUID)) { "El usuario no existe" }
        return pasoRepositorio.findByUsuarioUuidAndFecha(usuarioUUID, fecha)?.aPasoDTO()
    }

    @Transactional
    override fun registrarPasos(usuarioUUID: UUID, request: RegistrarPasosRequest): PasoDTO {
        validarValores(request.totalPasos, request.distanciaRecorrida, request.caloriasQuemadas)
        val usuario = requireNotNull(usuarioRepositorio.findByUuid(usuarioUUID)) { "El usuario no existe" }
        require(!pasoRepositorio.existsByUsuarioUuidAndFecha(usuarioUUID, request.fecha)) {
            "Ya existe un registro de pasos para la fecha ${request.fecha}"
        }
        val guardado = pasoRepositorio.save(
            PasoEntidad(
                fecha = request.fecha,
                totalPasos = request.totalPasos,
                distanciaRecorrida = request.distanciaRecorrida,
                caloriasQuemadas = request.caloriasQuemadas,
                usuario = usuario
            )
        )
        return guardado.aPasoDTO()
    }

    @Transactional
    override fun actualizarPasos(
        usuarioUUID: UUID, fecha: LocalDate, request: ActualizarPasosRequest
    ): PasoDTO {
        val registro = requireNotNull(pasoRepositorio.findByUsuarioUuidAndFecha(usuarioUUID, fecha)) {
            "No existe un registro de pasos para la fecha $fecha"
        }
        request.totalPasos?.let {
            require(it >= 0) { "Los pasos no pueden ser negativos" }
            registro.totalPasos = it
        }
        request.distanciaRecorrida?.let {
            require(it >= 0) { "La distancia no puede ser negativa" }
            registro.distanciaRecorrida = it
        }
        request.caloriasQuemadas?.let {
            require(it >= 0) { "Las calorías quemadas no pueden ser negativas" }
            registro.caloriasQuemadas = it
        }
        return pasoRepositorio.save(registro).aPasoDTO()
    }

    @Transactional
    override fun eliminarPasos(usuarioUUID: UUID, fecha: LocalDate) {
        val registro = requireNotNull(pasoRepositorio.findByUsuarioUuidAndFecha(usuarioUUID, fecha)) {
            "No existe un registro de pasos para la fecha $fecha"
        }
        pasoRepositorio.delete(registro)
    }

    private fun validarValores(pasos: Int, distancia: Int, calorias: Int) {
        require(pasos >= 0) { "Los pasos no pueden ser negativos" }
        require(distancia >= 0) { "La distancia no puede ser negativa" }
        require(calorias >= 0) { "Las calorías quemadas no pueden ser negativas" }
    }
}