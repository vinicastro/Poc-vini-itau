package br.com.itau.geradornotafiscal.infrastructure;

import br.com.itau.geradornotafiscal.port.out.AgendarServiceMockIntegration;
import br.com.itau.geradornotafiscal.port.out.EntregaIntegration;
import br.com.itau.geradornotafiscal.domain.model.NotaFiscal;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class EntregaIntegrationPort implements EntregaIntegration {
    private final AgendarServiceMockIntegration agendarServiceMockIntegrationPort;
    public void criarAgendamentoEntrega(NotaFiscal notaFiscal) {

            try {
                log.info("Criando agendamento para entrega. Nota fiscal: {}", notaFiscal.getIdNotaFiscal());
                agendarServiceMockIntegrationPort.create(notaFiscal);
            } catch (RuntimeException e) {
                log.error("Erro ao criar agendamento para entrega");
                throw e;
            }
    }
}
