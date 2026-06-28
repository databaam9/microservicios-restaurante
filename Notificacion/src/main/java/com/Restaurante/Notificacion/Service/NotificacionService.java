package com.Restaurante.Notificacion.Service;

import com.Restaurante.Notificacion.Model.Notificacion;
import com.Restaurante.Notificacion.Repository.NotificacionRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
@Service
@Transactional
public class NotificacionService {
    private static final Logger log =
            LoggerFactory.getLogger(NotificacionService.class);

    @Autowired
    private NotificacionRepository notificacionRepository;

    public List<Notificacion> findAll() {

        log.info("Consultando todas las notificaciones");

        return notificacionRepository.findAll();
    }

    public Notificacion findById(Integer notificacionId) {

        log.info("Buscando notificacionId={}", notificacionId);

        return notificacionRepository.findById(notificacionId)
                .orElseThrow(() -> {
                    log.error("Notificación no encontrada notificacionId={}",
                            notificacionId);

                    return new RuntimeException(
                            "Notificación no encontrada");
                });
    }

    public Notificacion save(Notificacion notificacion) {

        log.info("Enviando notificación a {}",
                notificacion.getDestinatario());

        Notificacion notificacionGuardada =
                notificacionRepository.save(notificacion);

        log.info("Notificación creada notificacionId={}",
                notificacionGuardada.getNotificacionId());

        return notificacionGuardada;
    }

    public void delete(Integer notificacionId) {

        log.warn("Eliminando notificación notificacionId={}",
                notificacionId);

        notificacionRepository.deleteById(notificacionId);

        log.info("Notificación eliminada notificacionId={}",
                notificacionId);
    }
}
