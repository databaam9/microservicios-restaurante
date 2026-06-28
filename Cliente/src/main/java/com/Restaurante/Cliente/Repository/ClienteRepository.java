package com.Restaurante.Cliente.Repository;


import com.Restaurante.Cliente.Model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {

    List<Cliente> findByNombre(String nombre);

}
