package com.Restaurante.Menu.Controller;

import jakarta.validation.Valid;
import com.Restaurante.Menu.Model.Plato;
import com.Restaurante.Menu.Service.PlatoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/platos")
public class PlatoController {

    @Autowired
    private PlatoService service;

    @GetMapping
    public ResponseEntity<List<Plato>> listar() {

        List<Plato> platos = service.findAll();

        if (platos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(platos);
    }

    @GetMapping("/{platoId}")
    public ResponseEntity<Plato> buscar(@PathVariable Integer platoId) {

        try {
            Plato plato = service.findById(platoId);
            return ResponseEntity.ok(plato);

        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Plato> guardar(@Valid @RequestBody Plato plato) {

        Plato platoNuevo = service.save(plato);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(platoNuevo);
    }

    @PutMapping("/{platoId}")
    public ResponseEntity<Plato> actualizar(
            @PathVariable Integer platoId,
            @Valid @RequestBody Plato plato) {

        try {

            Plato existente = service.findById(platoId);

            existente.setNombre(plato.getNombre());
            existente.setPrecio(plato.getPrecio());
            existente.setCategoria(plato.getCategoria());
            existente.setDisponible(plato.getDisponible());

            service.save(existente);

            return ResponseEntity.ok(existente);

        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{platoId}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer platoId) {

        try {

            service.findById(platoId);

            service.delete(platoId);

            return ResponseEntity.noContent().build();

        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

}
