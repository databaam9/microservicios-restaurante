package com.Restaurante.Cliente.Service;

import com.Restaurante.Cliente.Model.Cliente;
import com.Restaurante.Cliente.Repository.ClienteRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.times;
@SpringBootTest
public class ClienteServiceTest {
    @Autowired
    private ClienteService clienteService;

    @MockitoBean
    private ClienteRepository clienteRepository;

    @Test
    public void testFindAll() {

        when(clienteRepository.findAll())
                .thenReturn(List.of(
                        new Cliente(
                                1,
                                "Juan Perez",
                                "987654321",
                                "juan@gmail.com",
                                "Av. Principal 123"
                        )
                ));

        List<Cliente> clientes = clienteService.findAll();

        assertNotNull(clientes);
        assertEquals(1, clientes.size());
    }

    @Test
    public void testFindById() {

        Integer id = 1;

        Cliente cliente = new Cliente(
                1,
                "Juan Perez",
                "987654321",
                "juan@gmail.com",
                "Av. Principal 123"
        );

        when(clienteRepository.findById(id))
                .thenReturn(Optional.of(cliente));

        Cliente found = clienteService.findById(id);

        assertNotNull(found);
        assertEquals(id, found.getClienteId());
        assertEquals("Juan Perez", found.getNombre());
    }

    @Test
    public void testSave() {

        Cliente cliente = new Cliente(
                1,
                "Juan Perez",
                "987654321",
                "juan@gmail.com",
                "Av. Principal 123"
        );

        when(clienteRepository.save(cliente))
                .thenReturn(cliente);

        Cliente saved = clienteService.save(cliente);

        assertNotNull(saved);
        assertEquals("Juan Perez", saved.getNombre());
        assertEquals("juan@gmail.com", saved.getEmail());
    }

    @Test
    public void testDeleteById() {

        Integer id = 1;

        doNothing().when(clienteRepository).deleteById(id);

        clienteService.delete(id);

        verify(clienteRepository, times(1))
                .deleteById(id);
    }


}
