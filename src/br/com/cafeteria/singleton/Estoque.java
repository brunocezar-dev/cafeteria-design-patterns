package br.com.cafeteria.singleton;

import br.com.cafeteria.excecoes.EstoqueInsuficienteException;
import br.com.cafeteria.model.Produto;

import java.util.HashMap;
import java.util.Map;

/**
 * Padrão SINGLETON (lazy holder, thread-safe).
 * Um único estoque garante que todos os pedidos enxerguem as mesmas quantidades.
 */
public class Estoque {

    private final Map<String, Integer> quantidades = new HashMap<>();

    private Estoque() {
        quantidades.put("CAF01", 50);
        quantidades.put("CAP01", 30);
        quantidades.put("PAO01", 20);
        quantidades.put("BOL01", 5);
    }

    private static class Holder {
        private static final Estoque INSTANCIA = new Estoque();
    }

    public static Estoque getInstance() {
        return Holder.INSTANCIA;
    }

    public synchronized int disponivel(String codigo) {
        return quantidades.getOrDefault(codigo, 0);
    }

    public synchronized void validar(Produto produto, int quantidade) throws EstoqueInsuficienteException {
        int disponivel = disponivel(produto.getCodigo());
        if (quantidade > disponivel) {
            throw new EstoqueInsuficienteException(produto.getNome(), disponivel, quantidade);
        }
    }

    public synchronized void baixar(Produto produto, int quantidade) {
        quantidades.merge(produto.getCodigo(), -quantidade, Integer::sum);
    }
}
