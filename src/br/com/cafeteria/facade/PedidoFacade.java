package br.com.cafeteria.facade;

import br.com.cafeteria.excecoes.EstoqueInsuficienteException;
import br.com.cafeteria.excecoes.ProdutoNaoEncontradoException;
import br.com.cafeteria.model.ItemPedido;
import br.com.cafeteria.model.Pedido;
import br.com.cafeteria.model.Produto;
import br.com.cafeteria.singleton.Cardapio;
import br.com.cafeteria.singleton.Estoque;
import br.com.cafeteria.strategy.desconto.Desconto;
import br.com.cafeteria.strategy.pagamento.FormaPagamento;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Padrão FACADE: esconde a complexidade de montar, validar, cobrar,
 * baixar estoque e emitir comprovante atrás de UM método simples.
 * Quem usa o sistema só chama finalizarPedido().
 */
public class PedidoFacade {

    private static final AtomicInteger SEQUENCIA = new AtomicInteger(1);

    private final Cardapio cardapio = Cardapio.getInstance();
    private final Estoque estoque = Estoque.getInstance();

    public Pedido finalizarPedido(String cliente,
                                  Map<String, Integer> itensPorCodigo,
                                  Desconto desconto,
                                  FormaPagamento pagamento)
            throws ProdutoNaoEncontradoException, EstoqueInsuficienteException {

        // 1. Monta os itens a partir do cardápio
        List<ItemPedido> itens = montarItens(itensPorCodigo);

        // 2. Valida TODO o estoque antes de mexer em qualquer coisa
        for (ItemPedido item : itens) {
            estoque.validar(item.getProduto(), item.getQuantidade());
        }

        // 3. Calcula o valor (Strategy de desconto)
        BigDecimal subtotal = itens.stream()
                .map(ItemPedido::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal total = desconto.aplicar(subtotal);

        // 4. Cobra (Strategy de pagamento)
        pagamento.pagar(total);

        // 5. Só depois de pago baixa o estoque
        for (ItemPedido item : itens) {
            estoque.baixar(item.getProduto(), item.getQuantidade());
        }

        // 6. Emite o comprovante
        Pedido pedido = new Pedido(SEQUENCIA.getAndIncrement(), cliente, itens, subtotal,
                desconto.descricao(), total, pagamento.nome());
        System.out.println(pedido.gerarComprovante());
        return pedido;
    }

    private List<ItemPedido> montarItens(Map<String, Integer> itensPorCodigo)
            throws ProdutoNaoEncontradoException {
        List<ItemPedido> itens = new ArrayList<>();
        for (Map.Entry<String, Integer> entrada : itensPorCodigo.entrySet()) {
            Produto produto = cardapio.buscar(entrada.getKey());
            itens.add(new ItemPedido(produto, entrada.getValue()));
        }
        return itens;
    }
}
