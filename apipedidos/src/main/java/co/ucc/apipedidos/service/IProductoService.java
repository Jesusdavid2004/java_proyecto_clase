package co.ucc.apipedidos.service;

import java.util.List;
import java.util.Optional;

import co.ucc.apipedidos.model.Producto;

public interface IProductoService {
    List<Producto> obtenerProductos();
    Optional<Producto> obtenerProductoPorId(Long id);
    Producto guardarProducto(Producto producto);
    Producto actualizarProducto(Long id, Producto producto);
    void eliminarProducto(Long id);
}
