package com.example.bank_management.service;

import com.example.bank_management.model.Transaction;
import com.example.bank_management.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.bank_management.model.Account;
import com.example.bank_management.repository.AccountRepository;

@Service
public class AccountService {

    @Autowired
    private AccountRepository repository;

    @Autowired
    private TransactionRepository transactionRepository;

    public Account createAccount(Account account) {

        String accountNumber = "ACC" + System.currentTimeMillis();

        account.setAccountNumber(accountNumber);
        account.setBalance(0);

        return repository.save(account);
    }

    public Account login(String accountNumber, String password){

        return repository.findByAccountNumberAndPassword(accountNumber, password);

    }

    public Account deposit(String accountNumber, double amount) {

        Account account = repository.findByAccountNumber(accountNumber);

        if (account != null) {
            double newBalance = account.getBalance() + amount;
            account.setBalance(newBalance);
            repository.save(account);

            Transaction t = new Transaction();
            t.setAccountNumber(accountNumber);
            t.setType("Deposit");
            t.setAmount(amount);
            t.setDate(java.time.LocalDateTime.now().toString());
            transactionRepository.save(t);
            return account;
        }
        return null;
    }

    public Account withdraw(String accountNumber, double amount) {

        Account account = repository.findByAccountNumber(accountNumber);

        if (account != null && account.getBalance() >= amount) {
            double newBalance = account.getBalance() - amount;
            account.setBalance(newBalance);
            repository.save(account);

            Transaction t = new Transaction();
            t.setAccountNumber(accountNumber);
            t.setType("Withdrawal");
            t.setAmount(amount);
            t.setDate(java.time.LocalDateTime.now().toString());
            transactionRepository.save(t);
            return account;
        }
        return null;
    }

    public boolean transfer(String fromAccount, String toAccount, double amount) {
        Account sender = repository.findByAccountNumber(fromAccount);
        Account receiver = repository.findByAccountNumber(toAccount);

        if (sender != null && receiver != null && sender.getBalance() >= amount) {
            sender.setBalance(sender.getBalance() - amount);
            receiver.setBalance(receiver.getBalance() + amount);
            repository.save(sender);
            repository.save(receiver);
            Transaction t = new Transaction();
            t.setAccountNumber(fromAccount);
            t.setType("Transfer to " + toAccount);
            t.setAmount(amount);
            t.setDate(java.time.LocalDateTime.now().toString());
            transactionRepository.save(t);
            return true;
        }
        return false;
    }
    public Account getAccount(String accountNumber) {
        return repository.findByAccountNumber(accountNumber);
    }

}
