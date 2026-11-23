package com.alansilva.isp_equipment_manager.config;

import lombok.Builder;

@Builder
public record JWTUserData(
        Long id,
        String name,
        String email
) {
}
