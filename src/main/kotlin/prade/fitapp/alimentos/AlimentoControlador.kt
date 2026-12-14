package prade.fitapp.alimentos

import jakarta.websocket.server.PathParam
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.util.*

@RestController
@RequestMapping("/api/v1/alimentos")
class AlimentoControlador(
    private val servicio: IAlimentoServicio
) {
    @GetMapping
    fun devolverAlimentos(
        @RequestParam(required = false) nombre: String, @RequestParam(required = false) tipo: String
    ): List<AlimentoDTO> = if ((nombre.isBlank()).and(tipo.isBlank())
            .and(TipoAlimentos.entries.any { it != TipoAlimentos.valueOf(tipo.uppercase()) })
    ) servicio.devolverAlimentos() else servicio.devolverAlimentos(
        nombre, TipoAlimentos.valueOf(tipo.uppercase())
    )

    @GetMapping("/{id}")
    fun devolverAlimento(@PathVariable id: Long): ResponseEntity<AlimentoDTO> {
        val alimento = servicio.devolverAlimento(id)
        return if (alimento != null) ResponseEntity.ok(alimento) else ResponseEntity.notFound().build()
    }

    @GetMapping("/pendientes")
    fun devolverPendientes() = servicio.devolverAlimentosPendientes()

    @PostMapping
    fun crearAlimento(
        @PathParam("uuid") usuarioUUID: UUID, @RequestBody request: CrearAlimentoRequest
    ): ResponseEntity<AlimentoDTO> {
        val alimento = servicio.crearAlimento(request, usuarioUUID)
        return ResponseEntity.status(HttpStatus.CREATED).body(alimento)
    }

    @PutMapping("/{id}")
    fun actualizarAlimento(
        @PathVariable id: Long, @PathParam("uuid") usuarioUUID: UUID, @RequestBody request: ActualizarAlimentoRequest
    ): ResponseEntity<AlimentoDTO> {
        val alimento = servicio.actualizarAlimento(id, request, usuarioUUID)
        return ResponseEntity.ok(alimento)
    }

    @PutMapping("/{id}/aprobar")
    fun aprobarAlimento(
        @PathVariable id: Long, @PathParam("uuid") usuarioUUID: UUID
    ): ResponseEntity<AlimentoDTO> {
        val alimento = servicio.aprobarAlimento(id, usuarioUUID)
        return ResponseEntity.ok(alimento)
    }

    @DeleteMapping("/{id}")
    fun eliminarAlimento(@PathVariable id: Long, @PathParam("uuid") usuarioUUID: UUID): ResponseEntity<Void> {
        servicio.eliminarAlimento(id, usuarioUUID)
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build()
    }
}