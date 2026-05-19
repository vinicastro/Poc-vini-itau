package br.com.itau.geradornotafiscal.domain.strategy.aliquota;

import br.com.itau.geradornotafiscal.domain.strategy.aliquota.AliquotaPFStrategy;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AliquotaPFStrategyTest {
    private AliquotaPFStrategy strategy = new AliquotaPFStrategy();

    @Test
    public void shouldCalculateAliquotaForTipoPessoaFisicaAndItemsTotalValueLessOrEqualThan500() {
        Double aliquota = strategy.getAliquota(498.0);
        Assertions.assertNotNull(aliquota);
        Assertions.assertEquals(aliquota, 0.0);
    }

    @Test
    public void shouldCalculateAliquotaForTipoPessoaFisicaAndItemsTotalValueLessOrEqualThan2000() {
        Double aliquota = strategy.getAliquota(1498.0);
        Assertions.assertNotNull(aliquota);
        Assertions.assertEquals(aliquota, 0.12);

}

    @Test
    public void shouldCalculateAliquotaForTipoPessoaFisicaAndItemsTotalValueLessOrEqualThan3500() {
        Double aliquota = strategy.getAliquota(3498.0);
        Assertions.assertNotNull(aliquota);
        Assertions.assertEquals(aliquota, 0.15);

    }

    @Test
    public void shouldCalculateAliquotaForTipoPessoaFisicaAndItemsTotalValueGreaterThan3500() {
        Double aliquota = strategy.getAliquota(3500.01);
        Assertions.assertNotNull(aliquota);
        Assertions.assertEquals(aliquota, 0.17);
    }

}
