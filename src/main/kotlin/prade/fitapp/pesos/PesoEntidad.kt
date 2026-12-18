package prade.fitapp.pesos

import jakarta.persistence.*
import prade.fitapp.common.config.DBSchemas
import prade.fitapp.usuarios.UsuarioEntidad
import java.time.LocalDate

@Entity
@Table(
    name = "pesos",
    schema = DBSchemas.FITAPP,
    uniqueConstraints = [UniqueConstraint(columnNames = ["usuario_id", "fecha"])]
)
class PesoEntidad(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) var id: Long? = null,

    @Column(nullable = false) var peso: Int,

    @Column(nullable = false) var fecha: LocalDate,

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "usuario_id", nullable = false) var usuario: UsuarioEntidad
)