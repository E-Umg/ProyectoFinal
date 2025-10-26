package CarritoCompra.Carrito.controller;


import CarritoCompra.Carrito.entity.Producto;
import CarritoCompra.Carrito.service.ProductoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "*")
public class ProductoController {
    private final ProductoService service;
    public ProductoController(ProductoService service) { this.service = service; }

    // POST -> Crear producto
    // Ruta Postman: POST http://localhost:8080/api/productos
    @PostMapping
    public ResponseEntity<Producto> crear(@RequestBody Producto producto) {
        return ResponseEntity.ok(service.save(producto));
    }

    // GET -> Obtener todos
    // Ruta Postman: GET http://localhost:8080/api/productos
    @GetMapping
    public ResponseEntity<List<Producto>> listar() {
        return ResponseEntity.ok(service.findAll());
    }

    // GET -> Obtener por id
    // Ruta Postman: GET http://localhost:8080/api/productos/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtener(@PathVariable Integer id) {
        Optional<Producto> p = service.findById(id);
        return p.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // PUT -> Actualizar producto
    // Ruta Postman: PUT http://localhost:8080/api/productos/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizar(@PathVariable Integer id, @RequestBody Producto producto) {
        Optional<Producto> opt = service.findById(id);
        if (opt.isEmpty()) return ResponseEntity.notFound().build();
        Producto p = opt.get();
        p.setNombre(producto.getNombre());
        p.setDescripcion(producto.getDescripcion());
        p.setPrecio(producto.getPrecio());
        p.setCantidad(producto.getCantidad());
        p.setImagen(producto.getImagen());
        p.setUsuario(producto.getUsuario());
        return ResponseEntity.ok(service.save(p));
    }

    // DELETE -> Eliminar producto
    // Ruta Postman: DELETE http://localhost:8080/api/productos/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    //{
    //  "nombre": "Camiseta",
    //  "descripcion": "Algodón 100%",
    //  "precio": 19.99,
    //  "cantidad": 20,
    //  "imagen": 1,
    //  "usuario": { "id": 1 }
    //}
    //



//    POST http://localhost:8080/api/productos → body JSON nombre, descripcion, precio, cantidad, imagen, usuario: {id: ...} (si quieres asociar usuario)
//
//    GET http://localhost:8080/api/productos
//
//    GET http://localhost:8080/api/productos/{id}
//
//    PUT http://localhost:8080/api/productos/{id}
//
//    DELETE http://localhost:8080/api/productos/{id}
}
