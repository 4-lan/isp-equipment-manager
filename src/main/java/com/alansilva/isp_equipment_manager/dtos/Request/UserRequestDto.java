package com.alansilva.isp_equipment_manager.dtos.Request;

public record UserRequestDto(
        String name,
        String email,
        String password
) {
}
