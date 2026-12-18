package prade.fitapp.pesos

import org.springframework.format.annotation.DateTimeFormat
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.time.LocalDate
import java.util.*

@RestController
@RequestMapping("/api/v1/usuarios/{uuid}/peso")
class PesoControlador(
    private val servicio: IPesoServicio
) {
    @GetMapping
    fun devolverHistorial(
        @PathVariable("uuid") usuarioUUID: UUID
    ): ResponseEntity<List<PesoDTO>> = ResponseEntity.ok(servicio.devolverHistorialPeso(usuarioUUID))

    @PostMapping
    fun registrarPeso(
        @PathVariable("uuid") usuarioUUID: UUID, @RequestBody request: RegistrarPesoRequest
    ): ResponseEntity<PesoDTO> {
        val peso = servicio.registrarPeso(usuarioUUID, request)
        return ResponseEntity.status(HttpStatus.CREATED).body(peso)
    }

    @PutMapping("/{fecha}")
    fun actualizarPeso(
        @PathVariable("uuid") usuarioUUID: UUID,
        @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) fecha: LocalDate,
        @RequestBody request: ActualizarPesoRequest
    ): ResponseEntity<PesoDTO> = ResponseEntity.ok(servicio.actualizarPeso(usuarioUUID, fecha, request))

    @DeleteMapping("/{fecha}")
    fun eliminarPeso(
        @PathVariable("uuid") usuarioUUID: UUID,
        @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) fecha: LocalDate
    ): ResponseEntity<Void> {
        servicio.eliminarPeso(usuarioUUID, fecha)
        return ResponseEntity.noContent().build()
    }
}