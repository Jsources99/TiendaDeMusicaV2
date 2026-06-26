package microservicio.pago.dto;

import lombok.Data;

import java.util.List;

@Data
public class CartResponse {
    private Long cartId;
    private UsuarioResponse client;
    private List<CartItemResponse> items;
    private Double total;

}
