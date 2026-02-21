package com.epam.rd.autocode.assessment.appliances.service.impl;

import com.epam.rd.autocode.assessment.appliances.model.Appliance;
import com.epam.rd.autocode.assessment.appliances.model.OrderRow;
import com.epam.rd.autocode.assessment.appliances.model.Orders;
import com.epam.rd.autocode.assessment.appliances.repository.ApplianceRepository;
import com.epam.rd.autocode.assessment.appliances.repository.OrdersRepository;
import com.epam.rd.autocode.assessment.appliances.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private OrdersRepository OrderRepo;
    private ApplianceRepository ApplianceRepo;
    public List<Orders> findAll() {
        return OrderRepo.findAll();
    }

    public void save(Orders order) {
        OrderRepo.save(order);
    }

    public void deleteById(Long id) {
        OrderRepo.deleteById(id);
    }

    public Orders findById(Long id) {
        return OrderRepo.findById(id).orElseThrow(()->new RuntimeException("Order has not been found!"));
    }

    public void addApplianceToOrder(Long ordersId, Long applianceId, int numbers, double price) {
        OrderRow row = new OrderRow();
        Appliance appliance = ApplianceRepo.findById(applianceId).orElseThrow(()-> new RuntimeException("Appliance has not been found"));
        row.setAppliance(appliance);
        row.setNumber((long) numbers);
        row.setAmount(BigDecimal.valueOf(price));

        Orders order = OrderRepo.findById(ordersId).orElseThrow();
        Set<OrderRow> rows = order.getOrderRowSet();
        if (rows == null) {
            rows = new HashSet<>();
        }
        rows.add(row);
        order.setOrderRowSet(rows);

        OrderRepo.save(order);

    }
}
