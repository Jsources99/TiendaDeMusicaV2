package microservicio.pago.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "pago")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long idcarrito;

    private Long idcliente;

    private Double preciototal;

    @Enumerated(EnumType.STRING)
    private EstadoPago estadopago;

    @Enumerated(EnumType.STRING)
    private MedioPago mediopago;

    private LocalDateTime fechapago;
}