package prade.fitapp.alimentos

import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.junit.jupiter.MockitoExtension

@ExtendWith(MockitoExtension::class)
class AlimentoServicioTests {
    @Mock
    private lateinit var repositorio: AlimentoRepositorio

    @InjectMocks
    private lateinit var alimentoServicio: IAlimentoServicio

}