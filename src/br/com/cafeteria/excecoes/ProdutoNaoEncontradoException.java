package br.com.cafeteria.excecoes;

public class ProdutoNaoEncontradoException extends Exception {

    public ProdutoNaoEncontradoException(String codigo) {
        super("Produto não encontrado no cardápio: " + codigo);
    }
}
