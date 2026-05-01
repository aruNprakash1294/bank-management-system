package com.example.bank_management.controller;

import com.example.bank_management.model.Transaction;
import com.example.bank_management.repository.TransactionRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import com.example.bank_management.model.Account;
import com.example.bank_management.service.AccountService;
import org.springframework.ui.Model;

import java.util.List;

@Controller
public class AccountController {

    @Autowired
    private AccountService service;

    @Autowired
    private TransactionRepository transactionRepository;

    @GetMapping("/transactions")
    public String transactions(HttpSession session, Model model) {
        Account account = (Account) session.getAttribute("account");
        List<Transaction> list =
                transactionRepository.findByAccountNumberOrderByDateDesc(account.getAccountNumber());
        model.addAttribute("transactions", list);
        return "transactions";
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model){
        Account account = (Account) session.getAttribute("account");
        model.addAttribute("account", account);
        return "dashboard";
    }

    @GetMapping("/deposit")
    public String deposit(HttpSession session, Model model){
        Account account = (Account) session.getAttribute("account");
        model.addAttribute("account", account);
        return "deposit";
    }

    @GetMapping("/withdraw")
    public String withdraw(HttpSession session, Model model){
        Account account = (Account) session.getAttribute("account");
        model.addAttribute("account", account);
        return "withdraw";
    }

    @GetMapping("/transfer")
    public String transfer(HttpSession session, Model model){
        Account account = (Account) session.getAttribute("account");
        model.addAttribute("account", account);
        return "transfer";
    }

    @PostMapping("/register")
    public String register(Account account,Model model){

        Account savedAccount = service.createAccount(account);
        model.addAttribute("accountNumber", savedAccount.getAccountNumber());

        return "/home";
    }

    @PostMapping("/login")
    public String login(String accountNumber, String password, Model model, HttpSession session){

        Account account = service.login(accountNumber, password);

        if(account != null){
            session.setAttribute("account",account);
            model.addAttribute("account", account);
            return "redirect:/dashboard";

        } else {

            model.addAttribute("error", "Invalid Account Number or Password");
            return "login";

        }

    }
    @PostMapping("/deposit")
    public String deposit(HttpSession session, double amount, Model model) {
        Account account = (Account) session.getAttribute("account");
        Account updated = service.deposit(account.getAccountNumber(), amount);
        session.setAttribute("account", updated);
        model.addAttribute("account", updated);
        return "redirect:/dashboard";
    }

    @PostMapping("/withdraw")
    public String withdraw(HttpSession session, double amount, Model model) {
        Account account = (Account) session.getAttribute("account");
        Account updated = service.withdraw(account.getAccountNumber(), amount);
        if (updated != null) {
            session.setAttribute("account", updated);
            model.addAttribute("account", updated);
            return "redirect:/dashboard";
        } else {
            model.addAttribute("error", "Insufficient Balance or Invalid Account");
            return "withdraw";
        }
    }

    @PostMapping("/transfer")
    public String transfer(HttpSession session, String toAccount, double amount, Model model) {
        Account account = (Account) session.getAttribute("account");
        boolean success = service.transfer(account.getAccountNumber(), toAccount, amount);
        if (success) {
            Account updated = service.getAccount(account.getAccountNumber());
            session.setAttribute("account", updated);
            model.addAttribute("account", updated);
            return "redirect:/dashboard";
        } else {
            model.addAttribute("error", "Transfer Failed. Check Account Details and Balance.");
            return "transfer";
        }
    }
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}
