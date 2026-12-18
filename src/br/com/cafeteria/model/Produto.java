package br.com.cafeteria.model;

import java.math.BigDecimal;

public class Produto {

    private final String codigo;
    private final String nome;
    private final BigDecimal preco;

    public Produto(String codigo, String nome, BigDecimal preco) {
        this.codigo = codigo;
        this.nome = nome;
        this.preco = preco;
    }

    public String getCodigo() { return codigo; }
    public String getNome() { return nome; }
    public BigDecimal getPreco() { return preco; }

    @Override
    public String toString() {
        return String.format("[%s] %-18s R$ %6.2f", codigo, nome, preco);
    }
}
