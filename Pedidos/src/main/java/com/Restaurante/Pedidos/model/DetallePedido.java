package com.Restaurante.Pedidos.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "detalle_pedido")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DetallePedido {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @Positive(message = "El platoId debe ser mayor que 0")
    @Column(nullable = false)
    private Integer platoId;

    @Positive(message = "La cantidad debe ser mayor que 0")
    @Column(nullable = false)
    private Integer cantidad;

    @Positive(message = "El subtotal debe ser mayor que 0")
    @Column(nullable = false)
    private Double subtotal;
}
