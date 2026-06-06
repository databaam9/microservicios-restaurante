package com.Restaurante.Pedidos.service;

import com.Restaurante.Pedidos.dto.ClienteDTO;
import com.Restaurante.Pedidos.dto.NotificacionDTO;
import org.springframework.web.client.RestTemplate;
import com.Restaurante.Pedidos.model.Pedidos;
import com.Restaurante.Pedidos.repository.RepositoryPedido;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
@Service
@Transactional
public class ServicePedido {

    private static final Logger log =
            LoggerFactory.getLogger(ServicePedido.class);

    @Autowired
    private RepositoryPedido repositoryPedido;

    public List<Pedidos> findAll() {

        log.info("Consultando todos los pedidos");

        return repositoryPedido.findAll();
    }

    public Pedidos findById(Long pedidoId) {

        log.info("Buscando pedido id={}", pedidoId);

        return repositoryPedido.findById(pedidoId)
                .orElseThrow(() -> {
                    log.error("Pedido no encontrado id={}", pedidoId);
                    return new RuntimeException("Pedido no encontrado");
                });
    }

    public Pedidos save(Pedidos pedido) {

        if (pedido.getFecha() == null) {
            pedido.setFecha(LocalDate.now());
        }

        Pedidos pedidoGuardado = repositoryPedido.save(pedido);

        try {

            RestTemplate restTemplate = new RestTemplate();

            log.info("Buscando cliente id={}",
                    pedidoGuardado.getClienteid());

            ClienteDTO cliente = restTemplate.getForObject(
                    "http://localhost:8081/cliente/" +
                            pedidoGuardado.getClienteid(),
                    ClienteDTO.class
            );

            log.info("Cliente encontrado: {}", cliente);

            NotificacionDTO notificacion = new NotificacionDTO();

            // IMPORTANTE
            notificacion.setClienteId(
                    pedidoGuardado.getClienteid()
            );

            notificacion.setTipo("EMAIL");

            if (cliente != null) {
                notificacion.setDestinatario(
                        cliente.getEmail()
                );
            }

            notificacion.setMensaje(
                    "Pedido registrado correctamente. ID: "
                            + pedidoGuardado.getId()
            );

            notificacion.setFecha(new Date());

            log.info(
                    "Enviando notificación a {}",
                    notificacion.getDestinatario()
            );

            restTemplate.postForObject(
                    "http://localhost:8085/Notificacion",
                    notificacion,
                    Object.class
            );

            log.info(
                    "Notificación enviada para pedido id={}",
                    pedidoGuardado.getId()
            );

        } catch (Exception e) {

            log.error(
                    "Error enviando notificación",
                    e
            );
        }

        return pedidoGuardado;
    }

    public void delete(Long pedidoId) {

        log.warn("Eliminando pedido id={}", pedidoId);

        repositoryPedido.deleteById(pedidoId);

        log.info("Pedido eliminado id={}", pedidoId);
    }
}
