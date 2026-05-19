package br.com.itau.geradornotafiscal.port.out;

import br.com.itau.geradornotafiscal.domain.model.NotaFiscal;

public interface RegistroIntegration {
    public void registrarNotaFiscal(NotaFiscal notaFiscal);
}
