package br.com.itau.geradornotafiscal.domain.adapter;

import br.com.itau.geradornotafiscal.port.out.EntregaIntegration;
import br.com.itau.geradornotafiscal.domain.model.NotaFiscal;
import br.com.itau.geradornotafiscal.port.in.EntregaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EntregaServiceImpl implements EntregaService {

    private final EntregaIntegration entregaIntegrationPort;
    /**
     * Chama o serviço externo de agendar entrega
     * @param notaFiscal {@link NotaFiscal}
     */
    public void agendarEntrega(NotaFiscal notaFiscal) {

            try {
                //Simula o agendamento da entrega
                Thread.sleep(50);
                entregaIntegrationPort.criarAgendamentoEntrega(notaFiscal);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

    }
}
