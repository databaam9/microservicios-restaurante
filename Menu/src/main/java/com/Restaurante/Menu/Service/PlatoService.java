package com.Restaurante.Menu.Service;

import com.Restaurante.Menu.Model.Plato;
import com.Restaurante.Menu.Repository.PlatoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
@Service
@Transactional
public class PlatoService {

    private static final Logger log =
            LoggerFactory.getLogger(PlatoService.class);

    @Autowired
    private PlatoRepository platoRepository;

    public List<Plato> findAll() {

        log.info("Consultando todos los platos");

        return platoRepository.findAll();
    }

    public Plato findById(Integer platoId) {

        log.info("Buscando plato platoId={}", platoId);

        return platoRepository.findById(platoId)
                .orElseThrow(() -> {
                    log.error("Plato no encontrado platoId={}", platoId);
                    return new RuntimeException("Plato no encontrado");
                });
    }

    public Plato save(Plato plato) {

        log.info("Registrando plato nombre={}",
                plato.getNombre());

        Plato platoGuardado = platoRepository.save(plato);

        log.info("Plato creado platoId={} nombre={}",
                platoGuardado.getPlatoId(),
                platoGuardado.getNombre());

        return platoGuardado;
    }

    public void delete(Integer platoId) {

        log.warn("Eliminando plato platoId={}", platoId);

        platoRepository.deleteById(platoId);

        log.info("Plato eliminado platoId={}", platoId);
    }
}

