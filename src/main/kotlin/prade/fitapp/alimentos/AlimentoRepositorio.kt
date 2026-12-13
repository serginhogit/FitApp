package prade.fitapp.alimentos

import org.springframework.data.jpa.repository.JpaRepository
import java.math.BigInteger

/**
 * Interfaz que se encarga de hacer consultas sobre alimentos a la base de datos.
 *
 * @author Sergio Pradeda
 */
interface AlimentoRepositorio : JpaRepository<AlimentoEntidad, BigInteger> {
    fun findFirstByNombreAndTipoWithinIgnoreCase(nombre: String?, tipo: TipoAlimentos?): List<AlimentoEntidad>
    fun findByEstadoContainingIgnoreCase(estado: EstadoAlimentos): MutableList<AlimentoEntidad>
}