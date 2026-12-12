package prade.fitapp.alimentos

import org.springframework.data.jpa.repository.JpaRepository

interface AlimentoRepositorio : JpaRepository<AlimentoEntidad, Long>