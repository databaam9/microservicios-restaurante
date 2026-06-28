package com.Restaurante.Notificacion.Controller;

import com.Restaurante.Notificacion.Model.Notificacion;
import com.Restaurante.Notificacion.Service.NotificacionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Notificacion")
public class NotificacionController {
    @Autowired
    private NotificacionService notificacionService;

    @GetMapping
    public ResponseEntity<List<Notificacion>> listar() {
        List<Notificacion> notificacion = notificacionService.findAll();
        if (notificacion.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(notificacion);
    }

    @PostMapping
    public ResponseEntity<Notificacion> guardar(@Valid @RequestBody Notificacion notificacion) {
        Notificacion notificacionNueva = notificacionService.save(notificacion);
        return ResponseEntity.status(HttpStatus.CREATED).body(notificacionNueva);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Notificacion> buscar(@PathVariable Integer notificacionId) {
        try {
            Notificacion notificacion = notificacionService.findById(notificacionId);
            return ResponseEntity.ok(notificacion);
        }catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public  ResponseEntity<Notificacion> actualizar(@PathVariable Integer notificacionId, @Valid @RequestBody Notificacion notificacion) {
        try {
            Notificacion not= notificacionService.findById(notificacionId);
            not.setNotificacionId(notificacionId);
            not.setDestinatario(notificacion.getDestinatario());
            not.setTipo(notificacion.getTipo());
            not.setMensaje(notificacion.getMensaje());
            not.setFecha(notificacion.getFecha());

            notificacionService.save(not);
            return ResponseEntity.ok(notificacion);
        }catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Integer notificacionId) {
        try {
            notificacionService.delete(notificacionId);
            return ResponseEntity.noContent().build();
        }catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}
