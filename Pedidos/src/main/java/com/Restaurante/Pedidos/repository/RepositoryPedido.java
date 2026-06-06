package com.Restaurante.Pedidos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.Restaurante.Pedidos.model.Pedidos;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RepositoryPedido extends JpaRepository<Pedidos, Long> {

    @Query("select p FROM Pedidos p where p.id=:id ")
    List<Pedidos> buscarPorId(@Param("id")long id);

}
