package one.digitalinnovation.gof.strategy;

import java.math.BigDecimal;
import org.springframework.stereotype.Service;

@Service("EXPRESSO")
public class FreteExpresso implements FreteStrategy {
    @Override
    public BigDecimal calcular(BigDecimal valorPedido) {
        // 10% do valor do pedido
        return valorPedido.multiply(new BigDecimal("0.10"));
    }
}