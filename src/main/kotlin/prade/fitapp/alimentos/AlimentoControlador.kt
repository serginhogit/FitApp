package prade.fitapp.alimentos

import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/alimentos")
class AlimentoControlador(
    private val servicio: IAlimentoServicio
)