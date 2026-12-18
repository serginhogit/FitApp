package prade.fitapp.alimentos

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.util.*

/**
 * Controlador que se encarga de realizar las peticiones API de los alimentos.
 *
 * @author Sergio Pradeda
 */
@RestController
@RequestMapping("/api/v1/alimentos")
class AlimentoControlador(
    private val servicio: IAlimentoServicio
) {
    @GetMapping
    fun devolverAlimentos(
        @RequestParam(required = false) nombre: String? = null, @RequestParam(required = false) tipo: String? = null
    ): ResponseEntity<List<AlimentoDTO>> {
        val tipoEnum = if (tipo.isNullOrBlank()) null
        else {
            TipoAlimentos.entries.find { it.name.equals(tipo.trim(), ignoreCase = true) }
                ?: return ResponseEntity.badRequest().build()
        }
        return ResponseEntity.ok(servicio.devolverAlimentos(nombre, tipoEnum))
    }


    @GetMapping("/{id}")
    fun devolverAlimento(@PathVariable id: Long): ResponseEntity<AlimentoDTO> {
        val alimento = servicio.devolverAlimento(id)
        return if (alimento != null) ResponseEntity.ok(alimento) else ResponseEntity.notFound().build()
    }

    @GetMapping("/pendientes")
    fun devolverPendientes() = servicio.devolverAlimentosPendientes()

    @PostMapping
    fun crearAlimento(
        @RequestParam("uuid") usuarioUUID: UUID, @RequestBody request: CrearAlimentoRequest
    ): ResponseEntity<AlimentoDTO> {
        val alimento = servicio.crearAlimento(request, usuarioUUID)
        return ResponseEntity.status(HttpStatus.CREATED).body(alimento)
    }

    @PutMapping("/{id}")
    fun actualizarAlimento(
        @PathVariable id: Long, @RequestParam("uuid") usuarioUUID: UUID, @RequestBody request: ActualizarAlimentoRequest
    ): ResponseEntity<AlimentoDTO> {
        val alimento = servicio.actualizarAlimento(id, request, usuarioUUID)
        return ResponseEntity.ok(alimento)
    }

    @PutMapping("/{id}/aprobar")
    fun aprobarAlimento(
        @PathVariable id: Long, @RequestParam("uuid") usuarioUUID: UUID
    ): ResponseEntity<AlimentoDTO> {
        val alimento = servicio.aprobarAlimento(id, usuarioUUID)
        return ResponseEntity.ok(alimento)
    }

    @DeleteMapping("/{id}")
    fun eliminarAlimento(@PathVariable id: Long, @RequestParam("uuid") usuarioUUID: UUID): ResponseEntity<Void> {
        servicio.eliminarAlimento(id, usuarioUUID)
        return ResponseEntity.noContent().build()
    }
}