package com.restaurante.usuario_service.dto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class ValidTokenResponse {
    private boolean valid;
}
