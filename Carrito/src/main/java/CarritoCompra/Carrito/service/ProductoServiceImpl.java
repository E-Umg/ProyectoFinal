package CarritoCompra.Carrito.service;

import CarritoCompra.Carrito.entity.Producto;
import CarritoCompra.Carrito.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository repo;

    public ProductoServiceImpl(ProductoRepository repo) {
        this.repo = repo;
    }

    @Override
    public Producto save(Producto p) { return repo.save(p); }

    @Override
    public List<Producto> findAll() { return repo.findAll(); }

    @Override
    public Optional<Producto> findById(Integer id) { return repo.findById(id); }

    @Override
    public void deleteById(Integer id) { repo.deleteById(id); }
}
