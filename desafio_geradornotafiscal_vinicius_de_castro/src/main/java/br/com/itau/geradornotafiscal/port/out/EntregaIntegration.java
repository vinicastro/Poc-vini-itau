package br.com.itau.geradornotafiscal.port.out;

import br.com.itau.geradornotafiscal.domain.model.NotaFiscal;

public interface EntregaIntegration {
    public void criarAgendamentoEntrega(NotaFiscal notaFiscal);
}
