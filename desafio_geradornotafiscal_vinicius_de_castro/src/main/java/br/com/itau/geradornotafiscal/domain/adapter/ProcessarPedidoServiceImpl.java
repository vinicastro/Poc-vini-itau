package br.com.itau.geradornotafiscal.domain.adapter;

import br.com.itau.geradornotafiscal.domain.model.*;
import br.com.itau.geradornotafiscal.port.in.*;
import br.com.itau.geradornotafiscal.port.strategy.AliquotaStrategy;
import br.com.itau.geradornotafiscal.domain.factory.AliquotaStrategyFactory;
import br.com.itau.geradornotafiscal.port.strategy.RegiaoStrategy;
import br.com.itau.geradornotafiscal.domain.factory.RegiaoStrategyFactory;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.InvalidObjectException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProcessarPedidoServiceImpl implements ProcessarPedidoService {

	private final CalculadoraAliquotaProdutoService calculadoraAliquotaProdutoService;
	private final EntregaService entregaService;
	private final FinanceiroService financeiroService;
	private final EstoqueService estoqueService;
	private final RegistroService registroService;
	private final Executor executor = Executors.newFixedThreadPool(3);

	/**
	 * Recebe um pedido e retorna uma nota fiscal
	 * @param pedido {@link Pedido}
	 * @return notafiscal {@link NotaFiscal}
	 */
	@Override
	public NotaFiscal gerarNotaFiscal(Pedido pedido) {
		log.info("Gerando nota de fiscal da Pedido {}", pedido.getIdPedido());
		Destinatario destinatario = pedido.getDestinatario();
		List<ItemNotaFiscal> itemNotaFiscalList;
		double valorTotalItens = pedido.getValorTotalItens();

		AliquotaStrategy aliquotaStrategy = AliquotaStrategyFactory.getStrategy(destinatario);
		RegiaoStrategy regiaoStrategy = RegiaoStrategyFactory.getRegiaoStrategy(destinatario);


		Double aliquota = aliquotaStrategy.getAliquota(valorTotalItens);
		itemNotaFiscalList = calculadoraAliquotaProdutoService.calcularAliquota(pedido.getItens(),aliquota);

		double valorFrete = pedido.getValorFrete();
		double valorFreteComPercentual = regiaoStrategy.getvalorFreteComPercentual(valorFrete);

		// Create the NotaFiscal object
		String idNotaFiscal = UUID.randomUUID().toString();

        NotaFiscal notafiscal = NotaFiscal.builder()
                .idNotaFiscal(idNotaFiscal)
                .data(LocalDateTime.now())
                .valorTotalItens(pedido.getValorTotalItens())
                .valorFrete(valorFreteComPercentual)
                .itens(itemNotaFiscalList)
                .destinatario(pedido.getDestinatario())
                .build();
		log.info("Nota Fiscal {} gerada para o pedido {}", notafiscal.getIdNotaFiscal(), pedido.getIdPedido());
		return notafiscal;
	}

	/**
	 * Chama o serviço de registrar nota fiscal
	 * @param notaFiscal {@link  NotaFiscal}
	 */
	@Override
	public void registrarNotaFiscal(NotaFiscal notaFiscal){
		try {
			registroService.registrarNotaFiscal(notaFiscal);
		} catch (RuntimeException e) {
			throw e;
		}
	}

	/**
	 * Chama o serviço de agendar entrega a partir de uma nota fiscal
	 * @param notaFiscal {@link  NotaFiscal}
	 */
	@Override
	public void agendarEntrega(NotaFiscal notaFiscal){
		try{
			entregaService.agendarEntrega(notaFiscal);
		}
		catch(RuntimeException e){
			throw e;
		}
	}

	/**
	 * Chama o serviço enviar uma nota fiscal para o contas a receber
	 * @param notaFiscal {@link  NotaFiscal}
	 */
	@Override
	public void enviarNotaFiscalParaContasReceber(NotaFiscal notaFiscal){
		try{
			financeiroService.enviarNotaFiscalParaContasReceber(notaFiscal);

		}catch (RuntimeException e) {
			throw e;
		}
	}

	/**
	 * Chama o serviço de dar baixa no estoque a partir de uma nota fiscal
	 * @param notaFiscal {@link  NotaFiscal}
	 */
	@Override
	public void enviarNotaFiscalParaBaixaEstoque(NotaFiscal notaFiscal) {
		try{
			estoqueService.enviarNotaFiscalParaBaixaEstoque(notaFiscal);

		} catch (RuntimeException e) {
			throw e;
		}
	}

	/**
	 * Processa um pedido verificando se seu corpo é valido,
	 * gerando a nota fiscal e posteriormente chamando os demais
	 * serviços do ciclo de vida do pedido
	 * @param pedido {@link Pedido}
	 * @return
	 * @throws InvalidObjectException
	 * @throws RuntimeException
	 */
	@Override
	public NotaFiscal processarPedido(Pedido pedido) throws InvalidObjectException, RuntimeException {
		try {
			boolean isInvalidPedido = this.isInvalidPedido(pedido);
			if(isInvalidPedido){
				throw new InvalidObjectException("O corpo do Pedido não é válido");
			}
			NotaFiscal notaFiscal = this.gerarNotaFiscal(pedido);
			if(notaFiscal.getIdNotaFiscal() == null){
				throw new RuntimeException();
			}


			this.enviarNotaFiscalParaBaixaEstoque(notaFiscal);

			executor.execute(() -> this.enviarNotaFiscalParaContasReceber(notaFiscal));
			executor.execute(() -> this.agendarEntrega(notaFiscal));
			executor.execute(() -> this.registrarNotaFiscal(notaFiscal));
			return notaFiscal;
		} catch (RuntimeException e) {
			log.error("Falha ao chamar os serviços. Pedido: {}", pedido.getIdPedido());
			throw e;
		} catch (InvalidObjectException e) {
			throw e;
		}
	}

	/**
	 * Valida se o pedido tem as informações para ser processado
	 * @param pedido {@link Pedido}
	 * @return boolean
	 */
	@Override
	public boolean isInvalidPedido(Pedido pedido) {
		try {
			log.info("Validando o corpo do Pedido: {}", pedido.getIdPedido());
			return pedido.getItens() == null
					|| pedido.getItens().isEmpty()
					|| pedido.getIdPedido() == 0
					|| pedido.getData() == null
					|| pedido.getDestinatario() == null
					|| pedido.getDestinatario().getEnderecos().isEmpty()
					|| pedido.getDestinatario().getTipoPessoa() == null
					|| (pedido.getDestinatario().getRegimeTributacao() == null
					&& pedido.getDestinatario().getTipoPessoa() == TipoPessoa.JURIDICA);
		}catch (NullPointerException e) {
			return false;
		}
	}
}