package prade.fitapp.usuarios

import java.util.*

/**
 *
 * Interfaz que se encarga de esquematizar el proceso del servicio sobre los endpoints del controlador de Usuarios.
 *
 * @author Sergio Pradeda
 */
interface IUsuarioServicio {
    /**
     * Devuelve una lista de usuarios.
     *
     * @return Lista de UsuarioDTO
     */
    fun devolverUsuarios(): List<UsuarioDTO>

    /**
     * Devuelve un usuario buscándolo por su UUID. Si no lo encuentra devuelve null.
     *
     * @param uuid
     * @return UsuarioDTO o Null
     */
    fun devolverUsuario(uuid: UUID): UsuarioDTO?

    /**
     * Crea y devuelve al usuario. Requiere de un request para que el usuario pueda ser creado.
     *
     * @param request
     * @return UsuarioDTO
     */
    fun crearUsuario(request: CrearUsuarioRequest): UsuarioDTO

    /**
     * Actualiza y devuelve al usuario. Requiere de un UUID para encontrar al usuario y de un request
     * para que el usuario pueda ser actualizado.
     *
     * @param uuid
     * @param request
     * @return UsuarioDTO
     */
    fun actualizarUsuario(uuid: UUID, request: ActualizarUsuarioRequest): UsuarioDTO

    /**
     * Reactiva y devuelve al usuario. Requiere de un UUID para encontrar al usuario.
     *
     * @param uuid
     * @return UsuarioDTO
     */
    fun reactivarUsuario(uuid: UUID): UsuarioDTO

    /**
     * Elimina al usuario. Requiere de un UUID para encontrar al usuario
     *
     * @param uuid
     */
    fun eliminarUsuario(uuid: UUID)
}