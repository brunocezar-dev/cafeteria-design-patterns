package br.com.cafeteria.strategy.pagamento;

import java.math.BigDecimal;

/**
 * Padrão STRATEGY: cada forma de pagamento é uma estratégia intercambiável.
 */
public interface FormaPagamento {

    void pagar(BigDecimal valor);

    String nome();
}
