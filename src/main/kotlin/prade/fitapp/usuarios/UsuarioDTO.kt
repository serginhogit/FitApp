package prade.fitapp.usuarios

import java.math.BigInteger
import java.sql.Timestamp
import java.time.LocalDateTime
import java.util.*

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

data class CrearUsuarioRequest(
    val correo: String,
    val nombre: String,
    val apellido1: String,
    val apellido2: String? = null,
    val edad: Int,
    val peso: Float,
    val altura: Float
)

data class ActualizarUsuarioRequest(
    val correo: String,
    val nombre: String,
    val apellido1: String,
    val apellido2: String? = null,
    val edad: Int,
    val peso: Float,
    val altura: Float
)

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