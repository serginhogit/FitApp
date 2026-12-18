package prade.fitapp.usuarios

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.util.*

/**
 * Controlador que se encarga de realizar las peticiones API de los usuarios.
 *
 * @author Sergio Pradeda
 */
@RestController
@RequestMapping("/api/v1/usuarios")
class UsuarioControlador(
    private val servicio: IUsuarioServicio
) {
    @GetMapping
    fun devolverTodos() = servicio.devolverUsuarios()

    @GetMapping("/{uuid}")
    fun devolverUsuario(@PathVariable uuid: UUID): ResponseEntity<UsuarioDTO> {
        val usuario = servicio.devolverUsuario(uuid)
        return if (usuario != null) ResponseEntity.ok(usuario) else ResponseEntity.notFound().build()
    }

    @PostMapping
    fun crearUsuario(@RequestBody request: CrearUsuarioRequest): ResponseEntity<UsuarioDTO> {
        val usuario = servicio.crearUsuario(request)
        return ResponseEntity.status(HttpStatus.CREATED).body(usuario)
    }

    @PutMapping("/{uuid}")
    fun actualizarUsuario(
        @PathVariable uuid: UUID, @RequestBody request: ActualizarUsuarioRequest
    ): ResponseEntity<UsuarioDTO> {
        val usuario = servicio.actualizarUsuario(uuid, request)
        return ResponseEntity.ok(usuario)
    }

    @PutMapping("/{uuid}/reactivar")
    fun reactivarUsuario(@PathVariable uuid: UUID): ResponseEntity<UsuarioDTO> {
        val usuario = servicio.reactivarUsuario(uuid)
        return ResponseEntity.ok(usuario)
    }

    @DeleteMapping("/{uuid}")
    fun eliminarUsuario(@PathVariable uuid: UUID): ResponseEntity<Void> {
        servicio.eliminarUsuario(uuid)
        return ResponseEntity.noContent().build()
    }
}