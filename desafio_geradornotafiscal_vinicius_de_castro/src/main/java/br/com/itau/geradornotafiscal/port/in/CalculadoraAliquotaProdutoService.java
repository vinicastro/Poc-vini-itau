package br.com.itau.geradornotafiscal.port.in;

import br.com.itau.geradornotafiscal.domain.model.Item;
import br.com.itau.geradornotafiscal.domain.model.ItemNotaFiscal;

import java.util.List;

public interface CalculadoraAliquotaProdutoService {
    public List<ItemNotaFiscal> calcularAliquota(List<Item> items, double aliquotaPercentual);
}
