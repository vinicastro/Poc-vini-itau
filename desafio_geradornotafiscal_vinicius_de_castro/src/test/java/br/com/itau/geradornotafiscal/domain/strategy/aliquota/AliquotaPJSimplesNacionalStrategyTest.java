package br.com.itau.geradornotafiscal.domain.strategy.aliquota;

import br.com.itau.geradornotafiscal.domain.strategy.aliquota.AliquotaPJSimplesNacionalStrategy;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AliquotaPJSimplesNacionalStrategyTest {
    private AliquotaPJSimplesNacionalStrategy strategy =  new AliquotaPJSimplesNacionalStrategy();

    @Test
    public void shouldCalculateAliquotaForTipoPessoaFisicaAndItemsTotalValueLessOrEqualThan1000() {
        Double aliquota = strategy.getAliquota(498.0);
        Assertions.assertNotNull(aliquota);
        Assertions.assertEquals(aliquota, 0.03);
    }

    @Test
    public void shouldCalculateAliquotaForTipoPessoaFisicaAndItemsTotalValueLessOrEqualThan2000() {
        Double aliquota = strategy.getAliquota(1498.0);
        Assertions.assertNotNull(aliquota);
        Assertions.assertEquals(aliquota, 0.07);

    }

    @Test
    public void shouldCalculateAliquotaForTipoPessoaFisicaAndItemsTotalValueLessOrEqualThan5000() {
        Double aliquota = strategy.getAliquota(3498.0);
        Assertions.assertNotNull(aliquota);
        Assertions.assertEquals(aliquota, 0.13);

    }

    @Test
    public void shouldCalculateAliquotaForTipoPessoaFisicaAndItemsTotalValueGreaterThan5000() {
        Double aliquota = strategy.getAliquota(5000.01);
        Assertions.assertNotNull(aliquota);
        Assertions.assertEquals(aliquota, 0.19);
    }
}
