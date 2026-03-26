package co.ucc.apipedidos.service;

import java.util.List;
import java.util.Optional;

import co.ucc.apipedidos.model.Cliente;

public interface IClienteService {
    List<Cliente> obtenerClientes();
    Optional<Cliente> obtenerClientePorId(Long id);
    Cliente guardarCliente(Cliente cliente);
    Cliente actualizarCliente(Long id, Cliente cliente);
    void eliminarCliente(Long id);
}
