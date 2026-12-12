package prade.fitapp.usuarios

import org.springframework.stereotype.Service

@Service
class UsuarioServicio(
    private val repositorio: UsuarioRepositorio
) : IUsuarioServicio {


}