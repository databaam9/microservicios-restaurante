package com.Restaurante.Pago.model;

import com.Restaurante.Pago.enums.EstadoPago;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "pagos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Positive(message = "El id del pedido debe ser mayor que 0")
    @Column(nullable = false)
    private long pedidoId;

    @NotBlank(message = "El metodo es obligatorio")
    @Column(nullable = false)
    private String metodoPago;



    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoPago estadoPago;

    @Column(nullable = false)
    @Positive(message = "El total debe ser mayor a 0")
    private double monto;


    private LocalDate fechaPago;
}
