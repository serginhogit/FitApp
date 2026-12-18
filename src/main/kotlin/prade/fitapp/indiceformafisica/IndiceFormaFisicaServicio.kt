package prade.fitapp.indiceformafisica

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import prade.fitapp.pasos.PasoRepositorio
import prade.fitapp.pesos.PesoRepositorio
import prade.fitapp.usuarios.SexoUsuarios
import prade.fitapp.usuarios.UsuarioEntidad
import prade.fitapp.usuarios.UsuarioRepositorio
import java.time.LocalDate
import java.time.Period
import java.util.*
import kotlin.math.abs
import kotlin.math.roundToInt

@Service
class IndiceFormaFisicaServicio(
    private val indiceRepositorio: IndiceFormaFisicaRepositorio,
    private val usuarioRepositorio: UsuarioRepositorio,
    private val pesoRepositorio: PesoRepositorio,
    private val pasoRepositorio: PasoRepositorio
) : IIndiceFormaFisicaServicio {

    @Transactional(readOnly = true)
    override fun devolverHistorico(usuarioUUID: UUID): List<IndiceFormaFisicaDTO> {
        require(usuarioRepositorio.existsByUuid(usuarioUUID)) { "El usuario no existe" }
        return indiceRepositorio.findByUsuarioUuidOrderByFechaDesc(usuarioUUID).map { it.aDTO() }
    }

    @Transactional(readOnly = true)
    override fun devolverPorFecha(usuarioUUID: UUID, fecha: LocalDate): IndiceFormaFisicaDTO? {
        require(usuarioRepositorio.existsByUuid(usuarioUUID)) { "El usuario no existe" }
        return indiceRepositorio.findByUsuarioUuidAndFecha(usuarioUUID, fecha)?.aDTO()
    }

    @Transactional(readOnly = true)
    override fun calcularActual(usuarioUUID: UUID): IndiceFormaFisicaDTO {
        val usuario = requireNotNull(usuarioRepositorio.findByUuid(usuarioUUID)) { "El usuario no existe" }
        return calcular(usuario, usuarioUUID, LocalDate.now()).aDTO()
    }

    @Transactional
    override fun guardarOActualizarIndice(usuarioUUID: UUID, fecha: LocalDate): IndiceFormaFisicaDTO {
        val usuario = requireNotNull(usuarioRepositorio.findByUuid(usuarioUUID)) { "El usuario no existe" }
        val calculado = calcular(usuario, usuarioUUID, fecha)
        val existente = indiceRepositorio.findByUsuarioUuidAndFecha(usuarioUUID, fecha)
        val entidad = if (existente != null) {
            existente.puntuacion = calculado.puntuacion
            existente.categoria = calculado.categoria
            existente.imc = calculado.imc
            existente.tmb = calculado.tmb
            existente.nivelActividad = calculado.nivelActividad
            existente
        } else {
            calculado
        }
        return indiceRepositorio.save(entidad).aDTO()
    }

    @Transactional
    override fun eliminarIndice(usuarioUUID: UUID, fecha: LocalDate) {
        val existente = requireNotNull(indiceRepositorio.findByUsuarioUuidAndFecha(usuarioUUID, fecha)) {
            "No existe un índice registrado para la fecha $fecha"
        }
        indiceRepositorio.delete(existente)
    }

    private fun calcular(
        usuario: UsuarioEntidad, usuarioUUID: UUID, fecha: LocalDate
    ): IndiceFormaFisicaEntidad {
        val pesoRaw = pesoRepositorio.findFirstByUsuarioUuidOrderByFechaDesc(usuarioUUID)?.peso ?: usuario.peso
        // Si guardas el peso en décimas de kg (ej. 755 = 75,5 kg), cambia a: pesoRaw / 10.0
        val pesoKg = pesoRaw.toDouble()
        val alturaCm = usuario.altura.toDouble()
        val alturaMetros = alturaCm / 100.0
        require(pesoKg > 0.0 && alturaMetros > 0.0) { "El peso y la altura del usuario deben ser mayores que 0" }

        val imcDecimal = pesoKg / (alturaMetros * alturaMetros)
        val imcDecimas = (imcDecimal * 10.0).roundToInt()

        val edad = Period.between(usuario.fechaNacimiento, fecha).years.coerceAtLeast(0)
        val ajusteSexo = when (usuario.sexo) {
            SexoUsuarios.MASCULINO -> 5.0
            SexoUsuarios.FEMENINO -> -161.0
            SexoUsuarios.OTRO -> -78.0
        }
        val tmb = (10.0 * pesoKg + 6.25 * alturaCm - 5.0 * edad + ajusteSexo).roundToInt()

        val pasosUltimos7Dias = pasoRepositorio.findByUsuarioUuidAndFechaBetween(
            usuarioUUID, fecha.minusDays(6), fecha
        )
        val mediaPasos = if (pasosUltimos7Dias.isEmpty()) 0.0 else pasosUltimos7Dias.map { it.totalPasos }.average()
        val nivelActividad = when {
            mediaPasos < 5000 -> 1
            mediaPasos < 7500 -> 2
            mediaPasos < 10000 -> 3
            mediaPasos < 12500 -> 4
            else -> 5
        }

        val puntosImc = if (imcDecimal in 18.5..24.9) {
            50
        } else {
            val distancia = minOf(abs(imcDecimal - 18.5), abs(imcDecimal - 24.9))
            (50.0 - distancia * 4.0).roundToInt().coerceIn(0, 50)
        }
        val puntosActividad = ((mediaPasos / 10000.0) * 50.0).roundToInt().coerceIn(0, 50)
        val puntuacion = (puntosImc + puntosActividad).coerceIn(0, 100)

        val categoria = when {
            puntuacion >= 85 -> Categoria.OPTIMO
            puntuacion >= 65 -> Categoria.BUENO
            puntuacion >= 40 -> Categoria.REGULAR
            else -> Categoria.BAJO
        }

        return IndiceFormaFisicaEntidad(
            fecha = fecha,
            puntuacion = puntuacion,
            categoria = categoria,
            imc = imcDecimas,
            tmb = tmb,
            nivelActividad = nivelActividad,
            usuario = usuario
        )
    }
}