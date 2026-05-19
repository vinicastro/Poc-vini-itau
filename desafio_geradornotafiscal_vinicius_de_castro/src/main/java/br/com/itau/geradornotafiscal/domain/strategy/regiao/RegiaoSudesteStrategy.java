package br.com.itau.geradornotafiscal.domain.strategy.regiao;

import br.com.itau.geradornotafiscal.port.strategy.RegiaoStrategy;

public class RegiaoSudesteStrategy implements RegiaoStrategy{
    private final Double DEFAULT_PERCENTUAL = 1.048;

    /**
     * Calcula o valor do Frete com Percentual
     * @param valorFrete
     * @return o valor do frete com percentual
     */
    public Double getvalorFreteComPercentual(Double valorFrete){
        return valorFrete * DEFAULT_PERCENTUAL;
    };

}
