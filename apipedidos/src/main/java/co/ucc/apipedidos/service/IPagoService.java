package co.ucc.apipedidos.service;

import java.util.List;
import java.util.Optional;

import co.ucc.apipedidos.model.Pago;

public interface IPagoService {
    Pago crearPago(double monto, Long pedidoId);
    List<Pago> listarPagos();
    Optional<Pago> obtenerPagoPorId(Long id);
}
