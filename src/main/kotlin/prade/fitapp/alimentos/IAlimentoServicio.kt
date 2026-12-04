package prade.fitapp.alimentos

interface IAlimentoServicio {
    fun obtenerAprobados(busqueda: String? = null): List<AlimentoDTO>
    fun obtenerPendientes(): List<AlimentoDTO>
    fun obtenerPorId(id: Long): AlimentoDTO?
    fun crear(request: CrearAlimentoRequest, esAdmin: Boolean = false): AlimentoDTO
    fun actualizar(id: Long, request: ActualizarAlimentoRequest): AlimentoDTO?
    fun aprobar(id: Long): AlimentoDTO?
    fun eliminar(id: Long): Boolean
}