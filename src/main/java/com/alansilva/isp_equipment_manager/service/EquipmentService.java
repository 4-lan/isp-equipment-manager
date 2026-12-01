package com.alansilva.isp_equipment_manager.service;

import com.alansilva.isp_equipment_manager.entity.enums.EquipmentStatus;
import com.alansilva.isp_equipment_manager.exceptions.DuplicateSerialException;
import com.alansilva.isp_equipment_manager.repository.EquipmentRepository;
import com.alansilva.isp_equipment_manager.dtos.Request.EquipmentRequestDTO;
import com.alansilva.isp_equipment_manager.dtos.Response.EquipmentResponseDTO;
import com.alansilva.isp_equipment_manager.entity.Equipment;
import com.alansilva.isp_equipment_manager.exceptions.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class EquipmentService {

    private final EquipmentRepository equipmentRepository;

    public EquipmentResponseDTO createEquipment(
            EquipmentRequestDTO dto
    ) {

        if (equipmentRepository.findBySerial(dto.serial()).isPresent()) {

            throw new DuplicateSerialException(
                    "Serial already registered!"
            );
        }

        Equipment equipment = Equipment.builder()
                .brand(dto.brand())
                .model(dto.model())
                .serial(dto.serial())
                .status(dto.status())
                .build();

        Equipment savedEquipment =
                equipmentRepository.save(equipment);

        return EquipmentResponseDTO.fromEntity(
                savedEquipment
        );
    }

    public Page<EquipmentResponseDTO> getAllEquipments(
            int page,
            int size,
            EquipmentStatus status
    ) {

        Pageable pageable =
                PageRequest.of(page, size);

        Page<Equipment> equipments;

        if (status != null) {

            equipments =
                    equipmentRepository.findByStatus(
                            status,
                            pageable
                    );
        } else {
            equipments =
                    equipmentRepository.findAll(
                            pageable
                    );
        }

        return equipments.map(
                EquipmentResponseDTO::fromEntity
        );
    }

    public EquipmentResponseDTO getEquipmentById(
            Long id
    ) {
        Equipment equipment =
                equipmentRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Equipment not found!"
                                )
                        );

        return EquipmentResponseDTO.fromEntity(equipment);
    }

    public EquipmentResponseDTO getEquipmentBySerial(
            String serial
    ) {
        Equipment equipment =
                equipmentRepository.findBySerial(serial)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Equipment not found!"
                                )
                        );

        return EquipmentResponseDTO.fromEntity(equipment);
    }

    public Map<String, Long> getEquipmentCountByStatus(){
        Map<String, Long> counts = new LinkedHashMap<>();
        for(EquipmentStatus status : EquipmentStatus.values()){
            counts.put(status.name(), equipmentRepository.countByStatus(status));
        }
        return counts;
    }

    public EquipmentResponseDTO updateEquipment(
            Long id,
            EquipmentRequestDTO dto
    ) {

        Equipment equipment =
                equipmentRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Equipment not found!"
                                )
                        );

        equipmentRepository.findBySerial(dto.serial())
                .ifPresent(existingEquipment -> {

                    if (!existingEquipment.getId().equals(id)) {

                        throw new DuplicateSerialException(
                                "Serial already registered!"
                        );
                    }
                });

        equipment.setBrand(dto.brand());
        equipment.setModel(dto.model());
        equipment.setSerial(dto.serial());
        equipment.setStatus(dto.status());

        Equipment updatedEquipment =
                equipmentRepository.save(equipment);

        return EquipmentResponseDTO.fromEntity(updatedEquipment);
    }

    public void deleteEquipment(
            Long id
    ) {
        Equipment equipment =
                equipmentRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Equipment not found!"
                                )
                        );

        equipmentRepository.delete(equipment);
    }
}
