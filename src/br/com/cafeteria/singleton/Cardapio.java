package br.com.cafeteria.singleton;

import br.com.cafeteria.excecoes.ProdutoNaoEncontradoException;
import br.com.cafeteria.model.Produto;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Padrão SINGLETON (lazy holder, thread-safe).
 * Só existe um cardápio na cafeteria, compartilhado por todo o sistema.
 */
public class Cardapio {

    private final Map<String, Produto> produtos = new LinkedHashMap<>();

    private Cardapio() {
        adicionar(new Produto("CAF01", "Café expresso", new BigDecimal("6.00")));
        adicionar(new Produto("CAP01", "Cappuccino", new BigDecimal("9.50")));
        adicionar(new Produto("PAO01", "Pão de queijo", new BigDecimal("5.00")));
        adicionar(new Produto("BOL01", "Bolo de cenoura", new BigDecimal("8.00")));
    }

    private static class Holder {
        private static final Cardapio INSTANCIA = new Cardapio();
    }

    public static Cardapio getInstance() {
        return Holder.INSTANCIA;
    }

    private void adicionar(Produto produto) {
        produtos.put(produto.getCodigo(), produto);
    }

    public Produto buscar(String codigo) throws ProdutoNaoEncontradoException {
        Produto produto = produtos.get(codigo);
        if (produto == null) {
            throw new ProdutoNaoEncontradoException(codigo);
        }
        return produto;
    }

    public Collection<Produto> listar() {
        return produtos.values();
    }
}
