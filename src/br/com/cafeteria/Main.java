package br.com.cafeteria;

import br.com.cafeteria.excecoes.EstoqueInsuficienteException;
import br.com.cafeteria.excecoes.ProdutoNaoEncontradoException;
import br.com.cafeteria.facade.PedidoFacade;
import br.com.cafeteria.singleton.Cardapio;
import br.com.cafeteria.singleton.Estoque;
import br.com.cafeteria.strategy.desconto.DescontoPercentual;
import br.com.cafeteria.strategy.desconto.DescontoValorFixo;
import br.com.cafeteria.strategy.desconto.SemDesconto;
import br.com.cafeteria.strategy.pagamento.CartaoCredito;
import br.com.cafeteria.strategy.pagamento.Dinheiro;
import br.com.cafeteria.strategy.pagamento.Pix;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== SINGLETON: mesma instância em todo o sistema ===");
        System.out.println("Cardápio é único? " + (Cardapio.getInstance() == Cardapio.getInstance()));
        System.out.println("Estoque é único?  " + (Estoque.getInstance() == Estoque.getInstance()));

        System.out.println("\n=== CARDÁPIO ===");
        Cardapio.getInstance().listar().forEach(System.out::println);

        PedidoFacade cafeteria = new PedidoFacade();

        try {
            System.out.println("\n>>> Pedido 1: Pix + desconto de fidelidade (Strategy)");
            Map<String, Integer> pedido1 = new LinkedHashMap<>();
            pedido1.put("CAP01", 2);
            pedido1.put("PAO01", 3);
            cafeteria.finalizarPedido("Ana", pedido1,
                    new DescontoPercentual("fidelidade", 10), new Pix());

            System.out.println("\n>>> Pedido 2: Cartão + cupom de valor fixo");
            Map<String, Integer> pedido2 = new LinkedHashMap<>();
            pedido2.put("BOL01", 2);
            pedido2.put("CAF01", 1);
            cafeteria.finalizarPedido("Bruno", pedido2,
                    new DescontoValorFixo("BEMVINDO5", new BigDecimal("5.00")),
                    new CartaoCredito("4321"));

            System.out.println("\n>>> Pedido 3: Dinheiro, sem desconto");
            Map<String, Integer> pedido3 = new LinkedHashMap<>();
            pedido3.put("CAF01", 2);
            cafeteria.finalizarPedido("Carla", pedido3,
                    new SemDesconto(), new Dinheiro(new BigDecimal("20.00")));

        } catch (ProdutoNaoEncontradoException | EstoqueInsuficienteException e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        }

        System.out.println("\n=== TRATAMENTO DE EXCEÇÕES ===");

        try {
            Map<String, Integer> demais = new LinkedHashMap<>();
            demais.put("BOL01", 10);
            cafeteria.finalizarPedido("Diego", demais, new SemDesconto(), new Pix());
        } catch (EstoqueInsuficienteException | ProdutoNaoEncontradoException e) {
            System.out.println("Pedido recusado: " + e.getMessage());
        }

        try {
            Map<String, Integer> inexistente = new LinkedHashMap<>();
            inexistente.put("XYZ99", 1);
            cafeteria.finalizarPedido("Elisa", inexistente, new SemDesconto(), new Pix());
        } catch (EstoqueInsuficienteException | ProdutoNaoEncontradoException e) {
            System.out.println("Pedido recusado: " + e.getMessage());
        }

        System.out.println("\nEstoque restante de bolo de cenoura: "
                + Estoque.getInstance().disponivel("BOL01"));
    }
}
