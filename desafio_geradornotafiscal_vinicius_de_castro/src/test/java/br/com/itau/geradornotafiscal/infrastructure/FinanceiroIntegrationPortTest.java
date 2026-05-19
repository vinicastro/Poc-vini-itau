package br.com.itau.geradornotafiscal.infrastructure;

import br.com.itau.geradornotafiscal.domain.model.NotaFiscal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

public class FinanceiroIntegrationPortTest {
    @InjectMocks
    FinanceiroIntegrationPort financeiroIntegrationPort;

    @Mock
    AgendarServiceMockServiceMockIntegrationPort agendarServiceMockIntegrationPort;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void shouldThrowRuntimeExceptionException() throws RuntimeException {


        NotaFiscal notaFiscal = NotaFiscal.builder().build();
        Mockito.doThrow(RuntimeException.class).when(agendarServiceMockIntegrationPort).create(notaFiscal);
        Assertions.assertThrows(RuntimeException.class, () -> financeiroIntegrationPort.enviarNotaFiscalParaContasReceber(notaFiscal));
    }

    @Test
    public void shouldNotThrowRuntimeExceptionException() {


        NotaFiscal notaFiscal = NotaFiscal.builder().build();
        Mockito.doNothing().when(agendarServiceMockIntegrationPort).create(any(NotaFiscal.class));
        financeiroIntegrationPort.enviarNotaFiscalParaContasReceber((notaFiscal));
        verify(agendarServiceMockIntegrationPort, times(1)).create(any(NotaFiscal.class));
    }
}
