package com.tiendamusica.carrito.service;

import com.tiendamusica.carrito.Client.InventarioClient;
import com.tiendamusica.carrito.Client.UsuarioClient;
import com.tiendamusica.carrito.Dto.*;
import com.tiendamusica.carrito.entity.CartEntity;
import com.tiendamusica.carrito.entity.CartItemEntity;
import com.tiendamusica.carrito.repository.CartRepository;
import com.tiendamusica.carrito.repository.CartitemRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CartService {
    private final CartRepository cartRepository;
    private final CartitemRepository cartitemRepository;
    private final InventarioClient inventarioClient;
    private final UsuarioClient usuarioClient;

    private CartItemResponse mapToItemResponse(CartItemEntity item){
        InventoryResponse product = inventarioClient.getProductById(item.getProductId());
        return CartItemResponse.builder()
                .id(item.getId())
                .productId(item.getProductId())
                .producto(product)
                .quantity(item.getQuantity())
                .price(item.getPrice())
                .build();
    }

    private CartResponse mapToCartResponse(CartEntity cart, String username){
        UsuarioResponse user = usuarioClient.getByUsername(username);

        List<CartItemResponse> items = cart.getItems()
                .stream()
                .map(this::mapToItemResponse)
                .toList();

        Double total = cart.getItems()
                .stream()
                .mapToDouble(item ->
                        item.getPrice() * item.getQuantity()
                )
                .sum();

        return CartResponse.builder()
                .cartId(cart.getId())
                .client(user)
                .items(items)
                .total(total)
                .build();
    }

    public CartResponse createCart(Long userId, String username) {
        CartEntity cart = CartEntity.builder()
                .userId(userId)
                .build();

        cart = cartRepository.save(cart);

        CartResponse response = mapToCartResponse(cart, username);

        System.out.println("Cart: " + cart);
        System.out.println("Response: " + response);

        return response;
    }

    public CartResponse getCartByUserId(Long userId, String username){
        CartEntity cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Carrito no encontrado"));
        return mapToCartResponse(cart ,username);
    }

    @Transactional
    public CartResponse addItem(
            Long userId,
            AddItemRequest request, String username
    ){

        InventoryResponse product =
                inventarioClient.getProductById(
                        request.getProductId()
                );

        if(product.getStock() < request.getQuantity()){

            throw new RuntimeException(
                    "Stock insuficiente"
            );
        }

        CartEntity cart = cartRepository.findByUserId(userId)
                .orElseGet(() -> {

                    CartEntity newCart = CartEntity.builder()
                            .userId(userId)
                            .build();

                    return cartRepository.save(newCart);
                });

        CartItemEntity existingItem = cart.getItems()
                .stream()
                .filter(item ->
                        item.getProductId()
                                .equals(request.getProductId())
                )
                .findFirst()
                .orElse(null);

        if(existingItem != null){

            existingItem.setQuantity(
                    existingItem.getQuantity()
                            + request.getQuantity()
            );

            cartitemRepository.save(existingItem);

        } else {

            CartItemEntity newItem =
                    CartItemEntity.builder()
                            .cart(cart)
                            .productId(product.getId_producto())
                            .quantity(request.getQuantity())
                            .price(product.getPrecio())
                            .build();

            cartitemRepository.save(newItem);

            cart.getItems().add(newItem);
        }

        return mapToCartResponse(cart, username);
    }

    public CartResponse updateItem(Long itemId, UpdateItemRequest request,String username){
        CartItemEntity item = cartitemRepository.findById(itemId)
                .orElseThrow(()-> new RuntimeException("Item no encontrado"));
        item.setQuantity(request.getQuantity());
        cartitemRepository.save(item);
        return mapToCartResponse(item.getCart(), username);
    }

    public CartResponse deleteItem(Long itemId, String username){
        CartItemEntity item = cartitemRepository.findById(itemId)
                .orElseThrow(()-> new RuntimeException("Item no encontrado"));
        CartEntity cart = item.getCart();
        cartitemRepository.delete(item);
        return mapToCartResponse(cart, username);
    }

    public void clearCart(Long userId){
        CartEntity cart = cartRepository.findByUserId(userId)
                .orElseThrow(()->new RuntimeException("Carrito no encontrado"));
        cartitemRepository.deleteAll(cart.getItems());
    }

}
