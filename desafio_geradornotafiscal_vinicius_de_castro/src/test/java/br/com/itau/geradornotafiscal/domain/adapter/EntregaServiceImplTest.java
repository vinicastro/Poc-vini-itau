package br.com.itau.geradornotafiscal.domain.adapter;

import br.com.itau.geradornotafiscal.domain.model.NotaFiscal;
import br.com.itau.geradornotafiscal.infrastructure.EntregaIntegrationPort;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

public class EntregaServiceImplTest {
    @InjectMocks
    private EntregaServiceImpl entregaServiceImpl;

    @Mock
    private EntregaIntegrationPort entregaIntegrationPort;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void shouldThrowRuntimeExceptionException() throws RuntimeException {
        NotaFiscal notaFiscal = NotaFiscal.builder().build();
        Mockito.doThrow(RuntimeException.class).when(entregaIntegrationPort).criarAgendamentoEntrega(notaFiscal);
        Assertions.assertThrows(RuntimeException.class, () -> entregaServiceImpl.agendarEntrega(notaFiscal));
    }
}
