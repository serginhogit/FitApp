package prade.fitapp.comidas

import java.time.LocalDateTime
import java.util.*

data class ComidaAlimentoRequest(
    val alimentoId: Long, val cantidadGramos: Int
)

data class CrearComidaRequest(
    val fechaComida: LocalDateTime, val tipoComida: TipoComida, val alimentos: List<ComidaAlimentoRequest>
)

data class ActualizarComidaRequest(
    val fechaComida: LocalDateTime? = null,
    val tipoComida: TipoComida? = null,
    val alimentos: List<ComidaAlimentoRequest>? = null
)

data class ComidaAlimentoDTO(
    val alimentoId: Long,
    val nombreAlimento: String,
    val cantidadGramos: Int,
    val calorias: Int,
    val proteinas: Int,
    val carbohidratos: Int,
    val grasas: Int
)

data class ComidaDTO(
    val uuid: UUID,
    val fechaComida: LocalDateTime,
    val tipoComida: TipoComida,
    val caloriasTotales: Int,
    val alimentos: List<ComidaAlimentoDTO>
)

fun ComidaAlimentoEntidad.aDTO() = ComidaAlimentoDTO(
    alimentoId = requireNotNull(alimento.id),
    nombreAlimento = alimento.nombre,
    cantidadGramos = cantidadGramos,
    calorias = calorias,
    proteinas = proteinas,
    carbohidratos = carbohidratos,
    grasas = grasas
)

fun ComidaUsuarioEntidad.aDTO() = ComidaDTO(
    uuid = requireNotNull(uuid),
    fechaComida = fechaComida,
    tipoComida = tipoComida,
    caloriasTotales = caloriasTotales,
    alimentos = alimentos.map { it.aDTO() })