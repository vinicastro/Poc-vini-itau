package br.com.itau.geradornotafiscal.domain.strategy.regiao;

import br.com.itau.geradornotafiscal.domain.strategy.regiao.RegiaoSulStrategy;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class RegiaoSulStrategyTest {
    private RegiaoSulStrategy strategy = new RegiaoSulStrategy();

    @Test
    public void shouldCalculateFreteValue() {
        double valorFrete = 100.0;
        Double valorFreteComPercentual = strategy.getvalorFreteComPercentual(valorFrete);
        Assertions.assertNotNull(strategy);
        Assertions.assertEquals(valorFreteComPercentual, valorFrete * 1.06);
    }

}
