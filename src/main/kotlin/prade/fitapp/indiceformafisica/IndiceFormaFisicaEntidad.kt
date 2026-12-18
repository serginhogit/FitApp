package prade.fitapp.indiceformafisica

import jakarta.persistence.*
import prade.fitapp.common.config.DBSchemas
import prade.fitapp.usuarios.UsuarioEntidad
import java.time.LocalDate

@Entity
@Table(
    name = "indice_forma_fisica",
    schema = DBSchemas.FITAPP,
    uniqueConstraints = [UniqueConstraint(columnNames = ["usuario_id", "fecha"])]
)
class IndiceFormaFisicaEntidad(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) var id: Long? = null,

    @Column(nullable = false) var fecha: LocalDate,

    @Column(nullable = false) var puntuacion: Int,

    @Enumerated(EnumType.STRING) @Column(nullable = false, length = 20) var categoria: Categoria,

    /** IMC multiplicado por 10 (ej. 245 = 24,5). */
    @Column(nullable = false) var imc: Int,

    /** Tasa metabólica basal en kcal/día. */
    @Column(nullable = false) var tmb: Int,

    /** Nivel de actividad en escala de 1 a 5 según pasos recientes. */
    @Column(name = "nivel_actividad", nullable = false) var nivelActividad: Int,

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "usuario_id", nullable = false) var usuario: UsuarioEntidad
)

enum class Categoria {
    BAJO, REGULAR, BUENO, OPTIMO
}