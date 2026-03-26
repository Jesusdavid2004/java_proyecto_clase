package co.ucc.apipedidos.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import co.ucc.apipedidos.model.Cliente;
import co.ucc.apipedidos.model.DetallePedido;
import co.ucc.apipedidos.model.Envio;
import co.ucc.apipedidos.model.Pedido;
import co.ucc.apipedidos.model.Producto;
import co.ucc.apipedidos.model.TipoEnvio;
import co.ucc.apipedidos.repository.ClienteRepository;
import co.ucc.apipedidos.repository.PedidoRepository;
import co.ucc.apipedidos.repository.ProductoRepository;

@Service
public class PedidoService implements IPedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProductoRepository productoRepository;

    public PedidoService(
            PedidoRepository pedidoRepository,
            ClienteRepository clienteRepository,
            ProductoRepository productoRepository
    ) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.productoRepository = productoRepository;
    }

    @Override
    @Transactional
    public Pedido crearPedido(Long clienteId) {
        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new IllegalArgumentException("No existe un cliente con id " + clienteId));

        Pedido pedido = new Pedido(cliente);
        return pedidoRepository.save(pedido);
    }

    @Override
    @Transactional
    public Pedido agregarProducto(Long pedidoId, Long productoId, int cantidad) {
        Pedido pedido = buscarPorId(pedidoId);

        Producto producto = productoRepository.findById(productoId)
                .orElseThrow(() -> new IllegalArgumentException("No existe un producto con id " + productoId));

        DetallePedido detalle = new DetallePedido(producto, cantidad, producto.getPrecio());
        pedido.agregarDetalle(detalle);

        return pedidoRepository.save(pedido);
    }

    @Override
    @Transactional
    public Pedido registrarEnvio(Long pedidoId, Envio envio) {
        Pedido pedido = buscarPorId(pedidoId);
        pedido.setEnvio(envio);
        return pedidoRepository.save(pedido);
    }

    @Override
    @Transactional
    public Pedido registrarEnvio(Long pedidoId, TipoEnvio tipo) {
        Pedido pedido = buscarPorId(pedidoId);
        double pesoTotal = pedido.calcularPesoTotal();

        if (pesoTotal <= 0) {
            throw new IllegalStateException("El pedido debe tener productos antes de asignar envío");
        }

        Envio envio = new Envio(tipo, pesoTotal);
        pedido.setEnvio(envio);

        return pedidoRepository.save(pedido);
    }

    @Override
    @Transactional
    public Pedido confirmarPedido(Long pedidoId) {
        Pedido pedido = buscarPorId(pedidoId);
        pedido.confirmar();
        return pedidoRepository.save(pedido);
    }

    @Override
    public double calcularTotalPedido(Long pedidoId) {
        Pedido pedido = buscarPorId(pedidoId);
        return pedido.calcularTotal();
    }

    @Override
    public Pedido buscarPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No existe un pedido con id " + id));
    }

    @Override
    public List<Pedido> listarPedidos() {
        return pedidoRepository.findAll();
    }
}
