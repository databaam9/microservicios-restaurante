package com.Restaurante.Notificacion.Repository;

import com.Restaurante.Notificacion.Model.Notificacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface NotificacionRepository extends JpaRepository<Notificacion, Integer> {
    @Query("select n FROM Notificacion n where n.destinatario=:destinatario ")
    List<Notificacion> buscarPorDestinatario(@Param("destinatario")String destinatario);
    @Query(value = "SELECT * from notificacion where  = :notificacionId", nativeQuery = true)
    Notificacion buscarPorNotificacionId(@Param("notificacionId")Integer notificacionId);
}
