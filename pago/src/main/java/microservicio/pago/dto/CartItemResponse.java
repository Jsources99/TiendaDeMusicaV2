package microservicio.pago.dto;

import lombok.Data;

@Data
public class CartItemResponse {
    private Long id;
    private Long productId;
    private Integer quantity;
    private Double price;
}
