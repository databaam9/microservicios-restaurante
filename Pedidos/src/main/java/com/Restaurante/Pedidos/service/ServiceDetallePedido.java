package com.Restaurante.Pedidos.service;

import com.Restaurante.Pedidos.model.DetallePedido;
import com.Restaurante.Pedidos.repository.RepositoryDetallePedido;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
@Service
@Transactional
public class ServiceDetallePedido {
    private static final Logger log =
            LoggerFactory.getLogger(ServiceDetallePedido.class);

    @Autowired
    private RepositoryDetallePedido repositoryDetallePedido;

    public List<DetallePedido> findAll() {

        log.info("Consultando todos los detalles de pedidos");

        return repositoryDetallePedido.findAll();
    }

    public DetallePedido findById(Long id) {

        log.info("Buscando detalle pedido id={}", id);

        return repositoryDetallePedido.findById(id)
                .orElseThrow(() -> {
                    log.error("Detalle pedido no encontrado id={}", id);
                    return new RuntimeException("Detalle pedido no encontrado");
                });
    }

    public DetallePedido save(DetallePedido detallePedido) {

        log.info("Guardando detalle pedido");

        return repositoryDetallePedido.save(detallePedido);
    }

    public void delete(Long id) {

        log.warn("Eliminando detalle pedido id={}", id);

        repositoryDetallePedido.deleteById(id);

        log.info("Detalle pedido eliminado id={}", id);
    }
}
