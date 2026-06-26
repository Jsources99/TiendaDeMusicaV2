package microservicio.pago.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import microservicio.pago.model.EstadoPago;
import microservicio.pago.model.MedioPago;

import java.time.LocalDateTime;

@Data
@Builder
public class PagoResponseDTO {

    private Long id;
    private Long idcarrito;
    private Long idcliente;
    private double total;
    private EstadoPago estado;
    private MedioPago medioPago;
    private LocalDateTime fecha;

}
