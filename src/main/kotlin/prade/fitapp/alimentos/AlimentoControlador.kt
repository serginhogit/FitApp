package prade.fitapp.alimentos

import jakarta.websocket.server.PathParam
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.math.BigInteger
import java.util.*

@RestController
@RequestMapping("/api/v1/alimentos")
class AlimentoControlador(
    private val servicio: IAlimentoServicio
) {
    @GetMapping
    fun devolverAlimentos() = servicio.devolverAlimentos()

    @GetMapping()
    fun devolverAlimentosFiltrados(@PathParam("nombre") nombre: String, @PathParam("tipo") tipo: TipoAlimentos) =
        servicio.devolverAlimentos(nombre, tipo)

    @GetMapping("/{id}")
    fun devolverAlimento(@PathVariable id: BigInteger): ResponseEntity<AlimentoDTO> {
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
        @PathVariable id: BigInteger,
        @PathParam("uuid") usuarioUUID: UUID,
        @RequestBody request: ActualizarAlimentoRequest
    ): ResponseEntity<AlimentoDTO> {
        val alimento = servicio.actualizarAlimento(id, request, usuarioUUID)
        return ResponseEntity.ok(alimento)
    }

    @PutMapping("/{id}/aprobar")
    fun aprobarAlimento(
        @PathVariable id: BigInteger, @PathParam("uuid") usuarioUUID: UUID
    ): ResponseEntity<AlimentoDTO> {
        val alimento = servicio.aprobarAlimento(id, usuarioUUID)
        return ResponseEntity.ok(alimento)
    }

    @DeleteMapping("/{id}")
    fun eliminarAlimento(@PathVariable id: BigInteger, @PathParam("uuid") usuarioUUID: UUID): ResponseEntity<Void> {
        servicio.eliminarAlimento(id, usuarioUUID)
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build()
    }
}