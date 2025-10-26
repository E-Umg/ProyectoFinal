package CarritoCompra.Carrito.controller;

import CarritoCompra.Carrito.entity.Pedido;
import CarritoCompra.Carrito.service.PedidoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/pedidos")
@CrossOrigin(origins = "*")
public class PedidoController {
    private final PedidoService service;

    public PedidoController(PedidoService service) {
        this.service = service;
    }

    // POST -> Crear pedido
    // Ruta Postman: POST http://localhost:8080/api/pedidos
    @PostMapping
    public ResponseEntity<Pedido> crear(@RequestBody Pedido pedido) {
        if (pedido.getFecha() == null) {
            pedido.setFecha(new Date());
        }
        return ResponseEntity.ok(service.save(pedido));
    }

    // GET -> Obtener todos
    // Ruta Postman: GET http://localhost:8080/api/pedidos
    @GetMapping
    public ResponseEntity<List<Pedido>> listar() {
        return ResponseEntity.ok(service.findAll());
    }

    // GET -> Obtener por id
    // Ruta Postman: GET http://localhost:8080/api/pedidos/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Pedido> obtener(@PathVariable Integer id) {
        Optional<Pedido> p = service.findById(id);
        return p.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // PUT -> Actualizar pedido
    // Ruta Postman: PUT http://localhost:8080/api/pedidos/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Pedido> actualizar(@PathVariable Integer id, @RequestBody Pedido pedido) {
        Optional<Pedido> opt = service.findById(id);
        if (opt.isEmpty()) return ResponseEntity.notFound().build();
        Pedido p = opt.get();
        p.setFecha(pedido.getFecha());
        p.setCorreo(pedido.getCorreo());
        p.setCantidad(pedido.getCantidad());
        p.setNombre(pedido.getNombre());
        return ResponseEntity.ok(service.save(p));
    }

    // DELETE -> Eliminar pedido
    // Ruta Postman: DELETE http://localhost:8080/api/pedidos/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

//    POST http://localhost:8080/api/pedidos → body JSON fecha en formato YYYY-MM-DD, correo, cantidad, nombre
//
//    GET http://localhost:8080/api/pedidos
//
//    PUT http://localhost:8080/api/pedidos/{id}
//
//    DELETE http://localhost:8080/api/pedidos/{id}
}
