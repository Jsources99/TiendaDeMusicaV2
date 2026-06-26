package microservicio.pago.repository;

import microservicio.pago.model.EstadoPago;
import microservicio.pago.model.Pago;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PagoRepository extends JpaRepository<Pago, Long>{

    List<Pago> findByIdcliente(Long idCliente);
    List<Pago> findByEstadopago(EstadoPago estado);

}
