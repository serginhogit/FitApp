package prade.fitapp.pasos

import org.springframework.format.annotation.DateTimeFormat
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.time.LocalDate
import java.util.*

@RestController
@RequestMapping("/api/v1/usuarios/{uuid}/pasos")
class PasoControlador(
    private val servicio: IPasoServicio
) {
    @GetMapping(params = ["!fecha"])
    fun devolverHistorial(
        @PathVariable("uuid") usuarioUUID: UUID
    ): ResponseEntity<List<PasoDTO>> = ResponseEntity.ok(servicio.devolverPasosUsuario(usuarioUUID))

    @GetMapping(params = ["fecha"])
    fun devolverPorFecha(
        @PathVariable("uuid") usuarioUUID: UUID,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) fecha: LocalDate
    ): ResponseEntity<PasoDTO> {
        val paso = servicio.devolverPasosPorFecha(usuarioUUID, fecha) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(paso)
    }

    @PostMapping
    fun registrarPasos(
        @PathVariable("uuid") usuarioUUID: UUID, @RequestBody request: RegistrarPasosRequest
    ): ResponseEntity<PasoDTO> {
        val paso = servicio.registrarPasos(usuarioUUID, request)
        return ResponseEntity.status(HttpStatus.CREATED).body(paso)
    }

    @PutMapping("/{fecha}")
    fun actualizarPasos(
        @PathVariable("uuid") usuarioUUID: UUID,
        @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) fecha: LocalDate,
        @RequestBody request: ActualizarPasosRequest
    ): ResponseEntity<PasoDTO> = ResponseEntity.ok(servicio.actualizarPasos(usuarioUUID, fecha, request))

    @DeleteMapping("/{fecha}")
    fun eliminarPasos(
        @PathVariable("uuid") usuarioUUID: UUID,
        @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) fecha: LocalDate
    ): ResponseEntity<Void> {
        servicio.eliminarPasos(usuarioUUID, fecha)
        return ResponseEntity.noContent().build()
    }
}