package com.Restaurante.Pago.repository;

import com.Restaurante.Pago.enums.EstadoPago;
import com.Restaurante.Pago.model.Pago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RepositoryPago extends JpaRepository<Pago, Long> {

    @Query("SELECT p FROM Pago p WHERE p.id = :id")
    List<Pago> buscarPorId(@Param("id") Long id);

    @Query("SELECT p FROM Pago p WHERE p.pedidoId = :pedidoId")
    List<Pago> buscarPorPedidoId(@Param("pedidoId") Long pedidoId);

    @Query("SELECT p FROM Pago p WHERE p.estadoPago = :estado")
    List<Pago> buscarPorEstado(@Param("estado") EstadoPago estado);
}
