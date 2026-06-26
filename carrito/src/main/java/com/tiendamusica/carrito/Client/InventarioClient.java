package com.tiendamusica.carrito.Client;

import com.tiendamusica.carrito.Dto.InventoryResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "inventario-service",
        url = "http://localhost:8083"
)
public interface InventarioClient {
    @GetMapping("/api/v1/inventario/{id_producto}")
    InventoryResponse getProductById(
            @PathVariable("id_producto") Long id
    );
}
