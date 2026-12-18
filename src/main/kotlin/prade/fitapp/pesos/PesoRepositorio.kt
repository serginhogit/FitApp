package prade.fitapp.pesos

import org.springframework.data.jpa.repository.JpaRepository
import java.time.LocalDate
import java.util.*

interface PesoRepositorio : JpaRepository<PesoEntidad, Long> {
    fun findByUsuarioUuidOrderByFechaDesc(usuarioUuid: UUID): List<PesoEntidad>
    fun findByUsuarioUuidAndFecha(usuarioUuid: UUID, fecha: LocalDate): PesoEntidad?
    fun findFirstByUsuarioUuidOrderByFechaDesc(usuarioUuid: UUID): PesoEntidad?
    fun existsByUsuarioUuidAndFecha(usuarioUuid: UUID, fecha: LocalDate): Boolean
}