package br.com.cafeteria.model;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

public class Pedido {

    private final int numero;
    private final String cliente;
    private final List<ItemPedido> itens;
    private final BigDecimal subtotal;
    private final String descricaoDesconto;
    private final BigDecimal total;
    private final String formaPagamento;

    public Pedido(int numero, String cliente, List<ItemPedido> itens, BigDecimal subtotal,
                  String descricaoDesconto, BigDecimal total, String formaPagamento) {
        this.numero = numero;
        this.cliente = cliente;
        this.itens = Collections.unmodifiableList(itens);
        this.subtotal = subtotal;
        this.descricaoDesconto = descricaoDesconto;
        this.total = total;
        this.formaPagamento = formaPagamento;
    }

    public int getNumero() { return numero; }
    public String getCliente() { return cliente; }
    public List<ItemPedido> getItens() { return itens; }
    public BigDecimal getSubtotal() { return subtotal; }
    public BigDecimal getTotal() { return total; }

    public String gerarComprovante() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n==============================================\n");
        sb.append(String.format("  COMPROVANTE - Pedido #%d%n", numero));
        sb.append(String.format("  Cliente: %s%n", cliente));
        sb.append("----------------------------------------------\n");
        for (ItemPedido item : itens) {
            sb.append(String.format("  %dx %-20s R$ %7.2f%n",
                    item.getQuantidade(), item.getProduto().getNome(), item.getSubtotal()));
        }
        sb.append("----------------------------------------------\n");
        sb.append(String.format("  Subtotal:            R$ %7.2f%n", subtotal));
        sb.append(String.format("  Desconto (%s)%n", descricaoDesconto));
        sb.append(String.format("  TOTAL:               R$ %7.2f%n", total));
        sb.append(String.format("  Pagamento: %s%n", formaPagamento));
        sb.append("==============================================\n");
        return sb.toString();
    }
}
