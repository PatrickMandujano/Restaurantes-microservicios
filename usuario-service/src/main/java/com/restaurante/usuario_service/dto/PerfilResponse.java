package com.restaurante.usuario_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PerfilResponse {
    private String nombreusuario;
    private String correo;
    private String direccion;
    private String imagenPerfilUrl;
    private String newJwtToken;
}
