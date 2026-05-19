package br.com.itau.geradornotafiscal.domain.adapter;

import br.com.itau.geradornotafiscal.port.in.CalculadoraAliquotaProdutoService;
import br.com.itau.geradornotafiscal.domain.model.Item;
import br.com.itau.geradornotafiscal.domain.model.ItemNotaFiscal;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;


@Component
public class CalculadoraAliquotaProdutoServiceServiceImpl implements CalculadoraAliquotaProdutoService {

    /**
     *
     * @param items Lista de {@link Item}
     * @param aliquotaPercentual double
     * @return
     */
    public List<ItemNotaFiscal> calcularAliquota(List<Item> items, double aliquotaPercentual) {
        List<ItemNotaFiscal> itemNotaFiscalList = new ArrayList<>();
        for (Item item : items) {
            double valorTributo = item.getValorUnitario() * aliquotaPercentual;
            ItemNotaFiscal itemNotaFiscal = ItemNotaFiscal.builder()
                    .idItem(item.getIdItem())
                    .descricao(item.getDescricao())
                    .valorUnitario(item.getValorUnitario())
                    .quantidade(item.getQuantidade())
                    .valorTributoItem(valorTributo)
                    .build();
            itemNotaFiscalList.add(itemNotaFiscal);
        }
        return itemNotaFiscalList;
    }
}



