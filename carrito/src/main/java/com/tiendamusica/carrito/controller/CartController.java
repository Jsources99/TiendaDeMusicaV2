package com.tiendamusica.carrito.controller;

import com.tiendamusica.carrito.Client.UsuarioClient;
import com.tiendamusica.carrito.Dto.AddItemRequest;
import com.tiendamusica.carrito.Dto.CartResponse;
import com.tiendamusica.carrito.Dto.UpdateItemRequest;
import com.tiendamusica.carrito.Dto.UsuarioResponse;
import com.tiendamusica.carrito.service.CartService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
@Tag(name = "Carrito", description = "Gestión del carrito de compras")
public class CartController {

    private final CartService cartService;
    private final UsuarioClient usuarioClient;

    private String getCurrentUsername() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }

    @PostMapping("/{userId}")
    @Operation(summary = "Crear carrito para el usuario")
    public ResponseEntity<EntityModel<CartResponse>> createCart() {
        String username = getCurrentUsername();
        UsuarioResponse user = usuarioClient.getByUsername(username);
        CartResponse cart = cartService.createCart(user.getId(), username);
        EntityModel<CartResponse> model = EntityModel.of(cart,
                linkTo(methodOn(CartController.class).mostrarCarrito(user.getId())).withSelfRel());
        return ResponseEntity.ok(model);
    }

    @GetMapping("/{userId}/items")
    @Operation(summary = "Agregar item al carrito")
    public ResponseEntity<EntityModel<CartResponse>> addItem(@RequestBody @Valid AddItemRequest request) {
        String username = getCurrentUsername();
        UsuarioResponse user = usuarioClient.getByUsername(username);
        CartResponse cart = cartService.addItem(user.getId(), request, username);
        EntityModel<CartResponse> model = EntityModel.of(cart,
                linkTo(methodOn(CartController.class).mostrarCarrito(user.getId())).withSelfRel());
        return ResponseEntity.ok(model);
    }

    @PutMapping("/items/{itemId}")
    @Operation(summary = "Actualizar cantidad de un item")
    public ResponseEntity<EntityModel<CartResponse>> updateItem(@PathVariable Long itemId,
                                                                  @RequestBody @Valid UpdateItemRequest request) {
        String username = getCurrentUsername();
        CartResponse cart = cartService.updateItem(itemId, request, username);
        EntityModel<CartResponse> model = EntityModel.of(cart,
                linkTo(methodOn(CartController.class).mostrarCarrito(null)).withRel("carrito"));
        return ResponseEntity.ok(model);
    }

    @DeleteMapping("/item/{itemId}")
    @Operation(summary = "Eliminar item del carrito")
    public ResponseEntity<EntityModel<CartResponse>> deleteItem(@PathVariable Long itemId) {
        String username = getCurrentUsername();
        CartResponse cart = cartService.deleteItem(itemId, username);
        EntityModel<CartResponse> model = EntityModel.of(cart,
                linkTo(methodOn(CartController.class).mostrarCarrito(null)).withRel("carrito"));
        return ResponseEntity.ok(model);
    }

    @DeleteMapping("/{userId}")
    @Operation(summary = "Vaciar carrito")
    public ResponseEntity<String> clearCart(@PathVariable Long userId) {
        cartService.clearCart(userId);
        return ResponseEntity.ok("Carrito vaciado correctamente");
    }

    @GetMapping("/{userId}")
    @Operation(summary = "Ver carrito del usuario")
    public ResponseEntity<EntityModel<CartResponse>> mostrarCarrito(@PathVariable Long userId) {
        String username = getCurrentUsername();
        UsuarioResponse user = usuarioClient.getByUsername(username);
        CartResponse cart = cartService.getCartByUserId(user.getId(), username);
        EntityModel<CartResponse> model = EntityModel.of(cart,
                linkTo(methodOn(CartController.class).mostrarCarrito(userId)).withSelfRel());
        return ResponseEntity.ok(model);
    }
}
