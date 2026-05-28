package com.jupiter.gcash.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@Entity
@Table(name = "app_transaction")
public class Transaction {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "amount")
    private BigDecimal amount;
    @Column(name = "user_name")
    private String name;
    @Column(name = "account_id")
    private Long accountId;
    @Column(name = "trans_date")
    private LocalDate date;
    @Column(name = "trans_to_id")
    private Long transferToId;
    @Column(name = "trans_from_id")
    private Long transferFromId;
}
