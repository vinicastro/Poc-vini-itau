package br.com.itau.geradornotafiscal.infrastructure;

import br.com.itau.geradornotafiscal.port.out.RegistroIntegration;
import br.com.itau.geradornotafiscal.domain.model.NotaFiscal;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class RegistroIntegrationPort implements RegistroIntegration {
    private final AgendarServiceMockServiceMockIntegrationPort agendarServiceMockIntegrationPort;
    public void registrarNotaFiscal(NotaFiscal notaFiscal) {

        try {
            log.info("Enviando Nota fiscal para registro: {}", notaFiscal.getIdNotaFiscal());
            agendarServiceMockIntegrationPort.create(notaFiscal);
        } catch (RuntimeException e) {
            log.error("Erro ao enviar nota fiscal para registro");
            throw e;
        }
    }
}