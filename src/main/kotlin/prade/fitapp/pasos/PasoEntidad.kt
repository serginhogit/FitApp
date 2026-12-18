package prade.fitapp.pasos

import jakarta.persistence.*
import prade.fitapp.common.config.DBSchemas
import prade.fitapp.usuarios.UsuarioEntidad
import java.time.LocalDate

@Entity
@Table(
    name = "pasos",
    schema = DBSchemas.FITAPP,
    uniqueConstraints = [UniqueConstraint(columnNames = ["usuario_id", "fecha"])]
)
class PasoEntidad(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) var id: Long? = null,

    @Column(nullable = false) var fecha: LocalDate,

    @Column(name = "total_pasos", nullable = false) var totalPasos: Int,
    @Column(name = "distancia_recorrida", nullable = false) var distanciaRecorrida: Int,

    @Column(name = "calorias_quemadas", nullable = false) var caloriasQuemadas: Int,

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "usuario_id", nullable = false) var usuario: UsuarioEntidad
)