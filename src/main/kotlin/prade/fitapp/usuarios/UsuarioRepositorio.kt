package prade.fitapp.usuarios

import org.springframework.data.jpa.repository.JpaRepository
import java.math.BigInteger
import java.util.*

/**
 * Interfaz que se encarga de hacer consultas sobre usuario a la base de datos.
 *
 * @author Sergio Pradeda
 */
interface UsuarioRepositorio : JpaRepository<UsuarioEntidad, BigInteger> {
    /**
     * Busca al usuario por el UUID.
     *
     * @return UsuarioEntidad si existe, nulo si no existe.
     */
    fun findByUuid(uuid: UUID): UsuarioEntidad?

    /**
     * Comprueba si el usuario existe buscándolo por el correo.
     *
     * @return TRUE si el usuario existe, FALSE si no existe.
     */
    fun existsByCorreo(correo: String): Boolean
    fun existsByUuid(uuid: UUID): Boolean
}