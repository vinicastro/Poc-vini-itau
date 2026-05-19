package br.com.itau.geradornotafiscal.domain.adapter;

import br.com.itau.geradornotafiscal.port.out.FinanceiroIntegration;
import br.com.itau.geradornotafiscal.domain.model.NotaFiscal;
import br.com.itau.geradornotafiscal.port.in.FinanceiroService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FinanceiroServiceImpl implements FinanceiroService {
    private final FinanceiroIntegration financeiroIntegrationPort;

    /**
     * Chama o serviço externo de enviar nota fiscal para o contas a receber
     * @param notaFiscal {@link NotaFiscal}
     */
    public void enviarNotaFiscalParaContasReceber(NotaFiscal notaFiscal) {

        try {
            //Simula o envio da nota fiscal para o contas a receber
            Thread.sleep(150);
            financeiroIntegrationPort.enviarNotaFiscalParaContasReceber(notaFiscal);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
