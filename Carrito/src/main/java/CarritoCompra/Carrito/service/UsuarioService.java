package CarritoCompra.Carrito.service;

import CarritoCompra.Carrito.entity.Usuario;
import CarritoCompra.Carrito.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


public interface UsuarioService {
    Usuario save(Usuario usuario);
    List<Usuario> findAll();
    Optional<Usuario> findById(Integer id);
    void deleteById(Integer id);
    Optional<Usuario> findByCorreo(String correo);

    }
