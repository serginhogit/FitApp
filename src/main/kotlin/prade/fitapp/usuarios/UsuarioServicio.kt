package prade.fitapp.usuarios

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.*

/**
 * Servicio que se encarga de realizar los procesos de los endpoints de los usuarios
 *
 * @author Sergio Pradeda
 */
@Service
class UsuarioServicio(
    private val repositorio: UsuarioRepositorio
) : IUsuarioServicio {

    /**
     * Se realiza una transacción donde el repositorio devuelve todos los datos de los usuarios en forma de lista.
     *
     * @return Lista de UsuarioDTO
     * @see IUsuarioServicio.devolverUsuarios
     */
    @Transactional(readOnly = true)
    override fun devolverUsuarios(): List<UsuarioDTO> = repositorio.findAll().map { it.aUsuarioDTO() }

    /**
     * Se realiza una transacción donde el repositorio devuelve el usuario buscado por su UUID.
     *
     * @param uuid
     * @return UsuarioDTO si existe, Nulo si no existe
     * @see IUsuarioServicio.devolverUsuario
     */
    @Transactional(readOnly = true)
    override fun devolverUsuario(uuid: UUID): UsuarioDTO? = repositorio.findByUuid(uuid)?.aUsuarioDTO()

    /**
     * Se realiza una transacción donde el repositorio crea un usuario a traves de un request.
     *
     * @param request
     * @return UsuarioDTO
     * @see IUsuarioServicio.crearUsuario
     */
    @Transactional
    override fun crearUsuario(request: CrearUsuarioRequest): UsuarioDTO {
        val correo = request.correo.trim().lowercase()
        require(!repositorio.existsByCorreo(correo)) { "Ya existe un usuario con ese correo" }
        val usuario = UsuarioEntidad(
            nombre = request.nombre,
            correo = correo,
            apellido1 = request.apellido1,
            apellido2 = request.apellido2,
            fechaNacimiento = request.fechaNacimiento,
            altura = request.altura,
            peso = request.peso,
            sexo = request.sexo,
            objetivo = request.objetivo,
            rol = request.rol
        )
        return repositorio.save(usuario).aUsuarioDTO()
    }

    /**
     * Se realiza una transacción donde el repositorio actualiza al usuario buscado
     * por su UUID a traves de un request.
     *
     * @param uuid
     * @param request
     * @return UsuarioDTO
     * @see IUsuarioServicio.actualizarUsuario
     */
    @Transactional
    override fun actualizarUsuario(
        uuid: UUID, request: ActualizarUsuarioRequest
    ): UsuarioDTO {
        val usuario: UsuarioEntidad? = repositorio.findByUuid(uuid)
        requireNotNull(usuario) { "El usuario no existe" }
        if (request.nombre != null) usuario.nombre = request.nombre
        if (request.correo != null && !repositorio.existsByCorreo(request.correo)) usuario.correo =
            request.correo.trim().lowercase()
        if (request.apellido1 != null) usuario.apellido1 = request.apellido1
        if (request.apellido2 != null) usuario.apellido2 = request.apellido2
        if (request.fechaNacimiento != null) usuario.fechaNacimiento = request.fechaNacimiento
        if (request.altura != null) usuario.altura = request.altura
        if (request.peso != null) usuario.peso = request.peso
        if (request.sexo != null) usuario.sexo = request.sexo
        if (request.objetivo != null) usuario.objetivo = request.objetivo
        if (request.rol != null) usuario.rol = request.rol
        return repositorio.save(usuario).aUsuarioDTO()
    }

    /**
     * Se reactiva al usuario del repositorio buscado por su UUID
     *
     * @param uuid
     * @return UsuarioDTO
     * @see IUsuarioServicio.reactivarUsuario
     */
    @Transactional
    override fun reactivarUsuario(uuid: UUID): UsuarioDTO {
        val usuario = repositorio.findByUuid(uuid)
        requireNotNull(usuario) { "El usuario no existe" }
        usuario.fechaBaja = null
        return repositorio.save(usuario).aUsuarioDTO()
    }

    /**
     * Se elimina al usuario del repositorio buscado por su UUID
     *
     * @param uuid
     * @see IUsuarioServicio.eliminarUsuario
     */
    @Transactional
    override fun eliminarUsuario(uuid: UUID) {
        val usuario = repositorio.findByUuid(uuid)
        requireNotNull(usuario) { "El usuario no existe" }
        repositorio.delete(usuario)
    }
}