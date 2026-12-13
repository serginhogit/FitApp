package prade.fitapp.alimentos

import prade.fitapp.usuarios.ObjetivoUsuarios
import prade.fitapp.usuarios.RolesUsuarios
import prade.fitapp.usuarios.SexoUsuarios
import java.math.BigInteger
import java.time.LocalDateTime
import java.util.*

/**
 * Clase que transformar la entidad de alimento en un objeto.
 *
 * @author Sergio Pradeda
 */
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

data class CrearAlimentoRequest(
    val nombre: String,
    val tipo: TipoAlimentos?,
    val calorias100g: Float,
    val proteinas100g: Float,
    val carbohidratos100g: Float,
    val grasas100g: Float,
    val usuarioId: UUID?
)

data class ActualizarAlimentoRequest(
    val nombre: String,
    val tipo: TipoAlimentos?,
    val calorias100g: Float,
    val proteinas100g: Float,
    val carbohidratos100g: Float,
    val grasas100g: Float,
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
    usuarioId = usuarioId
)