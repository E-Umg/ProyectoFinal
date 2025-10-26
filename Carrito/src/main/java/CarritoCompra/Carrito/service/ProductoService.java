package CarritoCompra.Carrito.service;

import CarritoCompra.Carrito.entity.Producto;
import CarritoCompra.Carrito.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

public interface ProductoService {
    Producto save(Producto p);
    List<Producto> findAll();
    Optional<Producto> findById(Integer id);
    void deleteById(Integer id);
}
