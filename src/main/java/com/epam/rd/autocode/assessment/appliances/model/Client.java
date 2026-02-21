package com.epam.rd.autocode.assessment.appliances.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.query.Order;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Client extends User{

   private String card;

   public Client(Long id, String name, String email, String password, String card){
       super(id, name, email, password);
       this.card =card;
   }
}
