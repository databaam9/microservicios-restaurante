package com.Restaurante.Pedidos.Service;
import com.Restaurante.Pedidos.model.DetallePedido;
import com.Restaurante.Pedidos.model.Pedidos;
import com.Restaurante.Pedidos.repository.RepositoryPedido;
import com.Restaurante.Pedidos.service.ServicePedido;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
public class ServicePedidoTest {
    @Autowired
    private ServicePedido servicePedido;

    @MockitoBean
    private RepositoryPedido repositoryPedido;

    @Test
    public void testFindAll() {

        DetallePedido detalle = new DetallePedido(
                1L,
                1,
                2,
                5000.0
        );

        Pedidos pedido = new Pedidos(
                1L,
                1L,
                LocalDate.now(),
                "PENDIENTE",
                5000.0,
                List.of(detalle)
        );

        when(repositoryPedido.findAll())
                .thenReturn(List.of(pedido));

        List<Pedidos> pedidos = servicePedido.findAll();

        assertNotNull(pedidos);
        assertEquals(1, pedidos.size());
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

        Pedidos pedido = new Pedidos(
                1L,
                1L,
                LocalDate.now(),
                "PENDIENTE",
                5000.0,
                List.of(detalle)
        );

        when(repositoryPedido.findById(id))
                .thenReturn(Optional.of(pedido));

        Pedidos found = servicePedido.findById(id);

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

        Pedidos pedido = new Pedidos(
                1L,
                1L,
                LocalDate.now(),
                "PENDIENTE",
                5000.0,
                List.of(detalle)
        );

        when(repositoryPedido.save(pedido))
                .thenReturn(pedido);

        Pedidos saved = servicePedido.save(pedido);

        assertNotNull(saved);
        assertEquals("PENDIENTE", saved.getEstado());
    }

    @Test
    public void testDeleteById() {

        Long id = 1L;

        doNothing().when(repositoryPedido)
                .deleteById(id);

        servicePedido.delete(id);

        verify(repositoryPedido, times(1))
                .deleteById(id);
    }
}
