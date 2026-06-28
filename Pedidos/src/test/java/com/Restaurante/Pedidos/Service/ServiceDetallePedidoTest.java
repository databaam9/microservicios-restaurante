package com.Restaurante.Pedidos.Service;
import com.Restaurante.Pedidos.model.DetallePedido;
import com.Restaurante.Pedidos.repository.RepositoryDetallePedido;
import com.Restaurante.Pedidos.service.ServiceDetallePedido;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
public class ServiceDetallePedidoTest {
    @Autowired
    private ServiceDetallePedido serviceDetallePedido;

    @MockitoBean
    private RepositoryDetallePedido repositoryDetallePedido;

    @Test
    public void testFindAll() {

        DetallePedido detalle = new DetallePedido(
                1L,
                1,
                2,
                5000.0
        );

        when(repositoryDetallePedido.findAll())
                .thenReturn(List.of(detalle));

        List<DetallePedido> detalles =
                serviceDetallePedido.findAll();

        assertNotNull(detalles);
        assertEquals(1, detalles.size());
    }

    @Test
    public void testFindById() {

        Long id = 1L;

        DetallePedido detalle = new DetallePedido(
                1L,
                1,
                2,
                5000.0
        );

        when(repositoryDetallePedido.findById(id))
                .thenReturn(Optional.of(detalle));

        DetallePedido found =
                serviceDetallePedido.findById(id);

        assertNotNull(found);
        assertEquals(id, found.getId());
    }

    @Test
    public void testSave() {

        DetallePedido detalle = new DetallePedido(
                1L,
                1,
                2,
                5000.0
        );

        when(repositoryDetallePedido.save(detalle))
                .thenReturn(detalle);

        DetallePedido saved =
                serviceDetallePedido.save(detalle);

        assertNotNull(saved);
        assertEquals(5000.0, saved.getSubtotal());
    }

    @Test
    public void testDeleteById() {

        Long id = 1L;

        doNothing().when(repositoryDetallePedido)
                .deleteById(id);

        serviceDetallePedido.delete(id);

        verify(repositoryDetallePedido, times(1))
                .deleteById(id);
    }
}
