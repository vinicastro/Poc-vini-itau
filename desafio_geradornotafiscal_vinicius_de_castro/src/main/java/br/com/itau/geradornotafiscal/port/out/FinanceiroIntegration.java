package br.com.itau.geradornotafiscal.port.out;

import br.com.itau.geradornotafiscal.domain.model.NotaFiscal;

public interface FinanceiroIntegration {
    public void enviarNotaFiscalParaContasReceber(NotaFiscal notaFiscal);
}
