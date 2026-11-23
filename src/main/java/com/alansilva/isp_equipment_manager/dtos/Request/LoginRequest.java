package com.alansilva.isp_equipment_manager.dtos.Request;

public record LoginRequest(
        String email,
        String password
) {
}
