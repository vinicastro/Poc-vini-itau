package br.com.itau.geradornotafiscal.domain.factory;

import java.util.HashMap;
import java.util.Map;

import br.com.itau.geradornotafiscal.domain.model.Destinatario;
import br.com.itau.geradornotafiscal.domain.model.Endereco;
import br.com.itau.geradornotafiscal.domain.model.Finalidade;
import br.com.itau.geradornotafiscal.domain.model.Regiao;
import br.com.itau.geradornotafiscal.port.strategy.RegiaoStrategy;
import br.com.itau.geradornotafiscal.domain.strategy.regiao.RegiaoCentroOesteStrategy;
import br.com.itau.geradornotafiscal.domain.strategy.regiao.RegiaoNordesteStrategy;
import br.com.itau.geradornotafiscal.domain.strategy.regiao.RegiaoNorteStrategy;
import br.com.itau.geradornotafiscal.domain.strategy.regiao.RegiaoSudesteStrategy;
import br.com.itau.geradornotafiscal.domain.strategy.regiao.RegiaoSulStrategy;

public class RegiaoStrategyFactory {

    public static final Map<Regiao, RegiaoStrategy> strategies = new HashMap<>();

    static {
        strategies.put(Regiao.NORTE, new RegiaoNorteStrategy());
        strategies.put(Regiao.NORDESTE, new RegiaoNordesteStrategy());
        strategies.put(Regiao.CENTRO_OESTE, new RegiaoCentroOesteStrategy());
        strategies.put(Regiao.SUDESTE, new RegiaoSudesteStrategy());
        strategies.put(Regiao.SUL, new RegiaoSulStrategy());
    }

    /**
     * Calcula qual Startegy será utilizada para o frete
     * com base na região de entrega
     * @param destinatario {@link Destinatario}
     * @return {@link RegiaoStrategy}
     */
    public static RegiaoStrategy getRegiaoStrategy( Destinatario destinatario ) { 
        Regiao regiao = destinatario.getEnderecos().stream()
				.filter(endereco -> endereco.getFinalidade() == Finalidade.ENTREGA || endereco.getFinalidade() == Finalidade.COBRANCA_ENTREGA)
				.map(Endereco::getRegiao)
				.findFirst()
				.orElse(null);
        return strategies.get(regiao);
    }
}
