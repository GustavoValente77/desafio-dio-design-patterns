package one.digitalinnovation.gof.service;

import one.digitalinnovation.gof.model.Pedido;

public interface PedidoService {
    Iterable<Pedido> buscarTodos();
    Pedido buscarPorId(Long id);
    Pedido criarPedido(Long clienteId, String descricaoProduto, String modalidadeFrete, String valorProduto);
}