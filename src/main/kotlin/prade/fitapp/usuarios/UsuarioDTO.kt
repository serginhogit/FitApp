package prade.fitapp.usuarios

import java.math.BigInteger
import java.sql.Timestamp
import java.time.LocalDateTime
import java.util.*

/**
 * Clase que transformar la entidad de usuario en un objeto.
 *
 * @author Sergio Pradeda
 */
data class UsuarioDTO(
    val id: BigInteger,
    val uuid: UUID,
    val fechaRegistro: LocalDateTime,
    val correo: String,
    val nombre: String,
    val apellido1: String,
    val apellido2: String?,
    val fechaNacimiento: LocalDateTime,
    val altura: Float,
    val peso: Float,
    val sexo: SexoUsuarios,
    val objetivo: ObjetivoUsuarios,
    val rol: RolesUsuarios,
    val fechaBaja: Timestamp?
)

/**
 * Clase usada para crear DTO de tipo usuario.
 *
 * @see UsuarioDTO
 */
data class CrearUsuarioRequest(
    val correo: String,
    val nombre: String,
    val apellido1: String,
    val apellido2: String? = null,
    val fechaNacimiento: LocalDateTime,
    val altura: Float,
    val peso: Float,
    val sexo: SexoUsuarios,
    val objetivo: ObjetivoUsuarios,
    val rol: RolesUsuarios
)

/**
 * Clase usada para actualizar DTO de tipo usuario.
 *
 * @see UsuarioDTO
 */
data class ActualizarUsuarioRequest(
    val correo: String,
    val nombre: String,
    val apellido1: String,
    val apellido2: String? = null,
    val fechaNacimiento: LocalDateTime,
    val altura: Float,
    val peso: Float,
    val sexo: SexoUsuarios,
    val objetivo: ObjetivoUsuarios,
    val rol: RolesUsuarios
)

/**
 * Proceso que se encarga de convertir la entidad de usuario en dto.
 *
 * @return UsuarioDTO
 */
fun UsuarioEntidad.aUsuarioDTO() = UsuarioDTO(
    id = requireNotNull(id),
    uuid = requireNotNull(uuid),
    fechaRegistro = fechaRegistro,
    correo = correo,
    nombre = nombre,
    apellido1 = apellido1,
    apellido2 = apellido2,
    fechaNacimiento = fechaNacimiento,
    altura = altura,
    peso = peso,
    sexo = sexo,
    objetivo = objetivo,
    rol = rol,
    fechaBaja = fechaBaja
)