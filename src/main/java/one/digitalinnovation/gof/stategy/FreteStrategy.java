package one.digitalinnovation.gof.strategy;

import java.math.BigDecimal;

public interface FreteStrategy {
    BigDecimal calcular(BigDecimal valorPedido);
}