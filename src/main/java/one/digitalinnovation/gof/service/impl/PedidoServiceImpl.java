package one.digitalinnovation.gof.service.impl;

import java.math.BigDecimal;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import one.digitalinnovation.gof.model.Cliente;
import one.digitalinnovation.gof.model.Pedido;
import one.digitalinnovation.gof.model.PedidoRepository;
import one.digitalinnovation.gof.service.ClienteService;
import one.digitalinnovation.gof.service.PedidoService;
import one.digitalinnovation.gof.strategy.FreteStrategy;

@Service
public class PedidoServiceImpl implements PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ClienteService clienteService;

    @Autowired
    private Map<String, FreteStrategy> fretesStrategy;

    @Override
    public Iterable<Pedido> buscarTodos() {
        return pedidoRepository.findAll();
    }

    @Override
    public Pedido buscarPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado com ID: " + id));
    }

    @Override
    public Pedido criarPedido(Long clienteId, String descricaoProduto, String modalidadeFrete, String valorProduto) {
        Cliente cliente = clienteService.buscarPorId(clienteId);

        String chaveModalidade = modalidadeFrete.toUpperCase();
        FreteStrategy strategy = fretesStrategy.getOrDefault(chaveModalidade, fretesStrategy.get("PADRAO"));

        BigDecimal valorItem = new BigDecimal(valorProduto);
        BigDecimal valorFrete = strategy.calcular(valorItem);
        BigDecimal valorTotal = valorItem.add(valorFrete);

        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setDescricaoProduto(descricaoProduto);
        pedido.setModalidadeFrete(chaveModalidade);
        pedido.setValorProduto(valorItem);
        pedido.setValorFrete(valorFrete);
        pedido.setValorTotal(valorTotal);

        return pedidoRepository.save(pedido);
    }
}