package co.ucc.apipedidos.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import co.ucc.apipedidos.model.Pago;
import co.ucc.apipedidos.model.Pedido;
import co.ucc.apipedidos.repository.PagoRepository;
import co.ucc.apipedidos.repository.PedidoRepository;

@Service
public class PagoService implements IPagoService {

    private final PagoRepository pagoRepository;
    private final PedidoRepository pedidoRepository;

    public PagoService(PagoRepository pagoRepository, PedidoRepository pedidoRepository) {
        this.pagoRepository = pagoRepository;
        this.pedidoRepository = pedidoRepository;
    }

    @Override
    @Transactional
    public Pago crearPago(double monto, Long pedidoId) {
        Pedido pedido = pedidoRepository.findById(pedidoId)
                .orElseThrow(() -> new IllegalArgumentException("No existe un pedido con id " + pedidoId));

        if (pedido.getDetalles().isEmpty()) {
            throw new IllegalStateException("No se puede pagar un pedido sin productos");
        }

        Pago pago = new Pago(monto, pedido);
        pago.procesarPago();

        pedido.asociarPago(pago);
        pedido.marcarPagado();

        pedidoRepository.save(pedido);
        return pedido.getPago();
    }

    @Override
    public List<Pago> listarPagos() {
        return pagoRepository.findAll();
    }

    @Override
    public Optional<Pago> obtenerPagoPorId(Long id) {
        return pagoRepository.findById(id);
    }
}
