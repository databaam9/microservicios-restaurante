package com.Restaurante.Menu.service;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;


import com.Restaurante.Menu.Model.Plato;
import com.Restaurante.Menu.Repository.PlatoRepository;
import com.Restaurante.Menu.Service.PlatoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;




import java.util.List;
import java.util.Optional;

@SpringBootTest
public class PlatoServiceTest {
    // Inyecta el servicio de Carrera para ser probado.
    @Autowired
    private PlatoService platoService;

    // Crea un mock del repositorio de Carrera para simular su comportamiento.
    @MockitoBean
    private PlatoRepository platoRepository;

    @Test
    public void testFindAll() {
        // Define el comportamiento del mock: cuando se llame a findAll(), devuelve una lista con una Carrera.
        when(platoRepository.findAll()).thenReturn(List.of(new Plato( 1,"completo",1999.0,"pan",true)));

        // Llama al método findAll() del servicio.
        List<Plato> plato = platoService.findAll();

        // Verifica que la lista devuelta no sea nula y contenga exactamente una Carrera.
        assertNotNull(plato);
        assertEquals(1, plato.size());
    }

    @Test
    public void testFindById() {

        Integer id = 1;

        Plato plato = new Plato(
                1,
                "Completo Italiano",
                1999.0,
                "Sandwich",
                true
        );

        when(platoRepository.findById(id))
                .thenReturn(Optional.of(plato));

        Plato found = platoService.findById(id);

        assertNotNull(found);
        assertEquals(id, found.getPlatoId());
    }

    @Test
    public void testSave() {

        Plato plato = new Plato(
                1,
                "Completo Italiano",
                1999.0,
                "Sandwich",
                true
        );

        when(platoRepository.save(plato))
                .thenReturn(plato);

        Plato saved = platoService.save(plato);

        assertNotNull(saved);
        assertEquals("Completo Italiano", saved.getNombre());
    }
    @Test
    public void testDeleteById() {

        Integer id = 1;

        doNothing().when(platoRepository).deleteById(id);

        platoService.delete(id);

        verify(platoRepository, times(1)).deleteById(id);
    }
}
