package one.digitalinnovation.gof.strategy;

import java.math.BigDecimal;
import org.springframework.stereotype.Service;

@Service("PADRAO")
public class FretePadrao implements FreteStrategy {
    @Override
    public BigDecimal calcular(BigDecimal valorPedido) {
        // Frete fixo de R$ 15,00
        return new BigDecimal("15.00");
    }
}