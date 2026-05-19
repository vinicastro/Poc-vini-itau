package br.com.itau.geradornotafiscal.domain.strategy.regiao;

import br.com.itau.geradornotafiscal.domain.strategy.regiao.RegiaoNorteStrategy;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class RegiaoNorteStrategyTest {
    private RegiaoNorteStrategy strategy = new RegiaoNorteStrategy();

    @Test
    public void shouldCalculateFreteValue() {
        double valorFrete = 100.0;
        Double valorFreteComPercentual = strategy.getvalorFreteComPercentual(valorFrete);
        Assertions.assertNotNull(strategy);
        Assertions.assertEquals(valorFreteComPercentual, valorFrete * 1.08);
    }
}
