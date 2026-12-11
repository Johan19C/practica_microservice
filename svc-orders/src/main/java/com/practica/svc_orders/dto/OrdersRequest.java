package com.practica.svc_orders.dto;

import jakarta.validation.constraints.NotBlank;

public class OrdersRequest {

    @NotBlank(message = "La descripcion es obligatoria")
    private String description;
    @NotBlank(message = "El usuarioID es obligatorio")
    private String userId;

}
