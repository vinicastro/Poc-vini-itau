package br.com.itau.geradornotafiscal.application.controller;

import br.com.itau.geradornotafiscal.domain.model.NotaFiscal;
import br.com.itau.geradornotafiscal.domain.model.Pedido;
import br.com.itau.geradornotafiscal.port.in.ProcessarPedidoService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

public class GeradorNFControllerTest {
    @InjectMocks
    GeradorNFController geradorNFController;

    @Mock
    ProcessarPedidoService processarPedidoService;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void shouldNotThrowExceptionWhenPedidoIsValidAndNoServicesFail() throws Exception {
        Pedido pedido = new Pedido();
        Mockito.when(processarPedidoService.processarPedido(any(Pedido.class))).thenReturn(NotaFiscal.builder().build());
        geradorNFController.processarPedido(pedido);
        verify(processarPedidoService, times(1)).processarPedido(any(Pedido.class));

    }

    @Test
    public void shouldReturnBadRequestStatusWhenPedidoIsInvalid() throws Exception {
        Pedido pedido = new Pedido();
        Mockito.doThrow(NullPointerException.class).when(processarPedidoService).processarPedido(any(Pedido.class));
        ResponseEntity<NotaFiscal>  response = geradorNFController.processarPedido(pedido);
        Assertions.assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }

    @Test
    public void shoulThrowExceptionWhenSomeServiceFails() throws Exception {
        Pedido pedido = new Pedido();
        Mockito.doThrow(RuntimeException.class).when(processarPedidoService).processarPedido(any(Pedido.class));
        Assertions.assertThrows(RuntimeException.class, () -> geradorNFController.processarPedido(pedido));
    }

}
