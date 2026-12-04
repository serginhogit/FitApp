package prade.fitapp.usuarios

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.*

@Service
class UsuarioServicio(
    private val repositorio: UsuarioRepositorio
) : IUsuarioServicio {

    @Transactional(readOnly = true)
    override fun obtenerUsuarios(): List<UsuarioDTO> = repositorio.findAll().map { it.aUsuarioDTO() }

    @Transactional(readOnly = true)
    override fun obtenerUsuarioId(id: UUID): UsuarioDTO? = repositorio.findById(id).orElse(null)?.aUsuarioDTO()

    @Transactional
    override fun crearUsuario(request: CrearUsuarioRequest): UsuarioDTO {
        validarDatos(request.correo, request.nombre, request.apellido1, request.edad, request.peso, request.altura)
        require(!repositorio.existsByCorreo(request.correo.trim())) {
            "Ya existe un usuario con el correo ${request.correo}"
        }
        val nuevo = UsuarioEntidad(
            correo = request.correo.trim(),
            nombre = request.nombre.trim(),
            apellido1 = request.apellido1.trim(),
            apellido2 = request.apellido2?.trim()?.takeIf { it.isNotEmpty() },
            edad = request.edad,
            peso = request.peso,
            altura = request.altura
        )
        return repositorio.save(nuevo).aUsuarioDTO()
    }

    @Transactional
    override fun actualizarUsuario(id: UUID, request: ActualizarUsuarioRequest): UsuarioDTO? {
        val existente = repositorio.findById(id).orElse(null) ?: return null
        validarDatos(request.correo, request.nombre, request.apellido1, request.edad, request.peso, request.altura)
        val correoLimpio = request.correo.trim()
        if (existente.correo != correoLimpio && repositorio.existsByCorreo(correoLimpio)) {
            throw IllegalArgumentException("Ya existe un usuario con el correo $correoLimpio")
        }
        existente.correo = correoLimpio
        existente.nombre = request.nombre.trim()
        existente.apellido1 = request.apellido1.trim()
        existente.apellido2 = request.apellido2?.trim()?.takeIf { it.isNotEmpty() }
        existente.edad = request.edad
        existente.peso = request.peso
        existente.altura = request.altura
        return repositorio.save(existente).aUsuarioDTO()
    }

    @Transactional
    override fun eliminarUsuario(id: UUID): Boolean {
        if (!repositorio.existsById(id)) return false
        repositorio.deleteById(id)
        return true
    }

    private fun validarDatos(
        correo: String, nombre: String, apellido1: String, edad: Int, peso: Float, altura: Float
    ) {
        require(correo.isNotBlank()) { "El correo es obligatorio" }
        require(nombre.isNotBlank()) { "El nombre es obligatorio" }
        require(apellido1.isNotBlank()) { "El primer apellido es obligatorio" }
        require(edad > 0) { "La edad debe ser mayor que 0" }
        require(peso > 0f) { "El peso debe ser mayor que 0" }
        require(altura > 0f) { "La altura debe ser mayor que 0" }
    }
}