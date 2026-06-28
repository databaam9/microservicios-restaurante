package com.Restaurante.Cliente.Service;


import com.Restaurante.Cliente.Model.Cliente;
import com.Restaurante.Cliente.Repository.ClienteRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
@Transactional
public class ClienteService {

    private static final Logger log =
            LoggerFactory.getLogger(ClienteService.class);

    @Autowired
    private ClienteRepository clienteRepository;

    public List<Cliente> findAll() {

        log.info("Consultando todos los clientes");

        return clienteRepository.findAll();
    }

    public Cliente findById(Integer clienteId) {

        log.info("Buscando cliente clienteId={}", clienteId);

        return clienteRepository.findById(clienteId)
                .orElseThrow(() -> {
                    log.error("Cliente no encontrado clienteId={}", clienteId);
                    return new RuntimeException("Cliente no encontrado");
                });
    }

    public Cliente save(Cliente cliente) {

        log.info("Registrando cliente nombre={}",
                cliente.getNombre());

        Cliente clienteGuardado = clienteRepository.save(cliente);

        log.info("Cliente creado clienteId={} nombre={}",
                clienteGuardado.getClienteId(),
                clienteGuardado.getNombre());

        return clienteGuardado;
    }

    public void delete(Integer clienteId) {

        log.warn("Eliminando cliente clienteId={}", clienteId);

        clienteRepository.deleteById(clienteId);

        log.info("Cliente eliminado clienteId={}", clienteId);
    }
}
