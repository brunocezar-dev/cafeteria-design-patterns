package br.com.cafeteria.strategy.pagamento;

import java.math.BigDecimal;

public class Pix implements FormaPagamento {

    @Override
    public void pagar(BigDecimal valor) {
        System.out.printf("  [Pagamento] Pix de R$ %.2f confirmado.%n", valor);
    }

    @Override
    public String nome() {
        return "Pix";
    }
}
