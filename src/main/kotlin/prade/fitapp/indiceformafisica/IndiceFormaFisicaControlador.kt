package prade.fitapp.indiceformafisica

import org.springframework.format.annotation.DateTimeFormat
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.time.LocalDate
import java.util.*

@RestController
@RequestMapping("/api/v1/usuarios/{uuid}/indice-forma-fisica")
class IndiceFormaFisicaControlador(
    private val servicio: IIndiceFormaFisicaServicio
) {
    @GetMapping(params = ["!fecha"])
    fun devolverHistorico(
        @PathVariable("uuid") usuarioUUID: UUID
    ): ResponseEntity<List<IndiceFormaFisicaDTO>> = ResponseEntity.ok(servicio.devolverHistorico(usuarioUUID))

    @GetMapping(params = ["fecha"])
    fun devolverPorFecha(
        @PathVariable("uuid") usuarioUUID: UUID,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) fecha: LocalDate
    ): ResponseEntity<IndiceFormaFisicaDTO> {
        val indice = servicio.devolverPorFecha(usuarioUUID, fecha) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(indice)
    }

    @GetMapping("/actual")
    fun calcularActual(
        @PathVariable("uuid") usuarioUUID: UUID
    ): ResponseEntity<IndiceFormaFisicaDTO> = ResponseEntity.ok(servicio.calcularActual(usuarioUUID))

    @PostMapping
    fun guardarOActualizar(
        @PathVariable("uuid") usuarioUUID: UUID,
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) fecha: LocalDate? = null
    ): ResponseEntity<IndiceFormaFisicaDTO> =
        ResponseEntity.ok(servicio.guardarOActualizarIndice(usuarioUUID, fecha ?: LocalDate.now()))

    @DeleteMapping("/{fecha}")
    fun eliminarIndice(
        @PathVariable("uuid") usuarioUUID: UUID,
        @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) fecha: LocalDate
    ): ResponseEntity<Void> {
        servicio.eliminarIndice(usuarioUUID, fecha)
        return ResponseEntity.noContent().build()
    }
}