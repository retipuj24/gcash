package com.jupiter.gcash.controller;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jupiter.gcash.model.Balance;
import com.jupiter.gcash.repository.BalanceRepository;

@RestController
@RequestMapping("/api")
public class BalanceController {

    @Autowired
    private BalanceRepository balanceRepository;

    @GetMapping("/balance")
    public Iterable<Balance> getAllBalance() {
        return balanceRepository.findAll();
    }

    @GetMapping("/balance/{id}")
    public Balance getBalanceById(@PathVariable Long id) {
        return balanceRepository.findById(id).orElse(null);    
    }

    @GetMapping("/balance/userId/{id}")
    public Balance getBalanceByUserId(@PathVariable Long id) {
        return balanceRepository.findByUserId(id);//.orElse(null);    
    }


  


    // @PutMapping("/balance/userId/{id}")
    // public void updateBalanceByUserId(@PathVariable Long id, Balance balance) {
    //     balance.setUserId(id);
    //     balanceRepository.save(balance);
    // }
    // @GetMapping("/balance/userId/{id}")
    // public Balance updateBalanceByUserId(@PathVariable Long id) {
        
    //     return balanceRepository.getBalanceByUserId(id);//.orElse(null);    
    // }

    @PostMapping("/createBalance")
    public Balance createBalance(@NonNull Balance balance) {
        Balance savedBalance =  balanceRepository.save(balance);
        return savedBalance.getId() != null ? savedBalance : null;  
    }

    // @PutMapping("/balance/{id}")
    // public void updateBalance(@PathVariable Long id, @NonNull Balance balance) {
    //     System.out.println("&&&&&&& : " + balance);
    //     balanceRepository.save(balance);
    // }

    // @PutMapping("/balance/{id}")
    // public void updateBalance(@PathVariable Long id, @Param Balance balance) {
    //     balanceRepository.updateStatusNative(balance.getAmount(), id);
    // }

    @PutMapping("/balance/{id}")
    public void updateBalance(@PathVariable Long id, @RequestBody Balance bal) {
        balanceRepository.findById(id).ifPresent(balance -> {
            balance.setAmount(bal.getAmount());
            balanceRepository.save(balance); // Performs the UPDATE query
        });
    }
}

