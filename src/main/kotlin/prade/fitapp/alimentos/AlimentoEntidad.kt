package prade.fitapp.alimentos

import jakarta.persistence.*
import prade.fitapp.common.config.DBSchemas
import prade.fitapp.usuarios.UsuarioEntidad

/**
 * Clase que maneja la tabla de alimentos.
 *
 * @author Sergio Pradeda
 */
@Entity
@Table(name = "alimentos", schema = DBSchemas.FITAPP)
class AlimentoEntidad(
    /**
     * Identificador único y privado para enlazar joins.
     */
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) var id: Long? = null,
    /**
     * Valor de nombre del alimento.
     */
    @Column(nullable = false, columnDefinition = "text") var nombre: String,
    /**
     * Valor enumerado del tipo de alimento.
     * Puede ser nulo.
     *
     * @see TipoAlimentos
     */
    @Enumerated(EnumType.STRING) @Column(length = 30) var tipo: TipoAlimentos? = null,
    /**
     * Valor de calorías en proporciones de 100 g.
     */
    @Column(name = "calorias_100g", nullable = false) var calorias100g: Short,
    /**
     * Valor de proteínas en proporciones de 100 g.
     */
    @Column(name = "proteinas_100g", nullable = false) var proteinas100g: Short,
    /**
     * Valor de carbohidratos en proporciones de 100 g.
     */
    @Column(name = "carbohidratos_100g", nullable = false) var carbohidratos100g: Short,
    /**
     * Valor de grasas en proporciones de 100 g.
     */
    @Column(name = "grasas_100g", nullable = false) var grasas100g: Short,
    /**
     * Valor enumerado del estado del alimento
     *
     * @see EstadoAlimentos
     */
    @Enumerated(EnumType.ORDINAL) @Column(nullable = false) var estado: EstadoAlimentos,
    /**
     * Clave foránea que identifica a la clave id de usuario
     *
     * @see prade.fitapp.usuarios.UsuarioEntidad
     */
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "usuario_id") var usuario: UsuarioEntidad? = null
)

/**
 * Enumeración que clasifica los alimentos en diferentes tipos
 *
 * @sample TipoAlimentos.VERDURA
 * @sample TipoAlimentos.CARNE
 * @sample TipoAlimentos.PESCADO
 * @sample TipoAlimentos.FRUTA
 * @sample TipoAlimentos.LEGUMBRE
 */
enum class TipoAlimentos { VERDURA, CARNE, PESCADO, FRUTA, LEGUMBRE }

/**
 * Enumeración que clasifica los alimentos en diferentes estados con base a
 * estar aprobados o no en la base de datos.
 *
 * @sample EstadoAlimentos.APROBADO
 * @sample EstadoAlimentos.PENDIENTE
 * @sample EstadoAlimentos.RECHAZADO
 */
enum class EstadoAlimentos { APROBADO, PENDIENTE, RECHAZADO }