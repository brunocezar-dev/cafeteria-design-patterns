package br.com.cafeteria.strategy.desconto;

import java.math.BigDecimal;

public class SemDesconto implements Desconto {

    @Override
    public BigDecimal aplicar(BigDecimal subtotal) {
        return subtotal;
    }

    @Override
    public String descricao() {
        return "sem desconto";
    }
}
