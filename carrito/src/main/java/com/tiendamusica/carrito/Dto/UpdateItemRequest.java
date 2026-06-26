package com.tiendamusica.carrito.Dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateItemRequest {

    @NotNull(message = "La cantidad es obligatoria")
    @Min(value = 1,message = "Debe haber al menos 1")
    private Integer quantity;
}
