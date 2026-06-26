package com.tiendamusica.carrito.Dto;

import lombok.Data;

@Data
public class InventoryResponse {
    private Long id_producto;
    private String nombre;
    private Double precio;
    private Integer stock;
}
