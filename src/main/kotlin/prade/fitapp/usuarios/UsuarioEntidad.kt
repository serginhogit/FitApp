package prade.fitapp.usuarios

import jakarta.persistence.*
import prade.fitapp.common.config.DBSchemas
import java.math.BigInteger
import java.sql.Timestamp
import java.time.LocalDateTime
import java.util.*

/**
 * Clase que maneja la tabla de usuarios.
 *
 * @see Entity
 */
@Entity
@Table(name = "usuarios", schema = DBSchemas.USUARIOS)
class UsuarioEntidad(
    /**
     * Identificador único y privado para enlazar joins
     */
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) var id: BigInteger? = null,
    /**
     * Identificador único y públic para consultas de api
     */
    @GeneratedValue(strategy = GenerationType.UUID) var uuid: UUID? = null,
    /**
     * Valor de fecha de registro del usuario
     * No puede ser nulo
     */
    @Column(name = "fecha_registro", nullable = false) var fechaRegistro: LocalDateTime = LocalDateTime.now(),
    /**
     * Valor de correo electrónico del usuario
     * Es único y no puede ser nulo
     */
    @Column(nullable = false, unique = true) var correo: String,
    /**
     * Valor de nombre del usuario
     */
    @Column(nullable = false) var nombre: String,
    /**
     * Valor del primer apellido del usuario
     */
    @Column(nullable = false) var apellido1: String,
    /**
     * Valor del segundo apellido del usuario
     */
    var apellido2: String? = null,
    /**
     * Valor de fecha de nacimiento del usuario
     */
    @Column(name = "fecha_nacimiento", nullable = false) var fechaNacimiento: LocalDateTime,
    /**
     * Valor de altura del usuario
     */
    @Column(nullable = false) var altura: Float,
    /**
     * Valor de peso del usuario
     */
    @Column(nullable = false) var peso: Float,
    /**
     * Valor enumerado de sexo de usuario
     */
    @Enumerated(EnumType.ORDINAL) @Column(nullable = false) var sexo: SexoUsuarios,
    /**
     * Valor enumerado de objetivo del usuario
     */
    @Enumerated(EnumType.ORDINAL) @Column(nullable = false) var objetivo: ObjetivoUsuarios,
    /**
     * Valor enumerado del rol del usuario
     */
    @Enumerated(EnumType.ORDINAL) @Column(nullable = false) var rol: RolesUsuarios,
    /**
     * Valor de fecha de baja del usuario
     */
    @Column(name = "fecha_baja") var fechaBaja: Timestamp? = null

)

enum class SexoUsuarios { MASCULINO, FEMENINO, OTRO }

enum class ObjetivoUsuarios { PERDER_PESO, MANTENER_PESO, GANAR_MASA }

enum class RolesUsuarios { USUARIO, ADMIN }