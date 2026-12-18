package br.com.cafeteria.strategy.pagamento;

import java.math.BigDecimal;

public class Dinheiro implements FormaPagamento {

    private final BigDecimal valorEntregue;

    public Dinheiro(BigDecimal valorEntregue) {
        this.valorEntregue = valorEntregue;
    }

    @Override
    public void pagar(BigDecimal valor) {
        if (valorEntregue.compareTo(valor) < 0) {
            throw new IllegalStateException("Valor entregue insuficiente para pagar R$ " + valor);
        }
        System.out.printf("  [Pagamento] Dinheiro recebido: R$ %.2f | troco: R$ %.2f.%n",
                valorEntregue, valorEntregue.subtract(valor));
    }

    @Override
    public String nome() {
        return "Dinheiro";
    }
}
