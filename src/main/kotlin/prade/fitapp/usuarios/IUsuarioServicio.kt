package prade.fitapp.usuarios

import java.util.UUID

interface IUsuarioServicio {
    fun obtenerUsuarios(): List<UsuarioDTO>
    fun obtenerUsuarioId(id: UUID): UsuarioDTO?
    fun crearUsuario(request: CrearUsuarioRequest): UsuarioDTO
    fun actualizarUsuario(id: UUID, request: ActualizarUsuarioRequest): UsuarioDTO?
    fun eliminarUsuario(id: UUID): Boolean
}