package com.Restaurante.Pedidos.dto;

import lombok.Data;

import java.util.Date;

@Data
public class NotificacionDTO {
    private Long clienteId;
    private String tipo;
    private String destinatario;
    private String mensaje;
    private Date fecha;
}
