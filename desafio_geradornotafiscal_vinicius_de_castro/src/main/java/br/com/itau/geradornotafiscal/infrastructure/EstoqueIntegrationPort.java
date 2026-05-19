package br.com.itau.geradornotafiscal.infrastructure;

import br.com.itau.geradornotafiscal.port.out.EstoqueIntegration;
import br.com.itau.geradornotafiscal.domain.model.NotaFiscal;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class EstoqueIntegrationPort implements EstoqueIntegration {
    private final AgendarServiceMockServiceMockIntegrationPort agendarServiceMockIntegrationPort;
    public void enviarNotaFiscalParaBaixaEstoque(NotaFiscal notaFiscal) {

        try {
            log.info("Enviando Nota fiscal para baixa no estoque: {}", notaFiscal.getIdNotaFiscal());
            agendarServiceMockIntegrationPort.create(notaFiscal);
        } catch (RuntimeException e) {
            log.error("Erro ao enviar Nota fiscal para baixa no estoque");
            throw e;
        }
    }
}