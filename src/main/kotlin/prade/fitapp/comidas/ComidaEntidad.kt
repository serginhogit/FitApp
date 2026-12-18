package prade.fitapp.comidas

import jakarta.persistence.*
import org.hibernate.annotations.UuidGenerator
import prade.fitapp.alimentos.AlimentoEntidad
import prade.fitapp.common.config.DBSchemas
import prade.fitapp.usuarios.UsuarioEntidad
import java.time.LocalDateTime
import java.util.*

@Entity
@Table(name = "comida_usuarios", schema = DBSchemas.FITAPP)
class ComidaUsuarioEntidad(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) var id: Long? = null,

    @UuidGenerator @Column(nullable = false, unique = true) var uuid: UUID? = null,

    @Column(name = "fecha_comida", nullable = false) var fechaComida: LocalDateTime,

    @Enumerated(EnumType.STRING) @Column(name = "tipo_comida", nullable = false, length = 30)
    var tipoComida: TipoComida,

    @Column(name = "calorias_totales", nullable = false) var caloriasTotales: Int = 0,

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "usuario_id", nullable = false) var usuario: UsuarioEntidad,

    @OneToMany(mappedBy = "comida", cascade = [CascadeType.ALL], orphanRemoval = true)
    var alimentos: MutableList<ComidaAlimentoEntidad> = mutableListOf()
) {
    fun agregarAlimento(alimento: AlimentoEntidad, cantidadGramos: Int) {
        require(cantidadGramos > 0) { "La cantidad en gramos debe ser mayor que 0" }
        val linea = ComidaAlimentoEntidad(
            comida = this,
            alimento = alimento,
            cantidadGramos = cantidadGramos,
            calorias = escalarPor100g(alimento.calorias100g, cantidadGramos),
            proteinas = escalarPor100g(alimento.proteinas100g, cantidadGramos),
            carbohidratos = escalarPor100g(alimento.carbohidratos100g, cantidadGramos),
            grasas = escalarPor100g(alimento.grasas100g, cantidadGramos)
        )
        alimentos.add(linea)
        recalcularTotales()
    }

    fun reemplazarAlimentos(nuevos: List<Pair<AlimentoEntidad, Int>>) {
        alimentos.clear()
        nuevos.forEach { (alimento, gramos) -> agregarAlimento(alimento, gramos) }
        recalcularTotales()
    }

    fun recalcularTotales() {
        caloriasTotales = alimentos.sumOf { it.calorias }
    }
}

@Entity
@Table(name = "comida_alimentos", schema = DBSchemas.FITAPP)
class ComidaAlimentoEntidad(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) var id: Long? = null,

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "comida_id", nullable = false)
    var comida: ComidaUsuarioEntidad,

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "alimento_id", nullable = false)
    var alimento: AlimentoEntidad,

    @Column(name = "cantidad_gramos", nullable = false) var cantidadGramos: Int,

    @Column(nullable = false) var calorias: Int,

    @Column(nullable = false) var proteinas: Int,

    @Column(nullable = false) var carbohidratos: Int,

    @Column(nullable = false) var grasas: Int
)

private fun escalarPor100g(valor100g: Int, gramos: Int): Int = ((valor100g.toLong() * gramos + 50) / 100).toInt()

enum class TipoComida {
    DESAYUNO, ALMUERZO, MERIENDA, CENA, SNACK
}