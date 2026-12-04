package one.digitalinnovation.gof.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import one.digitalinnovation.gof.model.Pedido;
import one.digitalinnovation.gof.service.PedidoService;

@RestController
@RequestMapping("pedidos")
public class PedidoRestController {

    @Autowired
    private PedidoService pedidoService;

    @GetMapping
    public ResponseEntity<Iterable<Pedido>> buscarTodos() {
        return ResponseEntity.ok(pedidoService.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(pedidoService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Pedido> criarPedido(
            @RequestParam Long clienteId,
            @RequestParam String descricaoProduto,
            @RequestParam String valorProduto,
            @RequestParam(defaultValue = "PADRAO") String modalidadeFrete) {
        Pedido novoPedido = pedidoService.criarPedido(clienteId, descricaoProduto, modalidadeFrete, valorProduto);
        return ResponseEntity.ok(novoPedido);
    }
}