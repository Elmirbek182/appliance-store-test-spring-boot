package com.epam.rd.autocode.assessment.appliances.controller;


import com.epam.rd.autocode.assessment.appliances.model.Client;
import com.epam.rd.autocode.assessment.appliances.service.impl.ClientServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/clients")
@RequiredArgsConstructor
@Slf4j
public class ClientController {

    private final ClientServiceImpl service;

    @GetMapping
    public String list(@RequestParam(defaultValue = "0") int page,@RequestParam(defaultValue = "5")int size, @RequestParam(defaultValue = "id") String sortField, @RequestParam(defaultValue = "asc") String sortDir,Model model){
        model.addAttribute("clients", service.findAll());
        return "client/list";
    }

    @GetMapping("/add")
    public String addForm(Model model){
        model.addAttribute("client", new Client());
        return "client/add";
    }

    @PostMapping("/add-client")
    public String save(@Valid @ModelAttribute Client client, BindingResult result){
        if(result.hasErrors()){
            return "client/add";
        }

        log.info("Creating a new client");

        service.save(client);

        return "redirect:/clients";
    }

    @GetMapping("/{id}/delete")
    public String delete(@PathVariable Long id){
        service.deleteById(id);

        return "redirect:/clients";
    }

}
