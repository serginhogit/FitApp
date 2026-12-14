package prade.fitapp.alimentos

import java.util.*

/**
 * Clase que transformar la entidad de alimento en un objeto.
 *
 * @author Sergio Pradeda
 */
data class AlimentoDTO(
    val id: Long,
    val nombre: String,
    val tipo: TipoAlimentos?,
    val calorias100g: Short,
    val proteinas100g: Short,
    val carbohidratos100g: Short,
    val grasas100g: Short,
    val estado: EstadoAlimentos,
)

data class CrearAlimentoRequest(
    val nombre: String,
    val tipo: TipoAlimentos?,
    val calorias100g: Short,
    val proteinas100g: Short,
    val carbohidratos100g: Short,
    val grasas100g: Short,
    val usuarioUUID: UUID?
)

data class ActualizarAlimentoRequest(
    val nombre: String,
    val tipo: TipoAlimentos?,
    val calorias100g: Short,
    val proteinas100g: Short,
    val carbohidratos100g: Short,
    val grasas100g: Short,
    val usuarioUUID: UUID?
)

/**
 * Proceso que se encarga de convertir la entidad de usuario en dto.
 *
 * @return AlimentoDTO
 */
fun AlimentoEntidad.aAlimentoDTO() = AlimentoDTO(
    id = requireNotNull(id),
    nombre = nombre,
    tipo = tipo,
    calorias100g = calorias100g,
    proteinas100g = proteinas100g,
    carbohidratos100g = carbohidratos100g,
    grasas100g = grasas100g,
    estado = estado,
)