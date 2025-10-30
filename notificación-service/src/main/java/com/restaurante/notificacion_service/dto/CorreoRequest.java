package com.restaurante.notificacion_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class CorreoRequest {
	private String toCorreo;
    private String nombreusuario;
}
