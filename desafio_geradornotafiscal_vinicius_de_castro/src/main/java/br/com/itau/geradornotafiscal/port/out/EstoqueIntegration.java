package br.com.itau.geradornotafiscal.port.out;

import br.com.itau.geradornotafiscal.domain.model.NotaFiscal;

public interface EstoqueIntegration {
    public void enviarNotaFiscalParaBaixaEstoque(NotaFiscal notaFiscal);
}
