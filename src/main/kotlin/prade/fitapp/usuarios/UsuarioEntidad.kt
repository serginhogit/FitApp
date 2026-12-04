package prade.fitapp.usuarios

import jakarta.persistence.*
import prade.fitapp.common.config.DBSchemas
import java.time.LocalDateTime
import java.util.UUID

@Entity
@Table(name = "usuarios", schema = DBSchemas.USUARIOS)
class UsuarioEntidad(
    @Id @GeneratedValue(strategy = GenerationType.UUID) var id: UUID? = null,

    @Column(name = "fecha_registro", nullable = false) var fechaRegistro: LocalDateTime = LocalDateTime.now(),

    @Column(nullable = false, unique = true, columnDefinition = "TEXT") var correo: String,

    @Column(nullable = false, columnDefinition = "TEXT") var nombre: String,

    @Column(nullable = false, columnDefinition = "TEXT") var apellido1: String,

    @Column(columnDefinition = "TEXT") var apellido2: String? = null,

    @Column(nullable = false) var edad: Int,

    @Column(nullable = false) var peso: Float,

    @Column(nullable = false) var altura: Float
)