package com.bank.demo.controller;

import java.util.List;
import java.math.BigDecimal;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.demo.dto.DepositRequest;
import com.bank.demo.dto.TransferRequest;
import com.bank.demo.dto.WithdrawRequest;
import com.bank.demo.entity.Account;
import com.bank.demo.service.AccountService;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService service;
    
    public AccountController(AccountService service) {
        this.service = service;
    }

    @PostMapping
    public Account createAccount(@RequestBody Account account)
    {
        return service.createAccount(account); 
    }

    @GetMapping("/{accountNumber}")
    public Optional<Account> getAccountById(@PathVariable Long id)
    {
        return service.getAccountById(id);
    }

    @GetMapping
    public List<Account> getAllAccounts()
    {
        return service.getAllAccounts();
    }

    @PutMapping("/{accountNumber}")
    public Account updateAccount(@PathVariable Long id, @RequestBody Account updatedAccount)
    {
        return service.updateAccount(id,updatedAccount);
    }

    @DeleteMapping("/{accountNumber}") 
    public void deleteAccount(@PathVariable Long accountNumber)
    {
        service.deleteAccount(accountNumber);
    }

    @GetMapping("/{accountNumber}/balance")
    public BigDecimal getBalance(@PathVariable Long accountNumber)
    {
        return service.getBalance(accountNumber);
    }

    @PostMapping("/{accountNumber}/deposit")
    public Account depositRequest(@PathVariable Long accountNumber, @RequestBody DepositRequest request)
    {
        return service.depositRequest(accountNumber,request);
    }
    
    @PostMapping("/{accountNumber}/withdraw")
    public Account withdrawRequest(@PathVariable Long accountNumber, @RequestBody WithdrawRequest request)
    {
        return service.withdrawRequest(accountNumber,request);
    }

    @PostMapping("/transfer")
    public String transfer(@RequestBody TransferRequest request)
    {
        service.transfer(request);
        return "Trasnferred successfully";
    }
}