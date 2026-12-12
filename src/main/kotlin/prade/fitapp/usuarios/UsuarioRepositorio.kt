package prade.fitapp.usuarios

import org.springframework.data.jpa.repository.JpaRepository
import java.util.*

interface UsuarioRepositorio : JpaRepository<UsuarioEntidad, UUID>