package com.Restaurante.Delivery.ClienteDTO;

import lombok.Data;

@Data
public class ClienteDTO {

    private Long clienteId;
    private String nombre;
    private String email;
    private String telefono;
    private String direccion;
}