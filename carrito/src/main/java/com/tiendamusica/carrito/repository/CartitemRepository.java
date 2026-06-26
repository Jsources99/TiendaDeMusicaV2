package com.tiendamusica.carrito.repository;

import com.tiendamusica.carrito.entity.CartItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartitemRepository extends JpaRepository<CartItemEntity, Long> {
}
