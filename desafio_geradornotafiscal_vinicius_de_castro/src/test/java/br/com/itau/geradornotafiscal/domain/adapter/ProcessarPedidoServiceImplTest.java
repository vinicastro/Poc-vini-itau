package br.com.itau.geradornotafiscal.domain.adapter;

import br.com.itau.geradornotafiscal.domain.model.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.io.InvalidObjectException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

public class ProcessarPedidoServiceImplTest {

    @InjectMocks
    ProcessarPedidoServiceImpl processarPedidoService;

    @Mock
    RegistroServiceImpl registroServiceImpl;
    @Mock
    FinanceiroServiceImpl financeiroServiceImpl;
    @Mock
    EstoqueServiceImpl estoqueServiceImpl;
    @Mock
    EntregaServiceImpl entregaServiceImpl;
    @Mock
    CalculadoraAliquotaProdutoServiceServiceImpl calculadoraAliquotaProdutoServiceImpl;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }


    @Test
    public void shouldGenerateNotaFiscalForTipoPessoaFisica() {
        Pedido pedido = new Pedido();
        pedido.setValorTotalItens(400);
        pedido.setValorFrete(100);
        Destinatario destinatario = new Destinatario();
        destinatario.setTipoPessoa(TipoPessoa.FISICA);


        Endereco endereco = new Endereco();
        endereco.setFinalidade(Finalidade.ENTREGA);
        endereco.setRegiao(Regiao.SUDESTE);
        destinatario.setEnderecos(Arrays.asList(endereco));

        pedido.setDestinatario(destinatario);


        Item item = new Item();
        item.setValorUnitario(100);
        item.setQuantidade(4);
        pedido.setItens(Arrays.asList(item));

        ItemNotaFiscal mockItemNotaFiscal =  ItemNotaFiscal.builder().build();
        List<ItemNotaFiscal> mockListItemNotaFiscal = new ArrayList<ItemNotaFiscal>();
        mockListItemNotaFiscal.add(mockItemNotaFiscal);

        Mockito.when(calculadoraAliquotaProdutoServiceImpl.calcularAliquota(any(pedido.getItens().getClass()), any(double.class))).thenReturn(mockListItemNotaFiscal);
        NotaFiscal notaFiscal = processarPedidoService.gerarNotaFiscal(pedido);

        Assertions.assertNotNull(notaFiscal);
        Assertions.assertNotNull(notaFiscal.getIdNotaFiscal());
    }

    @Test
    public void shouldGenerateNotaFiscalForTipoPessoaJuridica() {
        Pedido pedido = new Pedido();
        pedido.setValorTotalItens(6000);
        pedido.setValorFrete(100);
        Destinatario destinatario = new Destinatario();
        destinatario.setTipoPessoa(TipoPessoa.JURIDICA);
        destinatario.setRegimeTributacao(RegimeTributacaoPJ.LUCRO_PRESUMIDO);


        Endereco endereco = new Endereco();
        endereco.setFinalidade(Finalidade.ENTREGA);
        endereco.setRegiao(Regiao.SUDESTE);
        destinatario.setEnderecos(Arrays.asList(endereco));

        pedido.setDestinatario(destinatario);


        Item item = new Item();
        item.setValorUnitario(1000);
        item.setQuantidade(6);
        pedido.setItens(Arrays.asList(item));

        ItemNotaFiscal mockItemNotaFiscal =  ItemNotaFiscal.builder().build();
        List<ItemNotaFiscal> mockListItemNotaFiscal = new ArrayList<ItemNotaFiscal>();
        mockListItemNotaFiscal.add(mockItemNotaFiscal);

        Mockito.when(calculadoraAliquotaProdutoServiceImpl.calcularAliquota(any(pedido.getItens().getClass()), any(double.class))).thenReturn(mockListItemNotaFiscal);

        NotaFiscal notaFiscal = processarPedidoService.gerarNotaFiscal(pedido);
        Assertions.assertNotNull(notaFiscal);
        Assertions.assertNotNull(notaFiscal.getIdNotaFiscal());
    }

    @Test
    public void shouldNotThrowRuntimeExceptionWhenEntregaServiceWorks(){
        NotaFiscal notafiscal = NotaFiscal.builder().build();
        Mockito.doNothing().when(entregaServiceImpl).agendarEntrega(any(NotaFiscal.class));
        processarPedidoService.agendarEntrega(notafiscal);
        verify(entregaServiceImpl, times(1)).agendarEntrega(any(NotaFiscal.class));

    }

    @Test
    public void shouldThrowRuntimeExceptionWhenEntregaServiceFails() throws RuntimeException{
        NotaFiscal notafiscal = NotaFiscal.builder().build();
        Mockito.doThrow(RuntimeException.class).when(entregaServiceImpl).agendarEntrega(any(NotaFiscal.class));
        Assertions.assertThrows(RuntimeException.class, () -> processarPedidoService.agendarEntrega(notafiscal));
    }


    @Test
    public void shouldNotThrowRuntimeExceptionWhenRegistroServiceWorks(){
        NotaFiscal notafiscal = NotaFiscal.builder().build();
        Mockito.doNothing().when(registroServiceImpl).registrarNotaFiscal(any(NotaFiscal.class));
        processarPedidoService.registrarNotaFiscal(notafiscal);
        verify(registroServiceImpl, times(1)).registrarNotaFiscal(any(NotaFiscal.class));

    }

    @Test
    public void shouldThrowRuntimeExceptionWhenRegistroServiceFails() throws RuntimeException{
        NotaFiscal notafiscal = NotaFiscal.builder().build();
        Mockito.doThrow(RuntimeException.class).when(registroServiceImpl).registrarNotaFiscal(any(NotaFiscal.class));
        Assertions.assertThrows(RuntimeException.class, () -> processarPedidoService.registrarNotaFiscal(notafiscal));
    }


    @Test
    public void shouldNotThrowRuntimeExceptionWhenFinanceiroServiceWorks(){
        NotaFiscal notafiscal = NotaFiscal.builder().build();
        Mockito.doNothing().when(financeiroServiceImpl).enviarNotaFiscalParaContasReceber(any(NotaFiscal.class));
        processarPedidoService.enviarNotaFiscalParaContasReceber(notafiscal);
        verify(financeiroServiceImpl, times(1)).enviarNotaFiscalParaContasReceber(any(NotaFiscal.class));

    }

    @Test
    public void shouldThrowRuntimeExceptionWhenFinanceiroServiceFails() throws RuntimeException{
        NotaFiscal notafiscal = NotaFiscal.builder().build();
        Mockito.doThrow(RuntimeException.class).when(financeiroServiceImpl).enviarNotaFiscalParaContasReceber(any(NotaFiscal.class));
        Assertions.assertThrows(RuntimeException.class, () -> processarPedidoService.enviarNotaFiscalParaContasReceber(notafiscal));
    }


    @Test
    public void shouldNotThrowRuntimeExceptionWhenEstoqueServiceWorks(){
        NotaFiscal notafiscal = NotaFiscal.builder().build();
        Mockito.doNothing().when(estoqueServiceImpl).enviarNotaFiscalParaBaixaEstoque(any(NotaFiscal.class));
        estoqueServiceImpl.enviarNotaFiscalParaBaixaEstoque(notafiscal);
        verify(estoqueServiceImpl, times(1)).enviarNotaFiscalParaBaixaEstoque(any(NotaFiscal.class));

    }

    @Test
    public void shouldThrowRuntimeExceptionWhenEstoqueServiceFails() throws RuntimeException{
        NotaFiscal notafiscal = NotaFiscal.builder().build();
        Mockito.doThrow(RuntimeException.class).when(estoqueServiceImpl).enviarNotaFiscalParaBaixaEstoque(any(NotaFiscal.class));
        Assertions.assertThrows(RuntimeException.class, () -> processarPedidoService.enviarNotaFiscalParaBaixaEstoque(notafiscal));
    }

    @Test
    public void shouldReturnTrueWhenPedidoIsInvalid() {
        Pedido pedido = Pedido.builder().build();
        boolean isInvalid = processarPedidoService.isInvalidPedido(pedido);
        Assertions.assertTrue(isInvalid);
    }

    @Test
    public void shouldReturnFalseWhenPedidoIsValid() {
        Pedido pedido = new Pedido();
        pedido.setValorTotalItens(6000);
        pedido.setValorFrete(100);

        Endereco endereco = new Endereco();
        endereco.setLogradouro("Logradouro");
        endereco.setFinalidade(Finalidade.ENTREGA);
        endereco.setRegiao(Regiao.SUDESTE);
        List<Endereco> enderecos = new ArrayList<>();
        enderecos.add(endereco);

        Destinatario destinatario = new Destinatario();
        destinatario.setTipoPessoa(TipoPessoa.JURIDICA);
        destinatario.setRegimeTributacao(RegimeTributacaoPJ.LUCRO_PRESUMIDO);
        destinatario.setEnderecos(enderecos);

        Item item = new Item();
        item.setValorUnitario(1000);
        item.setQuantidade(6);
        pedido.setItens(Arrays.asList(item));
        pedido.setIdPedido(1);
        pedido.setDestinatario(destinatario);
        pedido.setData(LocalDate.of(2024, 9, 4));

        boolean isInvalid = processarPedidoService.isInvalidPedido(pedido);
        Assertions.assertFalse(isInvalid);
    }

    @Test
    public void shouldProcessPedidoAndNotThrowExceptionWhenAllServicesWorksAndPedidoIsValid() throws Exception {
        Pedido pedido = new Pedido();
        pedido.setValorTotalItens(6000);
        pedido.setValorFrete(100);

        Endereco endereco = new Endereco();
        endereco.setLogradouro("Logradouro");
        endereco.setFinalidade(Finalidade.ENTREGA);
        endereco.setRegiao(Regiao.SUDESTE);
        List<Endereco> enderecos = new ArrayList<>();
        enderecos.add(endereco);

        Destinatario destinatario = new Destinatario();
        destinatario.setTipoPessoa(TipoPessoa.JURIDICA);
        destinatario.setRegimeTributacao(RegimeTributacaoPJ.LUCRO_PRESUMIDO);
        destinatario.setEnderecos(enderecos);

        Item item = new Item();
        item.setValorUnitario(1000);
        item.setQuantidade(6);
        pedido.setItens(Arrays.asList(item));
        pedido.setIdPedido(1);
        pedido.setDestinatario(destinatario);
        pedido.setData(LocalDate.of(2024, 9, 4));

        ItemNotaFiscal mockItemNotaFiscal =  ItemNotaFiscal.builder().build();
        List<ItemNotaFiscal> mockListItemNotaFiscal = new ArrayList<ItemNotaFiscal>();
        mockListItemNotaFiscal.add(mockItemNotaFiscal);


        Mockito.when(calculadoraAliquotaProdutoServiceImpl.calcularAliquota(any(pedido.getItens().getClass()), any(double.class))).thenReturn(mockListItemNotaFiscal);
        Mockito.doNothing().when(estoqueServiceImpl).enviarNotaFiscalParaBaixaEstoque(any(NotaFiscal.class));
        Mockito.doNothing().when(financeiroServiceImpl).enviarNotaFiscalParaContasReceber(any(NotaFiscal.class));
        Mockito.doNothing().when(entregaServiceImpl).agendarEntrega(any(NotaFiscal.class));
        Mockito.doNothing().when(registroServiceImpl).registrarNotaFiscal(any(NotaFiscal.class));

        processarPedidoService.processarPedido(pedido);



        verify(estoqueServiceImpl, times(1)).enviarNotaFiscalParaBaixaEstoque(any(NotaFiscal.class));
        verify(financeiroServiceImpl, times(1)).enviarNotaFiscalParaContasReceber(any(NotaFiscal.class));
        verify(entregaServiceImpl, times(1)).agendarEntrega(any(NotaFiscal.class));
        verify(registroServiceImpl, times(1)).registrarNotaFiscal(any(NotaFiscal.class));
    }

    @Test
    public void shouldNotProcessPedidoAndThrowInvalidObjectExceptionWhenPedidoIsInvalid() {
        Pedido pedido = Pedido.builder().build();
        Assertions.assertThrows(InvalidObjectException.class, () -> processarPedidoService.processarPedido(pedido));
    }

    @Test
    public void shouldNotProcessPedidoAndThrowRuntimeExceptionWhenSomeServiceFails() {
        Pedido pedido = new Pedido();
        pedido.setValorTotalItens(6000);
        pedido.setValorFrete(100);

        Endereco endereco = new Endereco();
        endereco.setLogradouro("Logradouro");
        endereco.setFinalidade(Finalidade.ENTREGA);
        endereco.setRegiao(Regiao.SUDESTE);
        List<Endereco> enderecos = new ArrayList<>();
        enderecos.add(endereco);

        Destinatario destinatario = new Destinatario();
        destinatario.setTipoPessoa(TipoPessoa.JURIDICA);
        destinatario.setRegimeTributacao(RegimeTributacaoPJ.LUCRO_PRESUMIDO);
        destinatario.setEnderecos(enderecos);

        Item item = new Item();
        item.setValorUnitario(1000);
        item.setQuantidade(6);
        pedido.setItens(Arrays.asList(item));
        pedido.setIdPedido(1);
        pedido.setDestinatario(destinatario);
        pedido.setData(LocalDate.of(2024, 9, 4));
        Mockito.doThrow(RuntimeException.class).when(estoqueServiceImpl).enviarNotaFiscalParaBaixaEstoque(any(NotaFiscal.class));
        Assertions.assertThrows(RuntimeException.class, () -> processarPedidoService.processarPedido(pedido));
    }

}