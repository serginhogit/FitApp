package prade.fitapp.usuarios

import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/usuarios")
class UsuarioControlador(
    private val servicio: IUsuarioServicio
)
