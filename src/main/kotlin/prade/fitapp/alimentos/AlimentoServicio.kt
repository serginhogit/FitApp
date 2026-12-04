package prade.fitapp.alimentos

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class AlimentoServicio(
    private val repositorio: AlimentoRepositorio
) : IAlimentoServicio {

    @Transactional(readOnly = true)
    override fun obtenerAprobados(busqueda: String?): List<AlimentoDTO> {
        val lista = if (busqueda.isNullOrBlank()) {
            repositorio.findByAprobadoTrue()
        } else {
            repositorio.findByNombreContainingIgnoreCaseAndAprobadoTrue(busqueda.trim())
        }
        return lista.map { it.aAlimentoDTO() }
    }

    @Transactional(readOnly = true)
    override fun obtenerPendientes(): List<AlimentoDTO> =
        repositorio.findByAprobadoFalse().map { it.aAlimentoDTO() }

    @Transactional(readOnly = true)
    override fun obtenerPorId(id: Long): AlimentoDTO? =
        repositorio.findById(id).orElse(null)?.aAlimentoDTO()

    @Transactional
    override fun crear(request: CrearAlimentoRequest, esAdmin: Boolean): AlimentoDTO {
        val nombreLimpio = request.nombre.trim()
        require(nombreLimpio.isNotEmpty()) { "El nombre del alimento es obligatorio" }
        require(request.calorias >= 0) { "Las calorías no pueden ser negativas" }
        require(repositorio.findByNombreIgnoreCase(nombreLimpio) == null) {
            "Ya existe un alimento con el nombre '$nombreLimpio'"
        }

        val nuevo = AlimentoEntidad(
            nombre = nombreLimpio,
            calorias = request.calorias,
            tipo = request.tipo?.trim()?.takeIf { it.isNotEmpty() },
            aprobado = esAdmin,
            usuarioId = request.usuarioId
        )
        return repositorio.save(nuevo).aAlimentoDTO()
    }

    @Transactional
    override fun actualizar(id: Long, request: ActualizarAlimentoRequest): AlimentoDTO? {
        val existente = repositorio.findById(id).orElse(null) ?: return null
        val nombreLimpio = request.nombre.trim()
        require(nombreLimpio.isNotEmpty()) { "El nombre del alimento es obligatorio" }
        require(request.calorias >= 0) { "Las calorías no pueden ser negativas" }

        val duplicado = repositorio.findByNombreIgnoreCase(nombreLimpio)
        require(duplicado == null || duplicado.id == id) {
            "Ya existe otro alimento con el nombre '$nombreLimpio'"
        }

        existente.nombre = nombreLimpio
        existente.calorias = request.calorias
        existente.tipo = request.tipo?.trim()?.takeIf { it.isNotEmpty() }

        return repositorio.save(existente).aAlimentoDTO()
    }

    @Transactional
    override fun aprobar(id: Long): AlimentoDTO? {
        val existente = repositorio.findById(id).orElse(null) ?: return null
        existente.aprobado = true
        return repositorio.save(existente).aAlimentoDTO()
    }

    @Transactional
    override fun eliminar(id: Long): Boolean {
        if (!repositorio.existsById(id)) return false
        repositorio.deleteById(id)
        return true
    }
}