package microservicio.pago.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import microservicio.pago.dto.PagoRequestDTO;
import microservicio.pago.dto.PagoResponseDTO;
import microservicio.pago.model.Pago;
import microservicio.pago.service.PagoService;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/pagos")
@RequiredArgsConstructor
@Tag(name = "Pagos", description = "Gestión de pagos")
public class PagoController {

    private final PagoService pagoService;

    @PostMapping("/crear/{userId}")
    @Operation(summary = "Crear un nuevo pago")
    public ResponseEntity<EntityModel<PagoResponseDTO>> crearPago(
            @PathVariable Long userId,
            @RequestHeader("Authorization") String token,
            @RequestBody PagoRequestDTO request) {

        PagoResponseDTO pago = pagoService.crearPago(token, userId, request);
        EntityModel<PagoResponseDTO> model = EntityModel.of(pago,
                linkTo(methodOn(PagoController.class).obtenerPagosUsuario(userId)).withRel("mis-pagos"));
        return ResponseEntity.ok(model);
    }

    @GetMapping("/usuario/{userId}")
    @Operation(summary = "Obtener pagos de un usuario")
    public ResponseEntity<List<Pago>> obtenerPagosUsuario(@PathVariable Long userId) {
        return ResponseEntity.ok(pagoService.obtenerPagosUsuario(userId));
    }

    @GetMapping("/pendientes")
    @Operation(summary = "Listar pagos pendientes")
    public ResponseEntity<List<Pago>> obtenerPendientes() {
        return ResponseEntity.ok(pagoService.obtenerPagosPendientes());
    }

    @PatchMapping("/{id}/confirmar")
    @Operation(summary = "Confirmar un pago")
    public ResponseEntity<EntityModel<PagoResponseDTO>> confirmarPago(@PathVariable Long id) {
        PagoResponseDTO pago = pagoService.confirmarPago(id);
        EntityModel<PagoResponseDTO> model = EntityModel.of(pago,
                linkTo(methodOn(PagoController.class).confirmarPago(id)).withSelfRel());
        return ResponseEntity.ok(model);
    }

    @PatchMapping("/{id}/rechazar")
    @Operation(summary = "Rechazar un pago")
    public ResponseEntity<EntityModel<PagoResponseDTO>> rechazarPago(@PathVariable Long id) {
        PagoResponseDTO pago = pagoService.rechazarPago(id);
        EntityModel<PagoResponseDTO> model = EntityModel.of(pago,
                linkTo(methodOn(PagoController.class).rechazarPago(id)).withSelfRel());
        return ResponseEntity.ok(model);
    }
}
