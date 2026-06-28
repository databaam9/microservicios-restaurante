package com.Restaurante.Notificacion.Service;

import com.Restaurante.Notificacion.Model.Notificacion;
import com.Restaurante.Notificacion.Repository.NotificacionRepository;
import com.Restaurante.Notificacion.Repository.NotificacionRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
public class NotificacionServiceTest {
    @Autowired
    private NotificacionService notificacionService;

    @MockitoBean
    private NotificacionRepository notificacionRepository;

    @Test
    public void testFindAll() {

        when(notificacionRepository.findAll()).thenReturn(
                List.of(
                        new Notificacion(
                                1,
                                1L,
                                "EMAIL",
                                "cliente@gmail.com",
                                "Pedido registrado correctamente",
                                new Date()
                        )
                )
        );

        List<Notificacion> notificaciones =
                notificacionService.findAll();

        assertNotNull(notificaciones);
        assertEquals(1, notificaciones.size());
    }

    @Test
    public void testFindById() {

        Integer id = 1;

        Notificacion notificacion = new Notificacion(
                1,
                1L,
                "EMAIL",
                "cliente@gmail.com",
                "Pedido registrado correctamente",
                new Date()
        );

        when(notificacionRepository.findById(id))
                .thenReturn(Optional.of(notificacion));

        Notificacion found =
                notificacionService.findById(id);

        assertNotNull(found);
        assertEquals(id, found.getNotificacionId());
        assertEquals("EMAIL", found.getTipo());
    }

    @Test
    public void testSave() {

        Notificacion notificacion = new Notificacion(
                1,
                1L,
                "EMAIL",
                "cliente@gmail.com",
                "Pedido registrado correctamente",
                new Date()
        );

        when(notificacionRepository.save(notificacion))
                .thenReturn(notificacion);

        Notificacion saved =
                notificacionService.save(notificacion);

        assertNotNull(saved);
        assertEquals("EMAIL", saved.getTipo());
        assertEquals(
                "cliente@gmail.com",
                saved.getDestinatario()
        );
    }

    @Test
    public void testDeleteById() {

        Integer id = 1;

        doNothing().when(notificacionRepository)
                .deleteById(id);

        notificacionService.delete(id);

        verify(notificacionRepository, times(1))
                .deleteById(id);
    }
}
