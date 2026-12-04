package one.digitalinnovation.gof.strategy;

import java.math.BigDecimal;
import org.springframework.stereotype.Service;

@Service("RETIRADA")
public class FreteRetirada implements FreteStrategy {
    @Override
    public BigDecimal calcular(BigDecimal valorPedido) {
        return BigDecimal.ZERO;
    }
}