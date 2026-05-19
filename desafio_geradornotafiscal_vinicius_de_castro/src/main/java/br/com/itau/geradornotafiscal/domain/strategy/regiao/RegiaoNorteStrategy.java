package br.com.itau.geradornotafiscal.domain.strategy.regiao;

import br.com.itau.geradornotafiscal.port.strategy.RegiaoStrategy;

public class RegiaoNorteStrategy implements RegiaoStrategy {
    private final Double DEFAULT_PERCENTUAL = 1.08;

    /**
     * Calcula o valor do Frete com Percentual
     * @param valorFrete
     * @return o valor do frete com percentual
     */
    public Double getvalorFreteComPercentual(Double valorFrete){
        return valorFrete * DEFAULT_PERCENTUAL;
    };
}
