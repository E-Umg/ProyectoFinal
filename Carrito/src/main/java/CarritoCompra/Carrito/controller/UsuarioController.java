package CarritoCompra.Carrito.controller;

import CarritoCompra.Carrito.entity.Login;
import CarritoCompra.Carrito.entity.Usuario;
import CarritoCompra.Carrito.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {
    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    // POST -> Crear usuario
    // Ruta Postman: POST http://localhost:8080/api/usuarios
    @PostMapping
    public ResponseEntity<Usuario> crear(@RequestBody Usuario usuario) {
        Usuario saved = service.save(usuario);
        return ResponseEntity.ok(saved);
    }

    // GET -> Obtener todos
    // Ruta Postman: GET http://localhost:8080/api/usuarios
    @GetMapping
    public ResponseEntity<List<Usuario>> listar() {
        return ResponseEntity.ok(service.findAll());
    }

    // GET -> Obtener por id
    // Ruta Postman: GET http://localhost:8080/api/usuarios/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> obtener(@PathVariable Integer id) {
        Optional<Usuario> u = service.findById(id);
        return u.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // PUT -> Actualizar usuario
    // Ruta Postman: PUT http://localhost:8080/api/usuarios/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Usuario> actualizar(@PathVariable Integer id, @RequestBody Usuario usuario) {
        Optional<Usuario> existing = service.findById(id);
        if (existing.isEmpty()) return ResponseEntity.notFound().build();
        Usuario u = existing.get();
        u.setNombre(usuario.getNombre());
        u.setApellido(usuario.getApellido());
        u.setCorreo(usuario.getCorreo());
        u.setPassword(usuario.getPassword());
        u.setRol(usuario.getRol());
        Usuario saved = service.save(u);
        return ResponseEntity.ok(saved);
    }

    // DELETE -> Eliminar
    // Ruta Postman: DELETE http://localhost:8080/api/usuarios/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // POST -> Login simple (comprobar correo + password)
    // Ruta Postman: POST http://localhost:8080/api/usuarios/login
    @PostMapping("/login")
    public ResponseEntity<Usuario> login(@RequestBody Login login) {
        Optional<Usuario> opt = service.findByCorreo(login.getCorreo());
        if (opt.isPresent()) {
            Usuario u = opt.get();
            if (u.getPassword().equals(login.getPassword())) {
                return ResponseEntity.ok(u);
            } else {
                return ResponseEntity.status(401).build();
            }
        } else {
            return ResponseEntity.status(404).build();
        }
    }
//  {
//        "nombre": "Juan",
//            "apellido": "Perez",
//            "correo": "juan@mail.com",
//            "password": "1234",
//            "rol": "USER"
//    }

//    POST http://localhost:8080/api/usuarios → body JSON con nombre, apellido, correo, password.
//
//    GET http://localhost:8080/api/usuarios
//
//    GET http://localhost:8080/api/usuarios/{id}
//
//    PUT http://localhost:8080/api/usuarios/{id} → body JSON actualizado
//
//    DELETE http://localhost:8080/api/usuarios/{id}
//}
    
}

