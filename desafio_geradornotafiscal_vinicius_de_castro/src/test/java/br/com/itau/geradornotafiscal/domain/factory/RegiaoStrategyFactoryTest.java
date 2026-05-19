package br.com.itau.geradornotafiscal.domain.factory;

import br.com.itau.geradornotafiscal.domain.model.Destinatario;
import br.com.itau.geradornotafiscal.domain.model.Endereco;
import br.com.itau.geradornotafiscal.domain.model.Finalidade;
import br.com.itau.geradornotafiscal.domain.model.Regiao;
import br.com.itau.geradornotafiscal.domain.strategy.regiao.*;
import br.com.itau.geradornotafiscal.port.strategy.RegiaoStrategy;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class RegiaoStrategyFactoryTest {

    @Test
    public void shouldSelectNorteStrategy() {
        List<Endereco> enderecos = new ArrayList<>();
        Endereco endereco = Endereco.builder().finalidade(Finalidade.ENTREGA).regiao(Regiao.NORTE).build();
        enderecos.add(endereco);

        Destinatario destinatario = Destinatario.builder().enderecos(enderecos).build();
        RegiaoStrategy strategy = RegiaoStrategyFactory.getRegiaoStrategy(destinatario);

        Assertions.assertNotNull(strategy);
        Assertions.assertInstanceOf(RegiaoNorteStrategy.class, strategy);
    }

    @Test
    public void shouldSelectRegiaoNordesteStrategy() {
        List<Endereco> enderecos = new ArrayList<>();
        Endereco endereco = Endereco.builder().finalidade(Finalidade.ENTREGA).regiao(Regiao.NORDESTE).build();
        enderecos.add(endereco);

        Destinatario destinatario = Destinatario.builder().enderecos(enderecos).build();
        RegiaoStrategy strategy = RegiaoStrategyFactory.getRegiaoStrategy(destinatario);

        Assertions.assertNotNull(strategy);
        Assertions.assertInstanceOf(RegiaoNordesteStrategy.class, strategy);
    }

    @Test
    public void shouldSelectRegiaoCentroOesteStrategy() {
        List<Endereco> enderecos = new ArrayList<>();
        Endereco endereco = Endereco.builder().finalidade(Finalidade.ENTREGA).regiao(Regiao.CENTRO_OESTE).build();
        enderecos.add(endereco);

        Destinatario destinatario = Destinatario.builder().enderecos(enderecos).build();
        RegiaoStrategy strategy = RegiaoStrategyFactory.getRegiaoStrategy(destinatario);

        Assertions.assertNotNull(strategy);
        Assertions.assertInstanceOf(RegiaoCentroOesteStrategy.class, strategy);
    }

    @Test
    public void shouldSelectRegiaoSudesteStrategy() {
        List<Endereco> enderecos = new ArrayList<>();
        Endereco endereco = Endereco.builder().finalidade(Finalidade.ENTREGA).regiao(Regiao.SUDESTE).build();
        enderecos.add(endereco);

        Destinatario destinatario = Destinatario.builder().enderecos(enderecos).build();
        RegiaoStrategy strategy = RegiaoStrategyFactory.getRegiaoStrategy(destinatario);

        Assertions.assertNotNull(strategy);
        Assertions.assertInstanceOf(RegiaoSudesteStrategy.class, strategy);
    }

    @Test
    public void shouldSelectRegiaoSulStrategy() {
        List<Endereco> enderecos = new ArrayList<>();
        Endereco endereco = Endereco.builder().finalidade(Finalidade.ENTREGA).regiao(Regiao.SUL).build();
        enderecos.add(endereco);

        Destinatario destinatario = Destinatario.builder().enderecos(enderecos).build();
        RegiaoStrategy strategy = RegiaoStrategyFactory.getRegiaoStrategy(destinatario);

        Assertions.assertNotNull(strategy);
        Assertions.assertInstanceOf(RegiaoSulStrategy.class, strategy);
    }
}
