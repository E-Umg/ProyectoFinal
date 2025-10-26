package CarritoCompra.Carrito.service;

import CarritoCompra.Carrito.entity.Pedido;
import CarritoCompra.Carrito.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

public interface PedidoService {
    Pedido save(Pedido pedido);
    List<Pedido> findAll();
    Optional<Pedido> findById(Integer id);
    void deleteById(Integer id);
}