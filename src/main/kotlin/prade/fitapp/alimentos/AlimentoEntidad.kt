package prade.fitapp.alimentos

import jakarta.persistence.*
import prade.fitapp.common.config.DBSchemas
import java.math.BigInteger
import java.util.*

/**
 * Clase que maneja la tabla de alimentos.
 *
 * @see Entity
 */
@Entity
@Table(name = "alimentos", schema = DBSchemas.FITAPP)
class AlimentoEntidad(
    /**
     * Identificador único y privado para enlazar joins
     */
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) var id: BigInteger? = null,
    /**
     * Valor de nombre del alimento
     */
    @Column(nullable = false) var nombre: String,
    /**
     * Valor enumerado del tipo de alimento
     *
     * @see TipoAlimentos
     */
    @Enumerated(EnumType.STRING) var tipo: TipoAlimentos? = null,
    /**
     * Valor de calorías en proporciones de 100 g
     */
    @Column(name = "calorías_100g", nullable = false) var calorias100g: Float,
    /**
     * Valor de proteínas en proporciones de 100 g
     */
    @Column(name = "proteínas_100g", nullable = false) var proteinas100g: Float,
    /**
     * Valor de carbohidratos en proporciones de 100 g
     */
    @Column(name = "carbohidratos_100g", nullable = false) var carbohidratos100g: Float,
    /**
     * Valor de grasas en proporciones de 100 g
     */
    @Column(name = "grasas_100g", nullable = false) var grasas100g: Float,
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
    @Column(name = "usuario_id") var usuarioId: UUID? = null
)

/**
 * Enumeración que clasifica los alimentos en diferentes tipos
 */
enum class TipoAlimentos { VERDURA, CARNE, PESCADO, FRUTA, LEGUMBRE }

/**
 * Enumeración que clasifica los alimentos en diferentes estados con base a estar aprobados o no en la BBDD
 */
enum class EstadoAlimentos { APROBADO, PENDIENTE, RECHAZADO }