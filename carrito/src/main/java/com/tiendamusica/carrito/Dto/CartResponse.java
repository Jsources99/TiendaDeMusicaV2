package com.tiendamusica.carrito.Dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class CartResponse {

    private Long cartId;
    private UsuarioResponse client;
    private List<CartItemResponse> items;
    private Double total;
}
