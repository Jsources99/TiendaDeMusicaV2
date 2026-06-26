package microservicio.pago.dto;

import lombok.Data;
import microservicio.pago.model.MedioPago;

@Data
public class PagoRequestDTO {
    private MedioPago medioPago;
}
