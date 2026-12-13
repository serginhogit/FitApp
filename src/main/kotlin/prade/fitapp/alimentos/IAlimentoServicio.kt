package prade.fitapp.alimentos

import java.math.BigInteger
import java.util.*

/**
 *
 * Interfaz que se encarga de esquematizar el proceso del servicio sobre los endpoints del controlador de Alimentos.
 *
 * @author Sergio Pradeda
 */
interface IAlimentoServicio {
    /**
     * Devuelve una lista de alimentos.
     *
     * @return Lista de AlimentoDTO
     */
    fun devolverAlimentos(): List<AlimentoDTO>

    /**
     * Devuelve una lista de alimentos filtrados por su nombre y/o tipo
     *
     * @param nombre
     * @param tipo
     * @return Lista de AlimentoDTO
     */
    fun devolverAlimentos(nombre: String?, tipo: TipoAlimentos?): List<AlimentoDTO>

    /**
     * Devuelve un alimento buscándolo por su ID. Si no lo encuentra devuelve null.
     *
     * @param uuid
     * @return AlimentoDTO o Null
     */
    fun devolverAlimento(id: BigInteger): AlimentoDTO?

    /**
     * Devuelve una lista de alimentos los cuales aún no han sido aprobados por un
     * administrador
     *
     * @return Lista de AlimentoDTO
     */
    fun devolverAlimentosPendientes(): List<AlimentoDTO>

    /**
     * Crea y devuelve el alimento. Requiere de un request para que el alimento pueda ser creado.
     * Basándose en el UUID del usuario el tipo del alimento podrá ser aprobado o pendiente.
     *
     * @param request
     * @param usuarioUUID
     * @return AlimentoDTO
     */
    fun crearAlimento(request: CrearAlimentoRequest, usuarioUUID: UUID): AlimentoDTO

    /**
     * Actualiza y devuelve el alimento. Requiere de un ID para encontrar el alimento, de un request
     * para que el alimento pueda ser actualizado y del UUID del usuario para certificar el cambio.
     * Todos los administradores podrán actualizar el alimento de cualquier usuario.
     *
     * @param idAlimento
     * @param request
     * @param usuarioUUID
     * @return AlimentoDTO
     */
    fun actualizarAlimento(idAlimento: BigInteger, request: ActualizarAlimentoRequest, usuarioUUID: UUID): AlimentoDTO

    /**
     * Aprueba el alimento. Requiere del ID del alimento y de un UUID de usuario para
     * certificar que sea un administrador.
     *
     * @param idAlimento
     * @param usuarioUUID
     * @return AlimentoDTO
     */
    fun aprobarAlimento(idAlimento: BigInteger, usuarioUUID: UUID): AlimentoDTO

    /**
     * Elimina el alimento. Requiere del ID del alimento y del UUID del usuario para que
     * ningún usuario sin permisos pueda borrar cualquier alimento.
     *
     * @param uuid
     * @param request
     * @return UsuarioDTO
     */
    fun eliminarAlimento(idAlimento: BigInteger, usuarioUUID: UUID)
}