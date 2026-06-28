package com.Restaurante.Delivery.Controller;

import com.Restaurante.Delivery.Model.Delivery;
import com.Restaurante.Delivery.Service.DeliveryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/delivery")
public class DeliveryController {
    @Autowired
    private DeliveryService deliveryService;

    @GetMapping
    public ResponseEntity<List<Delivery>> listar() {
        List<Delivery> delivery = deliveryService.findAll();
        if (delivery.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(delivery);
    }

    @PostMapping
    public ResponseEntity<Delivery> guardar(@Valid @RequestBody Delivery delivery) {
        Delivery deliveryNuevo = deliveryService.save(delivery);
        return ResponseEntity.status(HttpStatus.CREATED).body(deliveryNuevo);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Delivery> buscar(@PathVariable Integer id) {
        try {
            Delivery delivery = deliveryService.findById(id);
            return ResponseEntity.ok(delivery);
        }catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public  ResponseEntity<Delivery> actualizar(@PathVariable Integer id,@Valid @RequestBody Delivery delivery) {
        try {
            Delivery del= deliveryService.findById(id);
            del.setDeliveryId(id);
            del.setClienteid(delivery.getClienteid());
            del.setNombre(delivery.getNombre());
            del.setApellido(delivery.getApellido());
            del.setTelefono(delivery.getTelefono());
            del.setVehiculo(delivery.getVehiculo());
            del.setDisponible(delivery.getDisponible());

            deliveryService.save(del);
            return ResponseEntity.ok(delivery);
        }catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id) {
        try {
            deliveryService.delete(id);
            return ResponseEntity.noContent().build();
        }catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}
