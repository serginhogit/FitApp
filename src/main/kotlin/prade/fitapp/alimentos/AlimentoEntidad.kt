package prade.fitapp.alimentos

import jakarta.persistence.*
import prade.fitapp.common.config.DBSchemas
import java.util.*

@Entity
@Table(name = "alimentos", schema = DBSchemas.FITAPP)
class AlimentoEntidad(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) var id: Long? = null,

    @Column(nullable = false, columnDefinition = "TEXT") var nombre: String,

    @Column(nullable = false) var calorias: Int,

    @Column(columnDefinition = "TEXT") var tipo: String? = null,

    @Column(nullable = false) var aprobado: Boolean = false,

    @Column(name = "usuario_id") var usuarioId: UUID? = null
)