package com.Restaurante.Delivery.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.Restaurante.Delivery.Model.Delivery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface DeliveryRepository extends JpaRepository<Delivery, Integer>{

    @Query("select d FROM Delivery d where d.apellido=:apellido ")
    List<Delivery> buscarPorApellido(@Param("apellido")String apellido);
    @Query(value = "SELECT * from delivery where  = :deliveryId", nativeQuery = true)
    Delivery buscarPorId(@Param("deliveryId")Integer deliveryId);
}
