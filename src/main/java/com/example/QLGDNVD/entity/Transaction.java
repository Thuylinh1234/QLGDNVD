package com.example.QLGDNVD.entity;


import com.example.QLGDNVD.enums.ServiceType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@Table(name = "transaction")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String code;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ServiceType serviceType;


    @Column(nullable = false)
    private LocalDate transactionDate;

    @Column(nullable = false)
    private Long price;

    @Column(nullable = false)
    private Double area;

    @ManyToOne(optional = false)
    @JoinColumn(name = "customer_id")
    private Customer customer;

}
