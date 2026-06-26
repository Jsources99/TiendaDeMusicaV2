package microservicios.Inventario.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import microservicios.Inventario.Model.Inventario;
import microservicios.Inventario.service.InventarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/v1/inventario")
@RequiredArgsConstructor
@Tag(name = "Inventario", description = "Gestión de inventario de productos")
public class InventarioController {

    private final InventarioService inventarioService;

    @GetMapping
    @Operation(summary = "Listar todos los productos")
    public CollectionModel<EntityModel<Inventario>> listar() {
        List<EntityModel<Inventario>> items = inventarioService.findAll().stream()
                .map(inv -> EntityModel.of(inv,
                        linkTo(methodOn(InventarioController.class)
                                .findById(inv.getId_producto())).withSelfRel()))
                .toList();
        return CollectionModel.of(items,
                linkTo(methodOn(InventarioController.class).listar()).withSelfRel());
    }

    @GetMapping("/{id_producto}")
    @Operation(summary = "Obtener producto por ID")
    public ResponseEntity<EntityModel<Inventario>> findById(@PathVariable Long id_producto) {
        return inventarioService.findById(id_producto)
                .map(inv -> EntityModel.of(inv,
                        linkTo(methodOn(InventarioController.class)
                                .findById(id_producto)).withSelfRel(),
                        linkTo(methodOn(InventarioController.class)
                                .listar()).withRel("all-products")))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Crear producto")
    public ResponseEntity<EntityModel<Inventario>> create(@RequestBody Inventario inventario) {
        Inventario saved = inventarioService.save(inventario);
        EntityModel<Inventario> model = EntityModel.of(saved,
                linkTo(methodOn(InventarioController.class)
                        .findById(saved.getId_producto())).withSelfRel());
        return ResponseEntity.ok(model);
    }

    @DeleteMapping("/{id_producto}")
    @Operation(summary = "Eliminar producto")
    public ResponseEntity<Void> delete(@PathVariable Long id_producto) {
        inventarioService.delete(id_producto);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/bulk")
    @Operation(summary = "Cargar múltiples productos")
    public ResponseEntity<List<Inventario>> saveAll(@RequestBody List<Inventario> lista) {
        return ResponseEntity.ok(inventarioService.saveAll(lista));
    }
}
