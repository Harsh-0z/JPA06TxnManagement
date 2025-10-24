package com.main.demo.jpa06txnmanagement.entities;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Table(name="BankAccount")



@Data
public class BankAccount {
    @Id
    @SequenceGenerator(name="gen1", initialValue = 10000000 , allocationSize = 1)
    @GeneratedValue(generator = "gen1",strategy = GenerationType.SEQUENCE)
    private Long accno;


    @Column(length=30)
    private String holderName;
    private double balance;

}
