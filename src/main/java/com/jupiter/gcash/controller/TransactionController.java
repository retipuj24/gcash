package com.jupiter.gcash.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jupiter.gcash.model.Transaction;
import com.jupiter.gcash.repository.TransactionRepository;

@RestController
@RequestMapping("/api")
public class TransactionController {

    @Autowired
    private TransactionRepository transactionRepository;
    
    @GetMapping("/transactions")
    public Iterable<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    @GetMapping("/transactions/{id}")
    public List<Transaction> getAllTransactionById(@PathVariable Long id) {
        return transactionRepository.findAllTransacationByAccountId(id);
    }

    @PostMapping("/transactions/createTransaction")
    public ResponseEntity<Transaction> createUser(@RequestBody Transaction transaction) {
        // The save() method inserts the data into the database
        Transaction savedTransaction = transactionRepository.save(transaction);
        // System.out.println("........... " + savedTransaction);
        return new ResponseEntity<>(savedTransaction, HttpStatus.CREATED);
    }
    
}
