package com.tiendamusica.carrito.Dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CartItemResponse {

    private Long id;
    private Long productId;
    private InventoryResponse producto;
    private Integer quantity;
    private Double price;
}
