package com.tiendamusica.carrito;

import com.tiendamusica.carrito.Client.InventarioClient;
import com.tiendamusica.carrito.Client.UsuarioClient;
import com.tiendamusica.carrito.Dto.*;
import com.tiendamusica.carrito.entity.CartEntity;
import com.tiendamusica.carrito.entity.CartItemEntity;
import com.tiendamusica.carrito.repository.CartRepository;
import com.tiendamusica.carrito.repository.CartitemRepository;
import com.tiendamusica.carrito.service.CartService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.util.ArrayList;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Tests del servicio de Carrito")
class CartServiceTest {

    @Mock
    private CartRepository cartRepository;
    @Mock
    private CartitemRepository cartitemRepository;
    @Mock
    private InventarioClient inventarioClient;
    @Mock
    private UsuarioClient usuarioClient;

    @InjectMocks
    private CartService cartService;

    private CartEntity cartTest;
    private UsuarioResponse usuarioTest;

    @BeforeEach
    void setUp() {
        cartTest = CartEntity.builder()
                .id(1L)
                .userId(5L)
                .items(new ArrayList<>())
                .build();

        usuarioTest = new UsuarioResponse();
        usuarioTest.setId(5L);
        usuarioTest.setUsername("testuser");
    }

    @Test
    @DisplayName("Crear carrito exitosamente")
    void testCreateCart() {
        when(cartRepository.save(any())).thenReturn(cartTest);
        when(usuarioClient.getByUsername("testuser")).thenReturn(usuarioTest);

        CartResponse response = cartService.createCart(5L, "testuser");
        System.out.println(response);

        assertThat(response).isNotNull();
        assertThat(response.getCartId()).isEqualTo(1L);
    }

    @Test
    @DisplayName("Obtener carrito existente por userId")
    void testGetCartByUserId() {
        when(cartRepository.findByUserId(5L)).thenReturn(Optional.of(cartTest));
        when(usuarioClient.getByUsername("testuser")).thenReturn(usuarioTest);

        CartResponse response = cartService.getCartByUserId(5L, "testuser");

        assertThat(response).isNotNull();
    }

    @Test
    @DisplayName("Lanzar excepción si carrito no existe")
    void testGetCartByUserId_NotFound() {
        when(cartRepository.findByUserId(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> cartService.getCartByUserId(99L, "testuser"))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Carrito no encontrado");
    }
}
