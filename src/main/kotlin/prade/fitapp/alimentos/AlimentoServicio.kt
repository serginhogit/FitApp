package prade.fitapp.alimentos

import org.springframework.stereotype.Service

@Service
class AlimentoServicio(
    private val repositorio: AlimentoRepositorio
) : IAlimentoServicio