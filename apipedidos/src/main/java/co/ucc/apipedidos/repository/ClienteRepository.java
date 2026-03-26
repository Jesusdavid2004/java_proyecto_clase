package co.ucc.apipedidos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import co.ucc.apipedidos.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
