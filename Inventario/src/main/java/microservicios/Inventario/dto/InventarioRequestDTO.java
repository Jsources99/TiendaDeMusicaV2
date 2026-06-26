package microservicios.Inventario.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class InventarioRequestDTO {

    @NotBlank(message = "El nombre no puede estar vacío")
    private String nombre;

    private double precio;

    private Integer stock;

}
