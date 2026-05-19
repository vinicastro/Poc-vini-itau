package br.com.itau.geradornotafiscal.domain.adapter;

import br.com.itau.geradornotafiscal.domain.model.NotaFiscal;
import br.com.itau.geradornotafiscal.infrastructure.FinanceiroIntegrationPort;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

public class FinanceiroServiceImplTest {
    @InjectMocks
    private FinanceiroServiceImpl financeiroServiceImpl;

    @Mock
    private FinanceiroIntegrationPort financeiroIntegrationPort;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void shouldThrowRuntimeExceptionException() throws RuntimeException {
        NotaFiscal notaFiscal = NotaFiscal.builder().build();
        Mockito.doThrow(RuntimeException.class).when(financeiroIntegrationPort).enviarNotaFiscalParaContasReceber(notaFiscal);
        Assertions.assertThrows(RuntimeException.class, () -> financeiroServiceImpl.enviarNotaFiscalParaContasReceber(notaFiscal));
    }
}
