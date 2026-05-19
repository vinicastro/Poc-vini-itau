package br.com.itau.geradornotafiscal.port.strategy;

public interface AliquotaStrategy {
    public Double getAliquota(Double valorTotalItens);
}
