package br.com.itau.geradornotafiscal.domain.adapter;

import br.com.itau.geradornotafiscal.port.out.EstoqueIntegration;
import br.com.itau.geradornotafiscal.domain.model.NotaFiscal;
import br.com.itau.geradornotafiscal.port.in.EstoqueService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EstoqueServiceImpl implements EstoqueService {
    private final EstoqueIntegration estoqueIntegrationPort;

    /**
     * Chama o serviço externo de baixa no estoque
     * @param notaFiscal {@link NotaFiscal}
     */
    public void enviarNotaFiscalParaBaixaEstoque(NotaFiscal notaFiscal) {
        try {
            //Simula envio de nota fiscal para baixa de estoque
            Thread.sleep(80);
            estoqueIntegrationPort.enviarNotaFiscalParaBaixaEstoque(notaFiscal);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
