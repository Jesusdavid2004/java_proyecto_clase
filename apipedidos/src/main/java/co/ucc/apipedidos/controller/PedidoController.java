package co.ucc.apipedidos.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.ucc.apipedidos.dto.AgregarProductoRequest;
import co.ucc.apipedidos.dto.CrearPedidoRequest;
import co.ucc.apipedidos.dto.RegistrarEnvioRequest;
import co.ucc.apipedidos.model.Pedido;
import co.ucc.apipedidos.service.IPedidoService;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final IPedidoService pedidoService;

    @Autowired
    public PedidoController(IPedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @GetMapping
    public ResponseEntity<List<Pedido>> listarPedidos() {
        return ResponseEntity.ok(pedidoService.listarPedidos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> buscarPedido(@PathVariable Long id) {
        return ResponseEntity.ok(pedidoService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Pedido> crearPedido(@RequestBody CrearPedidoRequest request) {
        Pedido pedido = pedidoService.crearPedido(request.clienteId());
        return ResponseEntity.status(HttpStatus.CREATED).body(pedido);
    }

    @PostMapping("/{pedidoId}/detalles")
    public ResponseEntity<Pedido> agregarProducto(
            @PathVariable Long pedidoId,
            @RequestBody AgregarProductoRequest request
    ) {
        Pedido pedido = pedidoService.agregarProducto(
                pedidoId,
                request.productoId(),
                request.cantidad()
        );
        return ResponseEntity.ok(pedido);
    }

    @PostMapping("/{pedidoId}/envio")
    public ResponseEntity<Pedido> registrarEnvio(
            @PathVariable Long pedidoId,
            @RequestBody RegistrarEnvioRequest request
    ) {
        Pedido pedido = pedidoService.registrarEnvio(pedidoId, request.tipo());
        return ResponseEntity.ok(pedido);
    }

    @PutMapping("/{pedidoId}/confirmar")
    public ResponseEntity<Pedido> confirmarPedido(@PathVariable Long pedidoId) {
        Pedido pedido = pedidoService.confirmarPedido(pedidoId);
        return ResponseEntity.ok(pedido);
    }

    @GetMapping("/{pedidoId}/total")
    public ResponseEntity<Double> calcularTotalPedido(@PathVariable Long pedidoId) {
        return ResponseEntity.ok(pedidoService.calcularTotalPedido(pedidoId));
    }
}
