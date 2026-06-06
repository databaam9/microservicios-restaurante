package com.Restaurante.Pago.service;

import com.Restaurante.Pago.model.Pago;
import com.Restaurante.Pago.repository.RepositoryPago;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
@Service
@Transactional
public class ServicePago {
    private static final Logger log =
            LoggerFactory.getLogger(ServicePago.class);

    @Autowired
    private RepositoryPago repositoryPago;

    public List<Pago> findAll() {

        log.info("Consultando todos los pagos");

        return repositoryPago.findAll();
    }

    public Pago findById(long id) {

        log.info("Buscando pago con id={}", id);

        return repositoryPago.findById(id)
                .orElseThrow(() -> {
                    log.error("Pago no encontrado id={}", id);
                    return new RuntimeException("Pago no encontrado");
                });
    }

    public Pago save(Pago pago) {

        log.info("Registrando pago para pedidoId={}",
                pago.getPedidoId());

        Pago pagoGuardado = repositoryPago.save(pago);

        log.info("Pago creado id={} pedidoId={} estado={}",
                pagoGuardado.getId(),
                pagoGuardado.getPedidoId(),
                pagoGuardado.getEstadoPago());

        return pagoGuardado;
    }

    public void delete(long id) {

        log.warn("Eliminando pago id={}", id);

        repositoryPago.deleteById(id);

        log.info("Pago eliminado id={}", id);
    }

}
