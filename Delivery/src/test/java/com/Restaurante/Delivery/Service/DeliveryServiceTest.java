package com.Restaurante.Delivery.Service;
import static org.junit.jupiter.api.Assertions.*;
import com.Restaurante.Delivery.Model.Delivery;
import com.Restaurante.Delivery.Repository.DeliveryRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

@SpringBootTest
public class DeliveryServiceTest {

    @Autowired
    private DeliveryService deliveryService;

    @MockitoBean
    private DeliveryRepository deliveryRepository;

    @Test
    public void testFindAll() {

        when(deliveryRepository.findAll()).thenReturn(
                List.of(
                        new Delivery(
                                1,
                                1L,
                                "Juan",
                                "Perez",
                                "987654321",
                                "Moto",
                                true
                        )
                )
        );

        List<Delivery> deliveries = deliveryService.findAll();

        assertNotNull(deliveries);
        assertEquals(1, deliveries.size());
    }

    @Test
    public void testFindById() {

        Integer id = 1;

        Delivery delivery = new Delivery(
                1,
                1L,
                "Juan",
                "Perez",
                "987654321",
                "Moto",
                true
        );

        when(deliveryRepository.findById(id))
                .thenReturn(Optional.of(delivery));

        Delivery found = deliveryService.findById(id);

        assertNotNull(found);
        assertEquals(id, found.getDeliveryId());
        assertEquals("Juan", found.getNombre());
    }

    @Test
    public void testSave() {

        Delivery delivery = new Delivery(
                1,
                1L,
                "Juan",
                "Perez",
                "987654321",
                "Moto",
                true
        );

        when(deliveryRepository.save(delivery))
                .thenReturn(delivery);

        Delivery saved = deliveryService.save(delivery);

        assertNotNull(saved);
        assertEquals("Juan", saved.getNombre());
        assertEquals("Moto", saved.getVehiculo());
    }

    @Test
    public void testDeleteById() {

        Integer id = 1;

        doNothing().when(deliveryRepository).deleteById(id);

        deliveryService.delete(id);

        verify(deliveryRepository, times(1))
                .deleteById(id);
    }
}
