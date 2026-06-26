package microservicio.pago;

import microservicio.pago.client.CarritoClient;
import microservicio.pago.dto.CartResponse;
import microservicio.pago.dto.PagoRequestDTO;
import microservicio.pago.dto.PagoResponseDTO;
import microservicio.pago.dto.UsuarioResponse;
import microservicio.pago.model.EstadoPago;
import microservicio.pago.model.MedioPago;
import microservicio.pago.model.Pago;
import microservicio.pago.repository.PagoRepository;
import microservicio.pago.service.PagoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Tests del servicio de Pago")
class PagoServiceTest {

    @Mock
    private PagoRepository pagoRepository;

    @Mock
    private CarritoClient carritoClient;

    @InjectMocks
    private PagoService pagoService;

    private Pago pagoTest;

    @BeforeEach
    void setUp() {
        pagoTest = Pago.builder()
                .id(1L)
                .idcarrito(10L)
                .idcliente(5L)
                .preciototal(350000.0)
                .estadopago(EstadoPago.PENDIENTE)
                .mediopago(MedioPago.TARJETA_DEBITO)
                .fechapago(LocalDateTime.now())
                .build();
    }

    @Test
    @DisplayName("Obtener pagos de un usuario")
    void testObtenerPagosUsuario() {
        when(pagoRepository.findByIdcliente(5L)).thenReturn(List.of(pagoTest));

        List<Pago> pagos = pagoService.obtenerPagosUsuario(5L);

        assertThat(pagos).hasSize(1);
        assertThat(pagos.get(0).getIdcliente()).isEqualTo(5L);
    }

    @Test
    @DisplayName("Confirmar pago exitosamente")
    void testConfirmarPago() {
        when(pagoRepository.findById(1L)).thenReturn(Optional.of(pagoTest));
        when(pagoRepository.save(any())).thenReturn(pagoTest);

        PagoResponseDTO response = pagoService.confirmarPago(1L);

        assertThat(response).isNotNull();
        verify(pagoRepository).save(any());
    }

    @Test
    @DisplayName("Lanzar excepción al confirmar pago inexistente")
    void testConfirmarPago_NotFound() {
        when(pagoRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> pagoService.confirmarPago(99L))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Pago no encontrado");
    }

    @Test
    @DisplayName("Obtener pagos pendientes")
    void testObtenerPagosPendientes() {
        when(pagoRepository.findByEstadopago(EstadoPago.PENDIENTE)).thenReturn(List.of(pagoTest));

        List<Pago> pendientes = pagoService.obtenerPagosPendientes();

        assertThat(pendientes).isNotEmpty();
        assertThat(pendientes.get(0).getEstadopago()).isEqualTo(EstadoPago.PENDIENTE);
    }
}
