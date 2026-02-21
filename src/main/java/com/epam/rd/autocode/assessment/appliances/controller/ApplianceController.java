package com.epam.rd.autocode.assessment.appliances.controller;

import com.epam.rd.autocode.assessment.appliances.model.Appliance;
import com.epam.rd.autocode.assessment.appliances.model.Category;
import com.epam.rd.autocode.assessment.appliances.model.Manufacturer;
import com.epam.rd.autocode.assessment.appliances.model.PowerType;
import com.epam.rd.autocode.assessment.appliances.service.impl.ApplianceServiceImpl;
import com.epam.rd.autocode.assessment.appliances.service.impl.ManufacturerServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequiredArgsConstructor
@RequestMapping("/appliances")
@Slf4j
public class ApplianceController {

    private final ApplianceServiceImpl applianceService;
    private final ManufacturerServiceImpl manufacturerService;

    @GetMapping
    public String listAppliances(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size, @RequestParam(defaultValue = "id") String sortField, @RequestParam(defaultValue = "asc") String sortDir, Model model){
        log.info("Loading appliances page {}, size {}, sort {} {}", page, size, sortField, sortDir);
        Page<Appliance> appliancePage = applianceService.FindAll(page, size, sortField, sortDir);

        model.addAttribute("appliances", appliancePage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", appliancePage.getTotalPages());
        model.addAttribute("sortField", sortField);
        model.addAttribute("sortDir", sortDir);

        return "appliances";
     }

     @GetMapping("/add")
    public String showAddForm(Model model){
        log.info("Opening new appliance form");

        model.addAttribute("appliance", new Appliance());
        model.addAttribute("categories", Category.values());
        model.addAttribute("powerTypes", PowerType.values());
        model.addAttribute("manufacturers", manufacturerService.findAll());

        return "add-appliance";
     }

     @PostMapping("/add-appliance")
    public String addAppliance(@Valid @ModelAttribute("appliance") Appliance appliance, BindingResult bindingResult, @RequestParam("manufacturer") Long manufacturerId, Model model){
        if(bindingResult.hasErrors()){
            log.warn("Validation error!");

            model.addAttribute("categories", Category.values());
            model.addAttribute("powerTypes", PowerType.values());
            model.addAttribute("manufacturers", manufacturerService.findAll());

            return "app-appliance";
        }
        log.info("New appliance: ", appliance.getName());
        applianceService.save(appliance);

        return "redirect:/appliances";
     }

     @DeleteMapping("/delete-appliance/{id}")
    public String deleteAppliance(@PathVariable Long id){

        log.info("Deleting an appliance by this id: " + id);

        applianceService.delete(id);
        return "redirect:/appliances";
     }
}

