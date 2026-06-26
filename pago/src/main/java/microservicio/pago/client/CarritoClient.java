package microservicio.pago.client;

import microservicio.pago.dto.CartResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(
        name = "carrito-service",
        url = "http://localhost:8082"
)
public interface CarritoClient {

    @GetMapping("/cart/{userId}")
    CartResponse getCart(@PathVariable("userId") Long userId,
            @RequestHeader("Authorization") String token
    );
}