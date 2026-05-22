package com.alansilva.isp_equipment_manager.entity;

import com.alansilva.isp_equipment_manager.entity.enums.EquipmentModel;
import com.alansilva.isp_equipment_manager.entity.enums.EquipmentStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "equipments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Equipment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String brand;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private EquipmentModel model;

    @Column(nullable = false, unique = true)
    private String serial;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private EquipmentStatus status;

    @Column
    @CreationTimestamp
    private LocalDateTime createdAt;
}
