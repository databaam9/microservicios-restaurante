package com.Restaurante.Pedidos.model;
import jakarta.validation.constraints.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "pedido")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pedidos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Positive(message = "El id del cliente debe ser mayor que 0")
    @Column(nullable = false)
    private Long clienteid;


    private LocalDate fecha;

    @Column(nullable = false)
    @NotBlank(message = "El estado es obligatorio")
    private String estado;

    @Column(nullable = false)
    @Positive(message = "El total debe ser mayor a 0")
    private double total;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "pedido_id")
    private List<DetallePedido> detalles;
}
