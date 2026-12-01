package com.alansilva.isp_equipment_manager.repository;

import com.alansilva.isp_equipment_manager.entity.Equipment;
import com.alansilva.isp_equipment_manager.entity.enums.EquipmentStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EquipmentRepository extends JpaRepository<Equipment, Long> {

    Optional<Equipment> findBySerial(String serial);

    Page<Equipment> findByStatus(
            EquipmentStatus status,
            Pageable pageable
    );

    long countByStatus(EquipmentStatus status);
}
