package br.com.itau.geradornotafiscal.domain.factory;

import br.com.itau.geradornotafiscal.domain.model.Destinatario;
import br.com.itau.geradornotafiscal.domain.model.RegimeTributacaoPJ;
import br.com.itau.geradornotafiscal.domain.model.TipoPessoa;
import br.com.itau.geradornotafiscal.port.strategy.AliquotaStrategy;
import br.com.itau.geradornotafiscal.domain.strategy.aliquota.AliquotaPFStrategy;
import br.com.itau.geradornotafiscal.domain.strategy.aliquota.AliquotaPJLucroPresumidoStrategy;
import br.com.itau.geradornotafiscal.domain.strategy.aliquota.AliquotaPJLucroRealStrategy;
import br.com.itau.geradornotafiscal.domain.strategy.aliquota.AliquotaPJSimplesNacionalStrategy;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AliquotaStrategyFactoryTest {
    @Test
    public void shouldSelectAliquotaPFStrategy() {

        Destinatario destinatario = Destinatario.builder().tipoPessoa(TipoPessoa.FISICA).build();
        AliquotaStrategy strategy = AliquotaStrategyFactory.getStrategy(destinatario);

        Assertions.assertNotNull(strategy);
        Assertions.assertInstanceOf(AliquotaPFStrategy.class, strategy);
    }

    @Test
    public void shouldSelectAliquotaPJLucroPresumidoStrategyStrategy() {

        Destinatario destinatario = Destinatario.builder()
                .tipoPessoa(TipoPessoa.JURIDICA)
                .regimeTributacao(RegimeTributacaoPJ.LUCRO_PRESUMIDO)
                .build();
        AliquotaStrategy strategy = AliquotaStrategyFactory.getStrategy(destinatario);

        Assertions.assertNotNull(strategy);
        Assertions.assertInstanceOf(AliquotaPJLucroPresumidoStrategy.class, strategy);
    }

    @Test
    public void shouldSelectAliquotaPJLucroRealStrategy() {

        Destinatario destinatario = Destinatario.builder()
                .tipoPessoa(TipoPessoa.JURIDICA)
                .regimeTributacao(RegimeTributacaoPJ.LUCRO_REAL)
                .build();
        AliquotaStrategy strategy = AliquotaStrategyFactory.getStrategy(destinatario);

        Assertions.assertNotNull(strategy);
        Assertions.assertInstanceOf(AliquotaPJLucroRealStrategy.class, strategy);
    }

    @Test
    public void shouldSelectAliquotaPJSimplesNacionalStrategy() {

        Destinatario destinatario = Destinatario.builder()
                .tipoPessoa(TipoPessoa.JURIDICA)
                .regimeTributacao(RegimeTributacaoPJ.SIMPLES_NACIONAL)
                .build();
        AliquotaStrategy strategy = AliquotaStrategyFactory.getStrategy(destinatario);

        Assertions.assertNotNull(strategy);
        Assertions.assertInstanceOf(AliquotaPJSimplesNacionalStrategy.class, strategy);
    }
}
