package prade.fitapp.alimentos

import org.springframework.data.jpa.repository.JpaRepository

/**
 * Interfaz que se encarga de hacer consultas sobre alimentos a la base de datos.
 *
 * @author Sergio Pradeda
 */
interface AlimentoRepositorio : JpaRepository<AlimentoEntidad, Long> {
    fun findByNombreContainingIgnoreCaseAndTipo(nombre: String?, tipo: TipoAlimentos?): List<AlimentoEntidad>
    fun findByEstado(estado: EstadoAlimentos): List<AlimentoEntidad>
}