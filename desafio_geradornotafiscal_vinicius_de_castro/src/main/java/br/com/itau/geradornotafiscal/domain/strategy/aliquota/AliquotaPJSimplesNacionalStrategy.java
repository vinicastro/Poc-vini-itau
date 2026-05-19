package br.com.itau.geradornotafiscal.domain.strategy.aliquota;

import java.util.TreeMap;

import br.com.itau.geradornotafiscal.port.strategy.AliquotaStrategy;

public class AliquotaPJSimplesNacionalStrategy implements AliquotaStrategy {
        private TreeMap<Double, Double> aliquotas = new TreeMap<Double, Double>();
        private Double DEFAULT_ALIQUOTA = 0.19;
    

    public AliquotaPJSimplesNacionalStrategy(){
        this.aliquotas.put(1000.0, 0.03);
        this.aliquotas.put(2000.0, 0.07);
        this.aliquotas.put(5000.0, 0.13);
    }

    /**
     * Retorna o valor da Aliquota baseado no valor dos itens
     * @param valorTotalItens
     * @return
     */
    @Override
    public Double getAliquota(Double valorTotalItens) {
        Double key = aliquotas.ceilingKey(valorTotalItens);
        return key == null ? DEFAULT_ALIQUOTA: aliquotas.get(key);
    }
}
