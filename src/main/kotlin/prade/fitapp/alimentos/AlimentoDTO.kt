package prade.fitapp.alimentos

import java.util.UUID

data class AlimentoDTO(
    val id: Long,
    val nombre: String,
    val calorias: Int,
    val tipo: String?,
    val aprobado: Boolean,
    val usuarioId: UUID?
)

data class CrearAlimentoRequest(
    val nombre: String,
    val calorias: Int,
    val tipo: String? = null,
    val usuarioId: UUID? = null
)

data class ActualizarAlimentoRequest(
    val nombre: String,
    val calorias: Int,
    val tipo: String? = null
)

fun AlimentoEntidad.aAlimentoDTO() = AlimentoDTO(
    id = requireNotNull(id),
    nombre = nombre,
    calorias = calorias,
    tipo = tipo,
    aprobado = aprobado,
    usuarioId = usuarioId
)