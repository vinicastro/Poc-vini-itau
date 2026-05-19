package br.com.itau.geradornotafiscal.domain.adapter;

import br.com.itau.geradornotafiscal.domain.model.Item;
import br.com.itau.geradornotafiscal.domain.model.ItemNotaFiscal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class CalculadoraAliquotaProdutoServiceTest {
    private final CalculadoraAliquotaProdutoServiceServiceImpl service = new CalculadoraAliquotaProdutoServiceServiceImpl();

    @Test
    public void shoulReturnEmptyListWhenItemsAreEmpty() {
        List<Item> itens = new ArrayList<>();
        List<ItemNotaFiscal> itemNotaFiscalList = service.calcularAliquota(itens, 10.0);
        Assertions.assertEquals(0, itemNotaFiscalList.size());

    }

    @Test
    public void shouldCalculateValorTributeCorrectly() {
        List<Item> itens = new ArrayList<>();
        double aliquota = 10.0;
        Item item = Item.builder().valorUnitario(10.0).build();
        itens.add(item);
        List<ItemNotaFiscal> itemNotaFiscalList = service.calcularAliquota(itens, aliquota);
        Assertions.assertEquals(itemNotaFiscalList.get(0).getValorTributoItem(), item.getValorUnitario() * aliquota);
    }

    @Test
    public void shouldReturnAListWithSameAmountOfItemsReceived() {
        List<Item> itens = new ArrayList<>();
        double aliquota = 10.0;
        Item item = Item.builder().valorUnitario(10.0).build();
        itens.add(item);
        itens.add(item);
        List<ItemNotaFiscal> itemNotaFiscalList = service.calcularAliquota(itens, aliquota);
        Assertions.assertEquals(2, itemNotaFiscalList.size());
    }
}
