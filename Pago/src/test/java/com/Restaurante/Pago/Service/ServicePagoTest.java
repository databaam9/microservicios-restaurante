package com.Restaurante.Pago.Service;
import com.Restaurante.Pago.enums.EstadoPago;
import com.Restaurante.Pago.model.Pago;
import com.Restaurante.Pago.model.Pago;
import com.Restaurante.Pago.repository.RepositoryPago;
import com.Restaurante.Pago.service.ServicePago;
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
public class ServicePagoTest {
    @Autowired
    private ServicePago servicePago;

    @MockitoBean
    private RepositoryPago repositoryPago;

    @Test
    public void testFindAll() {

        when(repositoryPago.findAll()).thenReturn(
                List.of(
                        new Pago(
                                1L,
                                100L,
                                "TARJETA",
                                EstadoPago.PAGADO,
                                15000.0,
                                LocalDate.now()
                        )
                )
        );

        List<Pago> pagos = servicePago.findAll();

        assertNotNull(pagos);
        assertEquals(1, pagos.size());
    }

    @Test
    public void testFindById() {

        Long id = 1L;

        Pago pago = new Pago(
                1L,
                100L,
                "TARJETA",
                EstadoPago.PAGADO,
                15000.0,
                LocalDate.now()
        );

        when(repositoryPago.findById(id))
                .thenReturn(Optional.of(pago));

        Pago found = servicePago.findById(id);

        assertNotNull(found);
        assertEquals(id, found.getId());
        assertEquals("TARJETA", found.getMetodoPago());
    }

    @Test
    public void testSave() {

        Pago pago = new Pago(
                1L,
                100L,
                "TARJETA",
                EstadoPago.PAGADO,
                15000.0,
                LocalDate.now()
        );

        when(repositoryPago.save(pago))
                .thenReturn(pago);

        Pago saved = servicePago.save(pago);

        assertNotNull(saved);
        assertEquals(15000.0, saved.getMonto());
        assertEquals(EstadoPago.PAGADO, saved.getEstadoPago());
    }

    @Test
    public void testDeleteById() {

        Long id = 1L;

        doNothing().when(repositoryPago)
                .deleteById(id);

        servicePago.delete(id);

        verify(repositoryPago, times(1))
                .deleteById(id);
    }
}
