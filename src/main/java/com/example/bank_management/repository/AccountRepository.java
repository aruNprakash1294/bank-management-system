package com.example.bank_management.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.bank_management.model.Account;

public interface AccountRepository extends MongoRepository<Account,String>{

    Account findByAccountNumber(String accountNumber);
    Account findByAccountNumberAndPassword(String accountNumber, String password);
}