package br.com.itau.geradornotafiscal.domain.strategy.regiao;

import br.com.itau.geradornotafiscal.domain.strategy.regiao.RegiaoNordesteStrategy;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class RegiaoNordesteStrategyTest {
    private RegiaoNordesteStrategy strategy = new RegiaoNordesteStrategy();

    @Test
    public void shouldCalculateFreteValue() {
        double valorFrete = 100.0;
        Double valorFreteComPercentual = strategy.getvalorFreteComPercentual(valorFrete);
        Assertions.assertNotNull(strategy);
        Assertions.assertEquals(valorFreteComPercentual, valorFrete * 1.085);
    }
}
