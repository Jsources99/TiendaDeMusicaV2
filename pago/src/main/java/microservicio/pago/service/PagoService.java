package microservicio.pago.service;

import lombok.RequiredArgsConstructor;
import microservicio.pago.client.CarritoClient;
import microservicio.pago.dto.CartResponse;
import microservicio.pago.dto.PagoRequestDTO;
import microservicio.pago.dto.PagoResponseDTO;
import microservicio.pago.model.EstadoPago;
import microservicio.pago.model.Pago;
import microservicio.pago.repository.PagoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PagoService {

    private final PagoRepository pagoRepository;
    private final CarritoClient carritoClient;

    private PagoResponseDTO mapToResponse(Pago pago){

        return PagoResponseDTO.builder()
                .id(pago.getId())
                .idcarrito(pago.getIdcarrito())
                .idcliente(pago.getIdcliente())
                .total(pago.getPreciototal())
                .estado(pago.getEstadopago())
                .medioPago(pago.getMediopago())
                .fecha(pago.getFechapago())
                .build();
    }

    public PagoResponseDTO crearPago(
            String token,
            Long userId,
            PagoRequestDTO request
    ){

        CartResponse cart =
                carritoClient.getCart(userId, token);

        Pago pago = Pago.builder()
                .idcarrito(cart.getCartId())
                .idcliente(cart.getClient().getId())
                .preciototal(cart.getTotal())
                .estadopago(EstadoPago.PENDIENTE)
                .mediopago(request.getMedioPago())
                .fechapago(LocalDateTime.now())
                .build();

        Pago saved = pagoRepository.save(pago);

        return mapToResponse(saved);
    }

    public List<Pago> obtenerPagosUsuario(Long userId){
        return pagoRepository.findByIdcliente(userId);
    }

    public List<Pago> obtenerPagosPendientes(){
        return pagoRepository.findByEstadopago(
                EstadoPago.PENDIENTE
        );
    }

    public PagoResponseDTO confirmarPago(Long id){

        Pago pago = pagoRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Pago no encontrado")
                );

        pago.setEstadopago(
                EstadoPago.PAGADO
        );

        Pago updated = pagoRepository.save(pago);

        return mapToResponse(updated);
    }

    public PagoResponseDTO rechazarPago(Long id){

        Pago pago = pagoRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Pago no encontrado")
                );

        pago.setEstadopago(
                EstadoPago.RECHAZADO
        );

        Pago updated = pagoRepository.save(pago);

        return mapToResponse(updated);
    }
}
