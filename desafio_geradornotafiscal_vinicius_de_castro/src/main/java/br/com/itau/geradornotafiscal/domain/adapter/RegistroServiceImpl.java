package br.com.itau.geradornotafiscal.domain.adapter;

import br.com.itau.geradornotafiscal.port.out.RegistroIntegration;
import br.com.itau.geradornotafiscal.domain.model.NotaFiscal;
import br.com.itau.geradornotafiscal.port.in.RegistroService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RegistroServiceImpl implements RegistroService {
    private final RegistroIntegration registroIntegrationPort;

    /**
     * Chama o serviço externo de registro de nota fiscal
     * @param notaFiscal {@link NotaFiscal}
     */
    public void registrarNotaFiscal(NotaFiscal notaFiscal) {

        try {
            //Simula o registro da nota fiscal
            Thread.sleep(300);
            registroIntegrationPort.registrarNotaFiscal(notaFiscal);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
