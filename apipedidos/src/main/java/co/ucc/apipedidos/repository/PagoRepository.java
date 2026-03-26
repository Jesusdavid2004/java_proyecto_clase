package co.ucc.apipedidos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import co.ucc.apipedidos.model.Pago;

public interface PagoRepository extends JpaRepository<Pago, Long> {
}
