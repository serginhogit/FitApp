package prade.fitapp.usuarios

import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface UsuarioRepositorio : JpaRepository<UsuarioEntidad, UUID> {
    fun existsByCorreo(correo: String): Boolean
}