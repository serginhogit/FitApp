package prade.fitapp.alimentos

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/v1/alimentos")
class AlimentoControlador(
    private val servicio: IAlimentoServicio
) {
    @GetMapping
    fun listarAprobados(@RequestParam(required = false) buscar: String?): List<AlimentoDTO> =
        servicio.obtenerAprobados(buscar)

    @GetMapping("/pendientes")
    fun listarPendientes(): List<AlimentoDTO> = servicio.obtenerPendientes()

    @GetMapping("/{id}")
    fun obtenerPorId(@PathVariable id: Long): ResponseEntity<AlimentoDTO> {
        val alimento = servicio.obtenerPorId(id) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(alimento)
    }

    @PostMapping
    fun crear(
        @RequestBody request: CrearAlimentoRequest, @RequestParam(defaultValue = "false") admin: Boolean
    ): ResponseEntity<AlimentoDTO> {
        val creado = servicio.crear(request, esAdmin = admin)
        return ResponseEntity.status(HttpStatus.CREATED).body(creado)
    }

    @PutMapping("/{id}")
    fun actualizar(
        @PathVariable id: Long, @RequestBody request: ActualizarAlimentoRequest
    ): ResponseEntity<AlimentoDTO> {
        val actualizado = servicio.actualizar(id, request) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(actualizado)
    }

    @PatchMapping("/{id}/aprobar")
    fun aprobar(@PathVariable id: Long): ResponseEntity<AlimentoDTO> {
        val aprobado = servicio.aprobar(id) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(aprobado)
    }

    @DeleteMapping("/{id}")
    fun eliminar(@PathVariable id: Long): ResponseEntity<Void> {
        return if (servicio.eliminar(id)) ResponseEntity.noContent().build()
        else ResponseEntity.notFound().build()
    }
}