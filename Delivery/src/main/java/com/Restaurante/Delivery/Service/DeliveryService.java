package com.Restaurante.Delivery.Service;

import com.Restaurante.Delivery.ClienteDTO.ClienteDTO;
import com.Restaurante.Delivery.Model.Delivery;
import com.Restaurante.Delivery.Repository.DeliveryRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.client.RestTemplate;

@Service
@Transactional
public class DeliveryService {


    private static final Logger log =
            LoggerFactory.getLogger(DeliveryService.class);

    @Autowired
    private DeliveryRepository deliveryRepository;

    public List<Delivery> findAll() {

        log.info("Consultando todos los repartidores");

        return deliveryRepository.findAll();
    }

    public Delivery findById(Integer deliveryId) {

        log.info("Buscando repartidor deliveryId={}", deliveryId);

        return deliveryRepository.findById(deliveryId)
                .orElseThrow(() -> {
                    log.error("Repartidor no encontrado deliveryId={}", deliveryId);
                    return new RuntimeException("Repartidor no encontrado");
                });
    }

    public Delivery save(Delivery delivery) {

        log.info("Registrando delivery para clienteId={}",
                delivery.getClienteid());

        RestTemplate restTemplate = new RestTemplate();

        try {

            ClienteDTO cliente = restTemplate.getForObject(
                    "http://localhost:8081/Cliente/" +
                            delivery.getClienteid(),
                    ClienteDTO.class
            );

            if (cliente != null) {

                log.info("Cliente encontrado: {} - {}",
                        cliente.getClienteId(),
                        cliente.getNombre());
            }

        } catch (Exception e) {

            log.error("Error consultando cliente {}",
                    delivery.getClienteid(), e);
        }

        Delivery deliveryGuardado = deliveryRepository.save(delivery);

        log.info("Delivery creado id={} para clienteId={}",
                deliveryGuardado.getDeliveryId(),
                deliveryGuardado.getClienteid());

        return deliveryGuardado;
    }

    public void delete(Integer deliveryId) {

        log.warn("Eliminando repartidor deliveryId={}", deliveryId);

        deliveryRepository.deleteById(deliveryId);

        log.info("Repartidor eliminado deliveryId={}", deliveryId);
    }
}