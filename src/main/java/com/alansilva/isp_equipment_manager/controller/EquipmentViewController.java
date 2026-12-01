package com.alansilva.isp_equipment_manager.controller;

import com.alansilva.isp_equipment_manager.dtos.Request.EquipmentRequestDTO;
import com.alansilva.isp_equipment_manager.dtos.Response.EquipmentResponseDTO;
import com.alansilva.isp_equipment_manager.entity.enums.EquipmentModel;
import com.alansilva.isp_equipment_manager.entity.enums.EquipmentStatus;
import com.alansilva.isp_equipment_manager.service.EquipmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Map;

@Controller
@RequestMapping("/web/equipments")
@RequiredArgsConstructor
public class EquipmentViewController {

    private final EquipmentService equipmentService;

    @GetMapping
    public String listEquipments(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) EquipmentStatus status,
            Model model
    ) {
        Page<EquipmentResponseDTO> equipmentsPage = equipmentService.getAllEquipments(page, size, status);
        Map<String, Long> statusCounts = equipmentService.getEquipmentCountByStatus();
        long totalEquipments = statusCounts.values().stream().mapToLong(Long::longValue).sum();

        model.addAttribute("equipmentsPage", equipmentsPage);
        model.addAttribute("currentStatus", status);
        model.addAttribute("statuses", EquipmentStatus.values());
        model.addAttribute("statusCounts", statusCounts);
        model.addAttribute("totalEquipments", totalEquipments);
        return "equipments/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("equipmentRequestDTO", new EquipmentRequestDTO(null, null, null, null));
        model.addAttribute("models", EquipmentModel.values());
        model.addAttribute("statuses", EquipmentStatus.values());
        return "equipments/form";
    }

    @PostMapping("/save")
    public String saveEquipment(
            @Valid @ModelAttribute("equipmentRequestDTO") EquipmentRequestDTO dto,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes
    ) {
        if (result.hasErrors()) {
            model.addAttribute("models", EquipmentModel.values());
            model.addAttribute("statuses", EquipmentStatus.values());
            return "equipments/form";
        }

        try {
            equipmentService.createEquipment(dto);
            redirectAttributes.addFlashAttribute("successMessage", "Equipamento cadastrado com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }

        return "redirect:/web/equipments";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        EquipmentResponseDTO response = equipmentService.getEquipmentById(id);

        // Mapeia o DTO de resposta para o DTO de request
        EquipmentRequestDTO request = new EquipmentRequestDTO(
                response.brand(),
                response.model(),
                response.serial(),
                response.status()
        );

        model.addAttribute("equipmentId", id);
        model.addAttribute("equipmentRequestDTO", request);
        model.addAttribute("models", EquipmentModel.values());
        model.addAttribute("statuses", EquipmentStatus.values());
        return "equipments/edit-form";
    }

    @PostMapping("/update/{id}")
    public String updateEquipment(
            @PathVariable Long id,
            @Valid @ModelAttribute("equipmentRequestDTO") EquipmentRequestDTO dto,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes
    ) {
        if (result.hasErrors()) {
            model.addAttribute("equipmentId", id);
            model.addAttribute("models", EquipmentModel.values());
            model.addAttribute("statuses", EquipmentStatus.values());
            return "equipments/edit-form";
        }

        try {
            equipmentService.updateEquipment(id, dto);
            redirectAttributes.addFlashAttribute("successMessage", "Equipamento atualizado com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }

        return "redirect:/web/equipments";
    }

    @PostMapping("/delete/{id}")
    public String deleteEquipment(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            equipmentService.deleteEquipment(id);
            redirectAttributes.addFlashAttribute("successMessage", "Equipamento excluído com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/web/equipments";
    }
}