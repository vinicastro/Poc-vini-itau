package br.com.itau.geradornotafiscal.domain.adapter;

import br.com.itau.geradornotafiscal.domain.model.NotaFiscal;
import br.com.itau.geradornotafiscal.infrastructure.EstoqueIntegrationPort;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

public class EstoqueServiceImplTest {
    @InjectMocks
    private EstoqueServiceImpl estoqueServiceImpl;

    @Mock
    private EstoqueIntegrationPort estoqueIntegrationPort;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void shouldThrowRuntimeExceptionException() throws RuntimeException {
        NotaFiscal notaFiscal = NotaFiscal.builder().build();
        Mockito.doThrow(RuntimeException.class).when(estoqueIntegrationPort).enviarNotaFiscalParaBaixaEstoque(notaFiscal);
        Assertions.assertThrows(RuntimeException.class, () -> estoqueServiceImpl.enviarNotaFiscalParaBaixaEstoque(notaFiscal));
    }
}
