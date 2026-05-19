package br.com.itau.geradornotafiscal.port.in;

import br.com.itau.geradornotafiscal.domain.model.NotaFiscal;

public interface FinanceiroService {
    public void enviarNotaFiscalParaContasReceber(NotaFiscal notaFiscal);
}
