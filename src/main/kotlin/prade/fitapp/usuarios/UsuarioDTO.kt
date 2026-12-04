package prade.fitapp.usuarios

import java.time.LocalDateTime
import java.util.UUID

data class UsuarioDTO(
    val id: UUID,
    val fechaRegistro: LocalDateTime,
    val correo: String,
    val nombre: String,
    val apellido1: String,
    val apellido2: String?,
    val edad: Int,
    val peso: Float,
    val altura: Float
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
    fechaRegistro = fechaRegistro,
    correo = correo,
    nombre = nombre,
    apellido1 = apellido1,
    apellido2 = apellido2,
    edad = edad,
    peso = peso,
    altura = altura
)