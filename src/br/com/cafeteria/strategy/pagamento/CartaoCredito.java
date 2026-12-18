package br.com.cafeteria.strategy.pagamento;

import java.math.BigDecimal;

public class CartaoCredito implements FormaPagamento {

    private final String finalCartao;

    public CartaoCredito(String finalCartao) {
        this.finalCartao = finalCartao;
    }

    @Override
    public void pagar(BigDecimal valor) {
        System.out.printf("  [Pagamento] Cartão final %s aprovado: R$ %.2f.%n", finalCartao, valor);
    }

    @Override
    public String nome() {
        return "Cartão de crédito (final " + finalCartao + ")";
    }
}
