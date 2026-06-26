package com.tiendamusica.carrito.Client;

import com.tiendamusica.carrito.Dto.UsuarioResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "usuarios-service", url = "http://localhost:8081")
public interface UsuarioClient {
    @GetMapping("/users/username/{username}")
    UsuarioResponse getByUsername(@PathVariable("username") String username);

}
