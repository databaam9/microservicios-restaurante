package com.Restaurante.Menu.Repository;

import com.Restaurante.Menu.Model.Plato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlatoRepository extends JpaRepository<Plato, Integer> {

    List<Plato> findByCategoria(String categoria);

    List<Plato> findByDisponible(Boolean disponible);

    List<Plato> findByNombreContaining(String nombre);


}
