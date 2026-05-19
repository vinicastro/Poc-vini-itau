package br.com.itau.geradornotafiscal.port.in;

import br.com.itau.geradornotafiscal.domain.model.NotaFiscal;
import br.com.itau.geradornotafiscal.domain.model.Pedido;

public interface ProcessarPedidoService {

	public NotaFiscal gerarNotaFiscal(Pedido pedido);
	public void registrarNotaFiscal(NotaFiscal notaFiscal);
	public void agendarEntrega(NotaFiscal notaFiscal);
	public void enviarNotaFiscalParaContasReceber(NotaFiscal notaFiscal);
	public void enviarNotaFiscalParaBaixaEstoque(NotaFiscal notaFiscal);
	public NotaFiscal processarPedido(Pedido pedido) throws Exception;
	public boolean isInvalidPedido(Pedido pedido);
}
