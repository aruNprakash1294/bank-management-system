package com.example.bank_management.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.bank_management.model.Transaction;

public interface TransactionRepository extends MongoRepository<Transaction, String> {

    List<Transaction> findByAccountNumberOrderByDateDesc(String accountNumber);

}