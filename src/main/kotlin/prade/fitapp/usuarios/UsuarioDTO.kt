package prade.fitapp.usuarios

import java.sql.Timestamp
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.*

/**
 * Clase que transformar la entidad de usuario en un objeto.
 *
 * @author Sergio Pradeda
 */
data class UsuarioDTO(
    val uuid: UUID,
    val fechaRegistro: LocalDateTime,
    val correo: String,
    val nombre: String,
    val apellido1: String,
    val apellido2: String?,
    val fechaNacimiento: LocalDate,
    val altura: Short,
    val peso: Short,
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
    val fechaNacimiento: LocalDate,
    val altura: Short,
    val peso: Short,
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
    val correo: String? = null,
    val nombre: String? = null,
    val apellido1: String? = null,
    val apellido2: String? = null,
    val fechaNacimiento: LocalDate? = null,
    val altura: Short? = null,
    val peso: Short? = null,
    val sexo: SexoUsuarios? = null,
    val objetivo: ObjetivoUsuarios? = null,
    val rol: RolesUsuarios? = null
)

/**
 * Proceso que se encarga de convertir la entidad de usuario en dto.
 *
 * @return UsuarioDTO
 */
fun UsuarioEntidad.aUsuarioDTO() = UsuarioDTO(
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