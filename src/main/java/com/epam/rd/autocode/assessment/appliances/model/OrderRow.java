package com.epam.rd.autocode.assessment.appliances.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "order_row")
@Getter
@Setter
@NoArgsConstructor
public class OrderRow {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    private Long number;

    @ManyToOne
    @JoinColumn(name = "appliance_id")
    private Appliance appliance;
    private BigDecimal amount;

    public OrderRow(Long id, Long number, Appliance appliance, BigDecimal amount){
        this.id = id;
        this.number = number;
        this.appliance = appliance;
        this.amount = amount;
    }


}
