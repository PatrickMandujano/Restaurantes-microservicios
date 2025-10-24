package com.restaurante.usuario_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegistroRequest {
    @NotBlank(message = "Nombre de usuario es obligatorio")
    @Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters")
    private String nombreusuario;

    @Email(message = "Correo no válido")
    private String correo;

    @Size(min = 6, message = "Contraseña debe tener al menos 6 caracteres")
    private String password;
}
