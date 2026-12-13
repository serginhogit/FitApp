package prade.fitapp.alimentos

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import prade.fitapp.usuarios.RolesUsuarios
import prade.fitapp.usuarios.UsuarioRepositorio
import java.math.BigInteger
import java.util.*

/**
 * Servicio que se encarga de realizar los procesos de los endpoints de los alimentos
 *
 * @author Sergio Pradeda
 */
@Service
class AlimentoServicio(
    private val repositorio: AlimentoRepositorio, private val usuarioRepositorio: UsuarioRepositorio
) : IAlimentoServicio {
    @Transactional(readOnly = true)
    override fun devolverAlimentos(): List<AlimentoDTO> = repositorio.findAll().map { it.aAlimentoDTO() }

    @Transactional(readOnly = true)
    override fun devolverAlimentos(
        nombre: String?, tipo: TipoAlimentos?
    ): List<AlimentoDTO> =
        repositorio.findFirstByNombreAndTipoWithinIgnoreCase(nombre = nombre, tipo = tipo).map { it.aAlimentoDTO() }

    @Transactional(readOnly = true)
    override fun devolverAlimento(id: BigInteger): AlimentoDTO? = repositorio.findById(id).orElse(null)?.aAlimentoDTO()

    @Transactional(readOnly = true)
    override fun devolverAlimentosPendientes(): List<AlimentoDTO> =
        repositorio.findByEstadoContainingIgnoreCase(EstadoAlimentos.PENDIENTE).map { it.aAlimentoDTO() }

    @Transactional()
    override fun crearAlimento(
        request: CrearAlimentoRequest, usuarioUUID: UUID
    ): AlimentoDTO {
        requireNotNull(usuarioRepositorio.existsByUuid(usuarioUUID))
        val rolUsuario = usuarioRepositorio.findByUuid(usuarioUUID)?.rol
        val estado = if (rolUsuario == RolesUsuarios.ADMIN) EstadoAlimentos.APROBADO else EstadoAlimentos.PENDIENTE
        val alimento = AlimentoEntidad(
            nombre = request.nombre,
            tipo = request.tipo,
            calorias100g = request.calorias100g,
            proteinas100g = request.proteinas100g,
            carbohidratos100g = request.carbohidratos100g,
            grasas100g = request.grasas100g,
            estado = estado
        )
        return repositorio.save(alimento).aAlimentoDTO()
    }

    @Transactional
    override fun actualizarAlimento(
        idAlimento: BigInteger, request: ActualizarAlimentoRequest, usuarioUUID: UUID
    ): AlimentoDTO {
        val alimento: AlimentoEntidad? = repositorio.findById(idAlimento).orElse(null)
        requireNotNull(alimento)
        val usuario = usuarioRepositorio.findByUuid(usuarioUUID)
        requireNotNull(usuario)
        val valido = usuario.rol == RolesUsuarios.ADMIN || usuario.uuid == usuarioUUID
        require(valido)
        alimento.nombre = request.nombre
        alimento.tipo = request.tipo
        alimento.calorias100g = request.calorias100g
        alimento.proteinas100g = request.proteinas100g
        alimento.carbohidratos100g = request.carbohidratos100g
        alimento.grasas100g = request.grasas100g
        return repositorio.save(alimento).aAlimentoDTO()
    }

    @Transactional
    override fun aprobarAlimento(
        idAlimento: BigInteger, usuarioUUID: UUID
    ): AlimentoDTO {
        val usuario = usuarioRepositorio.findByUuid(usuarioUUID)
        requireNotNull(usuario)
        val valido = usuario.rol == RolesUsuarios.ADMIN
        require(valido)
        val alimento = repositorio.findById(idAlimento).orElse(null)
        requireNotNull(alimento)
        alimento.estado = EstadoAlimentos.APROBADO
        return repositorio.save(alimento).aAlimentoDTO()
    }

    @Transactional
    override fun eliminarAlimento(idAlimento: BigInteger, usuarioUUID: UUID) {
        val alimento = repositorio.findById(idAlimento).orElse(null)
        requireNotNull(alimento)
        val usuario = usuarioRepositorio.findByUuid(usuarioUUID)
        requireNotNull(usuario)
        val valido = usuario.rol == RolesUsuarios.ADMIN || alimento.usuarioId == usuarioUUID
        require(valido)
        repositorio.delete(alimento)
    }
}