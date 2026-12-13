package prade.fitapp.usuarios

import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

/**
 * Controlador que se encarga de realizar las peticiones API de los usuarios.
 *
 * @author Sergio Pradeda
 */
@RestController
@RequestMapping("/api/v1/usuarios")
class UsuarioControlador(
    private val servicio: IUsuarioServicio
)
