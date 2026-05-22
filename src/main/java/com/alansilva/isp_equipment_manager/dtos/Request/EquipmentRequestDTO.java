package com.alansilva.isp_equipment_manager.dtos.Request;

import com.alansilva.isp_equipment_manager.entity.enums.EquipmentModel;
import com.alansilva.isp_equipment_manager.entity.enums.EquipmentStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import io.swagger.v3.oas.annotations.media.Schema;

public record EquipmentRequestDTO(

        @Schema(
                description = "Equipment brand",
                example = "Huawei"
        )
        @NotBlank(message = "Brand is required")
        String brand,

        @Schema(
                description = "Equipment model",
                example = "ONU"
        )
        @NotNull(message = "Model is required")
        EquipmentModel model,

        @Schema(
                description = "Equipment serial",
                example = "ABC123456"
        )
        @NotBlank(message = "Serial is required")
        String serial,

        @Schema(
                description = "Equipment status",
                example = "IN_STOCK"
        )
        @NotNull(message = "Status is required")
        EquipmentStatus status
) {
}
