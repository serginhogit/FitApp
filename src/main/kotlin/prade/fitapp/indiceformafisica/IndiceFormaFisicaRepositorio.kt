package prade.fitapp.indiceformafisica

import org.springframework.data.jpa.repository.JpaRepository
import java.time.LocalDate
import java.util.*

interface IndiceFormaFisicaRepositorio : JpaRepository<IndiceFormaFisicaEntidad, Long> {
    fun findByUsuarioUuidOrderByFechaDesc(usuarioUuid: UUID): List<IndiceFormaFisicaEntidad>
    fun findByUsuarioUuidAndFecha(usuarioUuid: UUID, fecha: LocalDate): IndiceFormaFisicaEntidad?
}