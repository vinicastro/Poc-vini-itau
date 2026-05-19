package br.com.itau.geradornotafiscal.domain.factory;

import java.util.HashMap;
import java.util.Map;

import br.com.itau.geradornotafiscal.domain.model.Destinatario;
import br.com.itau.geradornotafiscal.domain.model.RegimeTributacaoPJ;
import br.com.itau.geradornotafiscal.domain.model.TipoPessoa;
import br.com.itau.geradornotafiscal.port.strategy.AliquotaStrategy;
import br.com.itau.geradornotafiscal.domain.strategy.aliquota.AliquotaPFStrategy;
import br.com.itau.geradornotafiscal.domain.strategy.aliquota.AliquotaPJLucroPresumidoStrategy;
import br.com.itau.geradornotafiscal.domain.strategy.aliquota.AliquotaPJLucroRealStrategy;
import br.com.itau.geradornotafiscal.domain.strategy.aliquota.AliquotaPJSimplesNacionalStrategy;

public class AliquotaStrategyFactory {
    private static final Map<TipoPessoa, AliquotaStrategy> pfStrategies = new HashMap<>();
    private static final Map<RegimeTributacaoPJ, AliquotaStrategy> pjStrategies = new HashMap<>();

    static {
        pfStrategies.put(TipoPessoa.FISICA, new AliquotaPFStrategy());

        pjStrategies.put(RegimeTributacaoPJ.SIMPLES_NACIONAL, new AliquotaPJSimplesNacionalStrategy());
        pjStrategies.put(RegimeTributacaoPJ.LUCRO_REAL, new AliquotaPJLucroRealStrategy());
        pjStrategies.put(RegimeTributacaoPJ.LUCRO_PRESUMIDO, new AliquotaPJLucroPresumidoStrategy());
    }

    /**
     * Calcula qual strategy será usada para aliquota
     * baseada no tipo de pessoa ou regime de tributação
     * @param destinatario {@link Destinatario}
     * @return {@link AliquotaStrategy}
     */
    public static AliquotaStrategy getStrategy(Destinatario destinatario) {
        TipoPessoa tipoPessoa = destinatario.getTipoPessoa();
        RegimeTributacaoPJ regimeTributacaoPJ = destinatario.getRegimeTributacao();
        return tipoPessoa == TipoPessoa.FISICA ? pfStrategies.get(tipoPessoa) : pjStrategies.get(regimeTributacaoPJ);

    }
}
