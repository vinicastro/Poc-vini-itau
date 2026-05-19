package br.com.itau.geradornotafiscal.application.controller;

import br.com.itau.geradornotafiscal.domain.model.NotaFiscal;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;

import br.com.itau.geradornotafiscal.domain.model.Pedido;
import br.com.itau.geradornotafiscal.port.in.ProcessarPedidoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.InvalidObjectException;

@RestController
@RequestMapping("/api/pedido")
@Slf4j
public class GeradorNFController {

	@Autowired
	private ProcessarPedidoService processarPedidoService;


	/**
	 * Processa um pedido gerando sua nota fiscal e realizando a integração da nota fiscal com os demais setores
	 * @param pedido {@link Pedido}
	 * @return Nota Fiscal {@link ProcessarPedidoService#processarPedido(Pedido)}
	 */
	@PostMapping("/gerarNotaFiscal")
	public ResponseEntity<NotaFiscal> processarPedido(@RequestBody Pedido pedido) {
	try {
		NotaFiscal notaFiscal = processarPedidoService.processarPedido(pedido);
		log.info("Nota fiscal gerada {} com sucesso para o pedido: {}",notaFiscal.getIdNotaFiscal() ,pedido.getIdPedido());
		return new ResponseEntity<>(notaFiscal, HttpStatus.OK);
	} catch (NullPointerException e) {
		log.error("Erro ao gerar nota fiscal para o pedido");
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new NotaFiscal());
	} catch (InvalidObjectException e) {
		log.error(e.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new NotaFiscal());
	} catch (Exception e) {
		log.error(e.getMessage());
        throw new RuntimeException(e);
    }
    }
}
