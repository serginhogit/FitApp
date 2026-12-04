package prade.fitapp.usuarios

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.util.UUID

@RestController
@RequestMapping("/api/v1/usuarios")
class UsuarioControlador(
    private val servicio: IUsuarioServicio
) {
    @GetMapping
    fun obtenerTodos(): List<UsuarioDTO> = servicio.obtenerUsuarios()

    @GetMapping("/{id}")
    fun obtenerPorId(@PathVariable id: UUID): ResponseEntity<UsuarioDTO> {
        val usuario = servicio.obtenerUsuarioId(id) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(usuario)
    }

    @PostMapping
    fun crear(@RequestBody request: CrearUsuarioRequest): ResponseEntity<UsuarioDTO> {
        val creado = servicio.crearUsuario(request)
        return ResponseEntity.status(HttpStatus.CREATED).body(creado)
    }

    @PutMapping("/{id}")
    fun actualizar(@PathVariable id: UUID, @RequestBody request: ActualizarUsuarioRequest): ResponseEntity<UsuarioDTO> {
        val actualizado = servicio.actualizarUsuario(id, request) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(actualizado)
    }

    @DeleteMapping("/{id}")
    fun eliminar(@PathVariable id: UUID): ResponseEntity<Void> {
        return if (servicio.eliminarUsuario(id)) ResponseEntity.noContent().build()
        else ResponseEntity.notFound().build()
    }
}