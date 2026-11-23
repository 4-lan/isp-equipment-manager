package com.alansilva.isp_equipment_manager.dtos;

public record UserUpdateDto(
        String name,
        String email,
        String password
) {
}
