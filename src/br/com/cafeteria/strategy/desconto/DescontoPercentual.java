package br.com.cafeteria.strategy.desconto;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Desconto em porcentagem. Serve para fidelidade, cupom, aniversário etc.
 */
public class DescontoPercentual implements Desconto {

    private final String nome;
    private final int percentual;

    public DescontoPercentual(String nome, int percentual) {
        if (percentual < 0 || percentual > 100) {
            throw new IllegalArgumentException("Percentual deve estar entre 0 e 100.");
        }
        this.nome = nome;
        this.percentual = percentual;
    }

    @Override
    public BigDecimal aplicar(BigDecimal subtotal) {
        BigDecimal fator = BigDecimal.valueOf(100 - percentual)
                .divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP);
        return subtotal.multiply(fator).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String descricao() {
        return nome + " - " + percentual + "%";
    }
}
