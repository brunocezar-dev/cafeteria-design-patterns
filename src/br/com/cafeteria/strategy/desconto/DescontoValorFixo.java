package br.com.cafeteria.strategy.desconto;

import java.math.BigDecimal;

/**
 * Cupom de valor fixo (ex.: R$ 5 off). O total nunca fica negativo.
 */
public class DescontoValorFixo implements Desconto {

    private final String codigoCupom;
    private final BigDecimal valor;

    public DescontoValorFixo(String codigoCupom, BigDecimal valor) {
        this.codigoCupom = codigoCupom;
        this.valor = valor;
    }

    @Override
    public BigDecimal aplicar(BigDecimal subtotal) {
        return subtotal.subtract(valor).max(BigDecimal.ZERO);
    }

    @Override
    public String descricao() {
        return "cupom " + codigoCupom + " - R$ " + valor;
    }
}
