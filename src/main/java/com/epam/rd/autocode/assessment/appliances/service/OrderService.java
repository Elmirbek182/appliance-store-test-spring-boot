package com.epam.rd.autocode.assessment.appliances.service;

import com.epam.rd.autocode.assessment.appliances.model.Orders;

import java.util.List;

public interface OrderService {
    public List<Orders> findAll();
    public void save(Orders order);
    public void deleteById(Long id);
    public Orders findById(Long id);
    public void addApplianceToOrder(Long ordersId, Long applianceId, int numbers, double price);

}
