package prade.fitapp.comidas

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import java.time.LocalDateTime
import java.util.*

interface ComidaRepositorio : JpaRepository<ComidaUsuarioEntidad, Long> {

    @Query(
        """
        SELECT DISTINCT c FROM ComidaUsuarioEntidad c
        LEFT JOIN FETCH c.alimentos ca
        LEFT JOIN FETCH ca.alimento
        WHERE c.usuario.uuid = :usuarioUuid
        ORDER BY c.fechaComida DESC
        """
    )
    fun buscarTodasConDetalle(@Param("usuarioUuid") usuarioUuid: UUID): List<ComidaUsuarioEntidad>

    @Query(
        """
        SELECT DISTINCT c FROM ComidaUsuarioEntidad c
        LEFT JOIN FETCH c.alimentos ca
        LEFT JOIN FETCH ca.alimento
        WHERE c.usuario.uuid = :usuarioUuid
          AND c.fechaComida >= :inicio
          AND c.fechaComida < :fin
        ORDER BY c.fechaComida ASC
        """
    )
    fun buscarPorDiaConDetalle(
        @Param("usuarioUuid") usuarioUuid: UUID,
        @Param("inicio") inicio: LocalDateTime,
        @Param("fin") fin: LocalDateTime
    ): List<ComidaUsuarioEntidad>

    fun findByUuidAndUsuarioUuid(uuid: UUID, usuarioUuid: UUID): ComidaUsuarioEntidad?
}