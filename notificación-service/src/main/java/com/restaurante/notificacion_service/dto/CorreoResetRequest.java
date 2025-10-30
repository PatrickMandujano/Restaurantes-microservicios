package com.restaurante.notificacion_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class CorreoResetRequest {
	private String toCorreo;
    private String templateId;
    private Map<String, String> templateData;
}
