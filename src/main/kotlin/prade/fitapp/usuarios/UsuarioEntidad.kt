package prade.fitapp.usuarios

import jakarta.persistence.*
import org.hibernate.annotations.UuidGenerator
import prade.fitapp.common.config.DBSchemas
import java.sql.Timestamp
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.*

/**
 * Clase que maneja la tabla de usuarios.
 *
 * @author Sergio Pradeda
 */
@Entity
@Table(name = "usuarios", schema = DBSchemas.USUARIOS)
class UsuarioEntidad(
    /**
     * Identificador único y privado para enlazar joins.
     */
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) var id: Long? = null,
    /**
     * Identificador único y público para consultas de api.
     */
    @UuidGenerator @Column(nullable = false, unique = true) var uuid: UUID? = null,
    /**
     * Valor de fecha de registro del usuario.
     */
    @Column(name = "fecha_registro", nullable = false) var fechaRegistro: LocalDateTime = LocalDateTime.now(),
    /**
     * Valor de correo electrónico del usuario.
     * Es único en cada usuario.
     */
    @Column(nullable = false, unique = true, columnDefinition = "text") var correo: String,
    /**
     * Valor de nombre del usuario.
     */
    @Column(nullable = false, columnDefinition = "text") var nombre: String,
    /**
     * Valor del primer apellido del usuario.
     */
    @Column(nullable = false, columnDefinition = "text") var apellido1: String,
    /**
     * Valor del segundo apellido del usuario.
     * Puede ser nulo.
     */
    @Column(columnDefinition = "text") var apellido2: String? = null,
    /**
     * Valor de fecha de nacimiento del usuario.
     */
    @Column(name = "fecha_nacimiento", nullable = false) var fechaNacimiento: LocalDate,
    /**
     * Valor de altura del usuario.
     */
    @Column(nullable = false) var altura: Short,
    /**
     * Valor de peso del usuario.
     */
    @Column(nullable = false) var peso: Short,
    /**
     * Valor enumerado de sexo de usuario.
     *
     * @see SexoUsuarios
     */
    @Enumerated(EnumType.ORDINAL) @Column(nullable = false) var sexo: SexoUsuarios,
    /**
     * Valor enumerado de objetivo del usuario.
     *
     * @see ObjetivoUsuarios
     */
    @Enumerated(EnumType.ORDINAL) @Column(nullable = false) var objetivo: ObjetivoUsuarios,
    /**
     * Valor enumerado del rol del usuario.
     *
     * @see RolesUsuarios
     */
    @Enumerated(EnumType.ORDINAL) @Column(nullable = false) var rol: RolesUsuarios,
    /**
     * Valor de fecha de baja del usuario. Puede ser nulo.
     */
    @Column(name = "fecha_baja") var fechaBaja: Timestamp? = null

)

/**
 * Enumeración sobre el tipo de sexo del usuario.
 *
 * @sample SexoUsuarios.MASCULINO
 * @sample SexoUsuarios.FEMENINO
 * @sample SexoUsuarios.OTRO
 */
enum class SexoUsuarios { MASCULINO, FEMENINO, OTRO }

/**
 * Enumeración sobre el tipo de objetivo del usuario.
 *
 * @sample ObjetivoUsuarios.PERDER_PESO
 * @sample ObjetivoUsuarios.MANTENER_PESO
 * @sample ObjetivoUsuarios.GANAR_MASA
 */
enum class ObjetivoUsuarios { PERDER_PESO, MANTENER_PESO, GANAR_MASA }

/**
 * Enumeración sobre el tipo de rol del usuario.
 *
 * @sample RolesUsuarios.USUARIO
 * @sample RolesUsuarios.ADMIN
 */
enum class RolesUsuarios { USUARIO, ADMIN }