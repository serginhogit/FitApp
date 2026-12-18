package prade.fitapp.comidas

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import prade.fitapp.alimentos.AlimentoEntidad
import prade.fitapp.alimentos.AlimentoRepositorio
import prade.fitapp.usuarios.UsuarioRepositorio
import java.time.LocalDate
import java.util.*

@Service
class ComidaServicio(
    private val comidaRepositorio: ComidaRepositorio,
    private val alimentoRepositorio: AlimentoRepositorio,
    private val usuarioRepositorio: UsuarioRepositorio
) : IComidaServicio {

    @Transactional(readOnly = true)
    override fun devolverComidasUsuario(usuarioUUID: UUID, fecha: LocalDate?): List<ComidaDTO> {
        require(usuarioRepositorio.existsByUuid(usuarioUUID)) { "El usuario no existe" }
        val comidas = if (fecha == null) {
            comidaRepositorio.buscarTodasConDetalle(usuarioUUID)
        } else {
            val inicio = fecha.atStartOfDay()
            comidaRepositorio.buscarPorDiaConDetalle(usuarioUUID, inicio, inicio.plusDays(1))
        }
        return comidas.map { it.aDTO() }
    }

    @Transactional
    override fun crearComidaUsuario(usuarioUUID: UUID, request: CrearComidaRequest): ComidaDTO {
        val usuario = requireNotNull(usuarioRepositorio.findByUuid(usuarioUUID)) { "El usuario no existe" }
        val comida = ComidaUsuarioEntidad(
            fechaComida = request.fechaComida, tipoComida = request.tipoComida, usuario = usuario
        )
        resolverAlimentos(request.alimentos).forEach { (alimento, gramos) ->
            comida.agregarAlimento(alimento, gramos)
        }
        return comidaRepositorio.save(comida).aDTO()
    }

    @Transactional
    override fun actualizarComidaUsuario(
        usuarioUUID: UUID, comidaUuid: UUID, request: ActualizarComidaRequest
    ): ComidaDTO {
        val comida = requireNotNull(comidaRepositorio.findByUuidAndUsuarioUuid(comidaUuid, usuarioUUID)) {
            "La comida no existe para este usuario"
        }
        request.fechaComida?.let { comida.fechaComida = it }
        request.tipoComida?.let { comida.tipoComida = it }
        request.alimentos?.let { comida.reemplazarAlimentos(resolverAlimentos(it)) }
        return comidaRepositorio.save(comida).aDTO()
    }

    @Transactional
    override fun eliminarComida(usuarioUUID: UUID, comidaUuid: UUID) {
        val comida = requireNotNull(comidaRepositorio.findByUuidAndUsuarioUuid(comidaUuid, usuarioUUID)) {
            "La comida no existe para este usuario"
        }
        comidaRepositorio.delete(comida)
    }

    private fun resolverAlimentos(items: List<ComidaAlimentoRequest>): List<Pair<AlimentoEntidad, Int>> {
        if (items.isEmpty()) return emptyList()
        val agrupados = items.groupBy { it.alimentoId }.mapValues { (_, lista) ->
            lista.sumOf {
                require(it.cantidadGramos > 0) { "La cantidad en gramos debe ser mayor que 0" }
                it.cantidadGramos
            }
        }
        val alimentosPorId = alimentoRepositorio.findAllById(agrupados.keys).associateBy { requireNotNull(it.id) }
        return agrupados.map { (id, gramos) ->
            val alimento = requireNotNull(alimentosPorId[id]) { "No existe el alimento con id $id" }
            alimento to gramos
        }
    }
}