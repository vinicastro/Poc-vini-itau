package br.com.itau.geradornotafiscal.domain.strategy.aliquota;
import java.util.TreeMap;

import br.com.itau.geradornotafiscal.port.strategy.AliquotaStrategy;

public class AliquotaPFStrategy implements AliquotaStrategy {
    private TreeMap<Double, Double> aliquotas = new TreeMap<Double, Double>();
    private Double DEFAULT_ALIQUOTA = 0.17;
    
    public AliquotaPFStrategy(){
        this.aliquotas.put(500.0, 0.0);
        this.aliquotas.put(2000.0, 0.12);
        this.aliquotas.put(3500.0, 0.15);
    }

    /**
     * Retorna o valor da Aliquota baseado no valor dos itens
     * @param valorTotalItens
     * @return
     */
    @Override
    public Double getAliquota(Double valorTotalItens) {
        Double key = aliquotas.ceilingKey(valorTotalItens);
        return key == null ? DEFAULT_ALIQUOTA : aliquotas.get(key);
    }
}

