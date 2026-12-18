package br.com.cafeteria.strategy.desconto;

import java.math.BigDecimal;

/**
 * Padrão STRATEGY: cada regra de desconto é uma estratégia intercambiável.
 */
public interface Desconto {

    BigDecimal aplicar(BigDecimal subtotal);

    String descricao();
}
