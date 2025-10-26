package CarritoCompra.Carrito.service;

import CarritoCompra.Carrito.entity.Pedido;
import CarritoCompra.Carrito.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository repo;

    public PedidoServiceImpl(PedidoRepository repo) {
        this.repo = repo;
    }

    @Override
    public Pedido save(Pedido pedido) { return repo.save(pedido); }

    @Override
    public List<Pedido> findAll() { return repo.findAll(); }

    @Override
    public Optional<Pedido> findById(Integer id) { return repo.findById(id); }

    @Override
    public void deleteById(Integer id) { repo.deleteById(id); }
}