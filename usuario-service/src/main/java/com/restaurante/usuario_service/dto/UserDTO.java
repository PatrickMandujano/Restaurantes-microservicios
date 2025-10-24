package com.restaurante.usuario_service.dto;

import lombok.Builder;
import lombok.Data;

import java.util.Set;

@Data
@Builder
public class UserDTO {
    private Integer usuarioId;
    private String nombreusuario;
    private String email;
    private String contraseña;
    private String dieccion;
    private String nombrefotoperfil;
    private Set<String> roles;
    private boolean isActive;
}
