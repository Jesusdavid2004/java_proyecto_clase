package co.ucc.apipedidos.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import co.ucc.apipedidos.model.Cliente;
import co.ucc.apipedidos.repository.ClienteRepository;

@Service
public class ClienteService implements IClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    public List<Cliente> obtenerClientes() {
        return clienteRepository.findAll();
    }

    @Override
    public Optional<Cliente> obtenerClientePorId(Long id) {
        return clienteRepository.findById(id);
    }

    @Override
    @Transactional
    public Cliente guardarCliente(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    @Override
    @Transactional
    public Cliente actualizarCliente(Long id, Cliente cliente) {
        return clienteRepository.findById(id)
                .map(clienteExistente -> {
                    clienteExistente.setNombre(cliente.getNombre());
                    clienteExistente.setDireccion(cliente.getDireccion());
                    clienteExistente.setTelefono(cliente.getTelefono());
                    clienteExistente.setCorreo(cliente.getCorreo());
                    return clienteRepository.save(clienteExistente);
                })
                .orElseThrow(() -> new IllegalArgumentException("No existe un cliente con id " + id));
    }

    @Override
    @Transactional
    public void eliminarCliente(Long id) {
        if (!clienteRepository.existsById(id)) {
            throw new IllegalArgumentException("No existe un cliente con id " + id);
        }
        clienteRepository.deleteById(id);
    }
}
