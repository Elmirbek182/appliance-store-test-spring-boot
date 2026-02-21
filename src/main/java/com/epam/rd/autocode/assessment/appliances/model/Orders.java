package com.epam.rd.autocode.assessment.appliances.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
public class Orders {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    private Boolean approved;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "order_id")
    private Set<OrderRow> orderRowSet;

    public Orders(Long id,Boolean approved,  Client client, Employee employee, Set<OrderRow> orderRowSet) {
        this.id = id;
        this.approved = approved;
        this.client = client;
        this.employee = employee;
        this.orderRowSet = orderRowSet;
    }
}
