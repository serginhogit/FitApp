package prade.fitapp.alimentos

import java.math.BigInteger
import java.util.*

data class AlimentoDTO(
    val id: BigInteger,
    val nombre: String,
    val tipo: TipoAlimentos?,
    val calorias100g: Float,
    val proteinas100g: Float,
    val carbohidratos100g: Float,
    val grasas100g: Float,
    val estado: EstadoAlimentos,
    val usuarioId: UUID?
)

fun AlimentoEntidad.aAlimentoDTO() = AlimentoDTO(
    id = requireNotNull(id),
    nombre = nombre,
    tipo = tipo,
    calorias100g = calorias100g,
    proteinas100g = proteinas100g,
    carbohidratos100g = carbohidratos100g,
    grasas100g = grasas100g,
    estado = estado,
    usuarioId = usuarioId
)