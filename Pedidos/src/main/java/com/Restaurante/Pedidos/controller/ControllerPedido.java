package com.Restaurante.Pedidos.controller;

import com.Restaurante.Pedidos.model.Pedidos;
import com.Restaurante.Pedidos.service.ServicePedido;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/v1/Pedidos")
public class ControllerPedido {

    @Autowired
    private ServicePedido servicePedido;

    @GetMapping
    public ResponseEntity<List<Pedidos>> listar() {
        List<Pedidos> pedidos = servicePedido.findAll();
        if (pedidos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(pedidos);
    }

    @PostMapping
    public ResponseEntity<Pedidos> guardar(@Valid @RequestBody Pedidos pedidos) {
        Pedidos PedidoNuevo = servicePedido.save(pedidos);
        return ResponseEntity.status(HttpStatus.CREATED).body(PedidoNuevo);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedidos> buscar(@PathVariable long id) {
        try {
            Pedidos pedidos = servicePedido.findById(id);
            return ResponseEntity.ok(pedidos);
        }catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public  ResponseEntity<Pedidos> actualizar(@PathVariable long id,@Valid @RequestBody Pedidos pedidos) {
        try {
            Pedidos ped= servicePedido.findById(id);
            ped.setId(id);
            ped.setClienteid(pedidos.getClienteid());
            ped.setFecha(pedidos.getFecha());
            ped.setEstado(pedidos.getEstado());
            ped.setTotal(pedidos.getTotal());


            servicePedido.save(ped);
            return ResponseEntity.ok(pedidos);
        }catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable long id) {
        try {
            servicePedido.delete(id);
            return ResponseEntity.noContent().build();
        }catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}
