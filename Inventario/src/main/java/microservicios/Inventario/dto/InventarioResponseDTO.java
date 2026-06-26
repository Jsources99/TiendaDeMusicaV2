package microservicios.Inventario.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class InventarioResponseDTO {

    private Long id_producto;
    private String nombre;
    private double precio;
    private Integer stock;

}
