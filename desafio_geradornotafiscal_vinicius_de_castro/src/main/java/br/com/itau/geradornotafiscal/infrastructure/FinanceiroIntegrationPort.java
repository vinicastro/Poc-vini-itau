package br.com.itau.geradornotafiscal.infrastructure;

import br.com.itau.geradornotafiscal.port.out.FinanceiroIntegration;
import br.com.itau.geradornotafiscal.domain.model.NotaFiscal;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class FinanceiroIntegrationPort implements FinanceiroIntegration {
    private final AgendarServiceMockServiceMockIntegrationPort agendarServiceMockIntegrationPort;
    public void enviarNotaFiscalParaContasReceber(NotaFiscal notaFiscal) {

        try {
            log.info("Enviando Nota fiscal para contas a receber: {}", notaFiscal.getIdNotaFiscal());
            agendarServiceMockIntegrationPort.create(notaFiscal);
        } catch (RuntimeException e) {
            log.error("Erro ao enviar nota fiscal para o contas a receber");
            throw e;
        }
    }
}