package prade.fitapp.comidas

import org.springframework.format.annotation.DateTimeFormat
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.time.LocalDate
import java.util.*

@RestController
@RequestMapping("/api/v1/usuarios/{uuid}/comidas")
class ComidaControlador(
    private val servicio: IComidaServicio
) {
    @GetMapping
    fun devolverComidas(
        @PathVariable("uuid") usuarioUUID: UUID,
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) fecha: LocalDate? = null
    ): ResponseEntity<List<ComidaDTO>> = ResponseEntity.ok(servicio.devolverComidasUsuario(usuarioUUID, fecha))

    @PostMapping
    fun crearComida(
        @PathVariable("uuid") usuarioUUID: UUID, @RequestBody request: CrearComidaRequest
    ): ResponseEntity<ComidaDTO> {
        val comida = servicio.crearComidaUsuario(usuarioUUID, request)
        return ResponseEntity.status(HttpStatus.CREATED).body(comida)
    }

    @PutMapping("/{comidaUuid}")
    fun actualizarComida(
        @PathVariable("uuid") usuarioUUID: UUID,
        @PathVariable comidaUuid: UUID,
        @RequestBody request: ActualizarComidaRequest
    ): ResponseEntity<ComidaDTO> = ResponseEntity.ok(servicio.actualizarComidaUsuario(usuarioUUID, comidaUuid, request))

    @DeleteMapping("/{comidaUuid}")
    fun eliminarComida(
        @PathVariable("uuid") usuarioUUID: UUID, @PathVariable comidaUuid: UUID
    ): ResponseEntity<Void> {
        servicio.eliminarComida(usuarioUUID, comidaUuid)
        return ResponseEntity.noContent().build()
    }
}