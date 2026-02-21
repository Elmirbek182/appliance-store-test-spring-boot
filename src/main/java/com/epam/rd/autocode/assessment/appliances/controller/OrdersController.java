package com.epam.rd.autocode.assessment.appliances.controller;

import com.epam.rd.autocode.assessment.appliances.model.Client;
import com.epam.rd.autocode.assessment.appliances.model.Employee;
import com.epam.rd.autocode.assessment.appliances.model.Orders;
import com.epam.rd.autocode.assessment.appliances.service.impl.ApplianceServiceImpl;
import com.epam.rd.autocode.assessment.appliances.service.impl.ClientServiceImpl;
import com.epam.rd.autocode.assessment.appliances.service.impl.EmployeeServiceImpl;
import com.epam.rd.autocode.assessment.appliances.service.impl.OrderServiceImpl;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@Controller
public class OrdersController {
    private ClientServiceImpl clientService;
    private OrderServiceImpl service;
    private EmployeeServiceImpl employeeService;
    private ApplianceServiceImpl applianceService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("orders", service.findAll());
        return "orders/list";
    }


    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("order", new Orders());
        model.addAttribute("clients", clientService.findAll());
        model.addAttribute("employees", employeeService.findAll());
        return "orders/add";
    }



    @PostMapping("/add-order")
    public String save(@ModelAttribute Orders order) {


        Client client = clientService.findById(order.getClient().getId()).orElseThrow(()->new RuntimeException("The client was not found!"));
        Employee employee = employeeService.findById(order.getEmployee().getId());

        order.setClient(client);
        order.setEmployee(employee);
        order.setApproved(false);

        service.save(order);

        return "redirect:/orders";
    }

    @GetMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        service.deleteById(id);
        return "redirect:/orders";
    }


    @GetMapping("/{id}/approved")
    public String approve(@PathVariable Long id) {
        Orders order = service.findById(id);
        order.setApproved(true);
        service.save(order);
        return "redirect:/orders";
    }


    @GetMapping("/{id}/unapproved")
    public String unapprove(@PathVariable Long id) {
        Orders order = service.findById(id);
        order.setApproved(false);
        service.save(order);
        return "redirect:/orders";
    }


    @GetMapping("/{id}/edit")
    public String edit(@PathVariable Long id, Model model) {

        Orders order = service.findById(id);

        model.addAttribute("order", order);
        model.addAttribute("rows", order.getOrderRowSet());

        return "orders/edit";
    }
    @PostMapping ("/orders/{id}/edit")
    public String update(@PathVariable Long id,
                         @ModelAttribute Orders order) {

        Orders existing = service.findById(id);

        existing.setClient(order.getClient());
        existing.setEmployee(order.getEmployee());

        service.save(existing);

        return "redirect:/orders";
    }


    @GetMapping("/{id}/choice-appliance")
    public String choiceAppliance(@PathVariable Long id, Model model) {

        model.addAttribute("appliances", applianceService.findAll());
        model.addAttribute("ordersId", id);

        return "orders/choice-appliance";
    }


    @PostMapping("/add-into-order")
    public String addIntoOrder(@RequestParam Long ordersId,
                               @RequestParam Long applianceId,
                               @RequestParam int numbers,
                               @RequestParam double price) {

        service.addApplianceToOrder(ordersId, applianceId, numbers, price);

        return "redirect:/orders/" + ordersId + "/edit";
    }
}
