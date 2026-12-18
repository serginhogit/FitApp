package prade.fitapp.pasos

import org.springframework.data.jpa.repository.JpaRepository
import java.time.LocalDate
import java.util.*

interface PasoRepositorio : JpaRepository<PasoEntidad, Long> {
    fun findByUsuarioUuidOrderByFechaDesc(usuarioUuid: UUID): List<PasoEntidad>
    fun findByUsuarioUuidAndFecha(usuarioUuid: UUID, fecha: LocalDate): PasoEntidad?
    fun findByUsuarioUuidAndFechaBetween(
        usuarioUuid: UUID, inicio: LocalDate, fin: LocalDate
    ): List<PasoEntidad>

    fun existsByUsuarioUuidAndFecha(usuarioUuid: UUID, fecha: LocalDate): Boolean
}