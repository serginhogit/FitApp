package prade.fitapp.usuarios

import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping

@Controller
@RequestMapping("/")
class UsuarioWebControlador {
    @GetMapping("/sesion")
    fun inicioSesion(): String = "sesion"

    @GetMapping("/registro")
    fun registro(): String = "registro"
}