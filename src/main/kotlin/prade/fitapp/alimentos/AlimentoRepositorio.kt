package prade.fitapp.alimentos

import org.springframework.data.jpa.repository.JpaRepository

interface AlimentoRepositorio : JpaRepository<AlimentoEntidad, Long> {
    fun findByNombreIgnoreCase(nombre: String): AlimentoEntidad?
    fun findByAprobadoTrue(): List<AlimentoEntidad>
    fun findByAprobadoFalse(): List<AlimentoEntidad>
    fun findByNombreContainingIgnoreCaseAndAprobadoTrue(nombre: String): List<AlimentoEntidad>
}