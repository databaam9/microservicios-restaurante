package com.Restaurante.Pedidos.repository;

import com.Restaurante.Pedidos.model.DetallePedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositoryDetallePedido extends JpaRepository<DetallePedido, Long> {
}
