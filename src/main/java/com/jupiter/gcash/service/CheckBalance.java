package com.jupiter.gcash.service;

import java.math.BigDecimal;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import com.jupiter.gcash.model.Balance;
import com.jupiter.gcash.repository.BalanceRepository;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CheckBalance {
    @Autowired
    private BalanceRepository balanceRepository;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Integer userId;
    private BigDecimal amount;

    

    public BigDecimal checkBalance(){

        return this.amount;
    }   

    public BigDecimal checkBalance(Long userId){
        Optional<Balance> bal = balanceRepository.findById(userId);
        return bal.isEmpty()? new BigDecimal(0L): bal.get().getAmount();
        // return this.amount;
    }   
}
