package co.ucc.apipedidos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import co.ucc.apipedidos.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
