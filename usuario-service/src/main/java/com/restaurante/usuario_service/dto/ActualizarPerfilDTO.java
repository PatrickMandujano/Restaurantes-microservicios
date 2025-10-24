package com.restaurante.usuario_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ActualizarPerfilDTO {
    @NotBlank(message = "Nombre de usuario es obligatorio")
    @Size(min = 3, max = 50, message = "Nombre de usuario debe tener entre 3 y 50 caracteres")
    private String nombreusuario;

    @NotBlank(message = "Correo es obligatorio")
    @Email(message = "Fomato inválido de correo")
    private String correo;

    @Size(max = 255, message = "La dirección no puede exceder los 255 caracteres.")
    private String direccion;
}