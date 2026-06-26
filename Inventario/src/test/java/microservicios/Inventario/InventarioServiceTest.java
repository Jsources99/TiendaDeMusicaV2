package microservicios.Inventario;

import microservicios.Inventario.Model.Inventario;
import microservicios.Inventario.repository.InventarioRepository;
import microservicios.Inventario.service.InventarioService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Tests del servicio de Inventario")
class InventarioServiceTest {

    @Mock
    private InventarioRepository inventarioRepository;

    @InjectMocks
    private InventarioService inventarioService;

    private Inventario productoTest;

    @BeforeEach
    void setUp() {
        productoTest = new Inventario(1L, "Guitarra Eléctrica", 350000, 10);
    }

    @Test
    @DisplayName("Obtener todos los productos")
    void testFindAll() {
        when(inventarioRepository.findAll()).thenReturn(List.of(productoTest));

        List<Inventario> result = inventarioService.findAll();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getNombre()).isEqualTo("Guitarra Eléctrica");
    }

    @Test
    @DisplayName("Guardar producto exitosamente")
    void testSave() {
        when(inventarioRepository.save(any())).thenReturn(productoTest);

        Inventario saved = inventarioService.save(productoTest);

        assertThat(saved).isNotNull();
        assertThat(saved.getId_producto()).isEqualTo(1L);
        verify(inventarioRepository).save(productoTest);
    }

    @Test
    @DisplayName("Encontrar producto por ID")
    void testFindById() {
        when(inventarioRepository.findById(1L)).thenReturn(Optional.of(productoTest));

        Optional<Inventario> result = inventarioService.findById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getNombre()).isEqualTo("Guitarra Eléctrica");
    }

    @Test
    @DisplayName("Lanzar excepción al actualizar producto inexistente")
    void testUpdate_NotFound() {
        when(inventarioRepository.existsById(99L)).thenReturn(false);
        productoTest.setId_producto(99L);

        assertThatThrownBy(() -> inventarioService.update(productoTest))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("No existe el producto");
    }
}
