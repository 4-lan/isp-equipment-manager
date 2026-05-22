package com.alansilva.isp_equipment_manager.dtos.Response;

import com.alansilva.isp_equipment_manager.entity.Equipment;
import com.alansilva.isp_equipment_manager.entity.enums.EquipmentModel;
import com.alansilva.isp_equipment_manager.entity.enums.EquipmentStatus;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record EquipmentResponseDTO(

        Long id,
        String brand,
        EquipmentModel model,
        String serial,
        EquipmentStatus status,
        LocalDateTime createdAt

) {
    public static EquipmentResponseDTO fromEntity(
            Equipment equipment
    ) {
        return EquipmentResponseDTO.builder()
                .id(equipment.getId())
                .brand(equipment.getBrand())
                .model(equipment.getModel())
                .serial(equipment.getSerial())
                .status(equipment.getStatus())
                .createdAt(equipment.getCreatedAt())
                .build();
    }
}
