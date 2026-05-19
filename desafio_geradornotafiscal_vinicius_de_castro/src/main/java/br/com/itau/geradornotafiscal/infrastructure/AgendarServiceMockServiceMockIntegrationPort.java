package br.com.itau.geradornotafiscal.infrastructure;

import br.com.itau.geradornotafiscal.domain.model.NotaFiscal;
import br.com.itau.geradornotafiscal.port.out.AgendarServiceMockIntegration;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component

public class AgendarServiceMockServiceMockIntegrationPort implements AgendarServiceMockIntegration {
    /**
     * Esse método é apenas um mock de simulação de serviços
     * que foi criado para que pudesse ser feito melhores testes
     * nas classes que implementam as portas de saída
     * @param notaFiscal
     */
    public void create(NotaFiscal notaFiscal) {
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
