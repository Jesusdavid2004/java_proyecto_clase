package co.ucc.apipedidos.service;

import java.util.List;

import co.ucc.apipedidos.model.Envio;
import co.ucc.apipedidos.model.Pedido;
import co.ucc.apipedidos.model.TipoEnvio;

public interface IPedidoService {
    Pedido crearPedido(Long clienteId);
    Pedido agregarProducto(Long pedidoId, Long productoId, int cantidad);
    Pedido registrarEnvio(Long pedidoId, Envio envio);
    Pedido registrarEnvio(Long pedidoId, TipoEnvio tipo);
    Pedido confirmarPedido(Long pedidoId);
    double calcularTotalPedido(Long pedidoId);
    Pedido buscarPorId(Long id);
    List<Pedido> listarPedidos();
}
