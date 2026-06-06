package com.Restaurante.Pago.controller;
import com.Restaurante.Pago.model.Pago;
import com.Restaurante.Pago.service.ServicePago;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pagos")
public class ControllerPago {
    @Autowired
    private ServicePago servicePago;

    @GetMapping
    public ResponseEntity<List<Pago>> listar() {
        List<Pago> pagos = servicePago.findAll();

        if (pagos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(pagos);
    }

    @PostMapping
    public ResponseEntity<Pago> guardar(@Valid @RequestBody Pago pago) {
        Pago pagoNuevo = servicePago.save(pago);
        return ResponseEntity.status(HttpStatus.CREATED).body(pagoNuevo);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pago> buscar(@PathVariable long id) {
        try {
            Pago pago = servicePago.findById(id);
            return ResponseEntity.ok(pago);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pago> actualizar(@PathVariable long id,
                                           @Valid @RequestBody Pago pago) {
        try {

            Pago pag = servicePago.findById(id);

            pag.setPedidoId(pago.getPedidoId());
            pag.setMetodoPago(pago.getMetodoPago());
            pag.setEstadoPago(pago.getEstadoPago());
            pag.setMonto(pago.getMonto());
            pag.setFechaPago(pago.getFechaPago());

            servicePago.save(pag);

            return ResponseEntity.ok(pag);

        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable long id) {
        try {
            servicePago.delete(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}
