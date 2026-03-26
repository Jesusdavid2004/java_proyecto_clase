package co.ucc.apipedidos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import co.ucc.apipedidos.model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
