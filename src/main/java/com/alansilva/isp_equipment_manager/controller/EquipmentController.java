package com.alansilva.isp_equipment_manager.controller;

import com.alansilva.isp_equipment_manager.dtos.Response.SuccessResponseDTO;
import com.alansilva.isp_equipment_manager.entity.enums.EquipmentStatus;
import com.alansilva.isp_equipment_manager.service.EquipmentService;
import com.alansilva.isp_equipment_manager.dtos.Request.EquipmentRequestDTO;
import com.alansilva.isp_equipment_manager.dtos.Response.EquipmentResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/isp-equipment-manager/equipments")
@RequiredArgsConstructor
@Tag(
        name = "Equipments",
        description = "Endpoints for equipment management"
)
@SecurityRequirement(name = "bearerAuth")
public class EquipmentController {

    private final EquipmentService equipmentService;

    @Operation(
            summary = "Create equipment",
            description = "Creates a new equipment"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Equipment created successfully"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Validation error"
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Serial already registered"
            )
    })
    @PostMapping
    public ResponseEntity<SuccessResponseDTO> createEquipment(
            @RequestBody @Valid
            EquipmentRequestDTO dto
    ) {
        equipmentService.createEquipment(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        new SuccessResponseDTO(
                                "Equipment created successfully!"
                        )
                );
    }

    @Operation(
            summary = "List equipments",
            description = "Returns paginated equipments"
    )
    @GetMapping
    public ResponseEntity<Page<EquipmentResponseDTO>> getAllEquipments(

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "10")
            int size,

            @RequestParam(required = false)
            EquipmentStatus status

    ) {

        return ResponseEntity.ok(
                equipmentService.getAllEquipments(
                        page,
                        size,
                        status
                )
        );
    }

    @Operation(
            summary = "Find equipment by ID"
    )
    @GetMapping("/{id}")
    public ResponseEntity<EquipmentResponseDTO> getEquipmentById(

            @PathVariable Long id
    ) {
        return ResponseEntity.ok(
                equipmentService.getEquipmentById(id)
        );
    }

    @Operation(
            summary = "Find equipment by serial"
    )
    @GetMapping("/serial/{serial}")
    public ResponseEntity<EquipmentResponseDTO> getEquipmentBySerial(

            @PathVariable String serial
    ) {
        return ResponseEntity.ok(
                equipmentService.getEquipmentBySerial(serial)
        );
    }

    @Operation(
            summary = "Update equipment"
    )
    @PutMapping("/{id}")
    public ResponseEntity<EquipmentResponseDTO> updateEquipment(
            @PathVariable Long id,
            @RequestBody @Valid
            EquipmentRequestDTO dto
    ) {
        return ResponseEntity.ok(
                equipmentService.updateEquipment(id, dto)
        );
    }

    @Operation(
            summary = "Delete equipment"
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEquipment(
            @PathVariable Long id
    ) {
        equipmentService.deleteEquipment(id);

        return ResponseEntity
                .noContent()
                .build();
    }

}
