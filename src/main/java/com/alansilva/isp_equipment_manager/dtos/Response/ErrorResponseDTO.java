package com.alansilva.isp_equipment_manager.dtos.Response;

import java.time.LocalDateTime;

public record ErrorResponseDTO(

        int status,
        String error,
        String message,
        LocalDateTime timestamp
) {
}
