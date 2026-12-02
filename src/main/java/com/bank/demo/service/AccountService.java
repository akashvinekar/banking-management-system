package com.bank.demo.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bank.demo.dto.DepositRequest;
import com.bank.demo.dto.TransferRequest;
import com.bank.demo.dto.WithdrawRequest;
import com.bank.demo.entity.Account;
import com.bank.demo.repository.AccountRepository;

@Service 
public class AccountService {

    private final AccountRepository repository;
    
    public AccountService(AccountRepository repository) {
        this.repository = repository;
    }


    public Account createAccount(Account account)
    {
        return repository.save(account);
    }

    public Optional<Account> getAccountById(Long accountNumber)
    {
        return repository.findById(accountNumber);
    }

    public List<Account> getAllAccounts()
    {
        return repository.findAll();
    }

    public Account updateAccount(Long accountNumber, Account updatedAccount)
    {
        Account account = repository.findById(accountNumber)
                         .orElseThrow(() -> new RuntimeException("Account not found"));
        account.setAccountHolderName(updatedAccount.getAccountHolderName());
        account.setAccountNumber(updatedAccount.getAccountNumber());
        return repository.save(updatedAccount);
    }


    public void deleteAccount(Long accountNumber)
    {
        repository.deleteById(accountNumber);
    }

    public BigDecimal getBalance(Long accountNumber)
    {
        Account account = repository.findByAccountNumber(accountNumber)
            .orElseThrow(() -> new RuntimeException("Account not found"));
        return account.getBalance();
    }


    public Account depositRequest(Long accountNumber, DepositRequest request)
    {
        Account account = repository.findByAccountNumber(accountNumber)
                        .orElseThrow(() -> new RuntimeException("Account not found"));
        // BigDecimal balance = account.getBalance();
        // BigDecimal depositAmount = request.getAmount();
        BigDecimal amount= request.getAmount();
        if (amount.compareTo(BigDecimal.ZERO) <= 0)
        {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        // BigDecimal total = balance.add(depositAmount);
        account.setBalance(account.getBalance().add(amount));
        // account.setBalance(total);
        return repository.save(account);
    }

    public Account withdrawRequest(Long accountNumber, WithdrawRequest request)
    {
        Account account = repository.findByAccountNumber(accountNumber)
                        .orElseThrow(() -> new RuntimeException("Account not found"));
        BigDecimal balance = account.getBalance();
         BigDecimal withdrawAmount = request.getAmount();
        if (withdrawAmount == null || withdrawAmount.compareTo(BigDecimal.ZERO) <= 0)
        {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }

        if(balance == null || balance.compareTo(withdrawAmount) < 0)
        {
            throw new IllegalArgumentException("Insufficient Balance");
        }
        BigDecimal total = balance.subtract(withdrawAmount);
        account.setBalance(total);
        return repository.save(account);
    }

    @Transactional
    public void transfer(TransferRequest request)
    {
        Account fromAccount = repository.findByAccountNumber(request.getFromAccountNumber())
                            .orElseThrow(() -> new RuntimeException("Sender Account not found"));
        Account toAccount = repository.findByAccountNumber(request.getToAccountNumber())
                            .orElseThrow(() -> new RuntimeException("Receiver Account not found"));
        BigDecimal amount = request.getAmount();

        if(amount == null || amount.compareTo(BigDecimal.ZERO) <=0)
        {
            throw new RuntimeException("Transfer amount should be positive");
        }

        if(fromAccount.getAccountNumber().equals(toAccount.getAccountNumber()))
        {
            throw new RuntimeException("Cannot transfer to the same account");
        }
        
        if(fromAccount.getBalance().compareTo(amount) < 0 )
        {
            throw new RuntimeException("Insufficient balance");
        }
        fromAccount.setBalance(fromAccount.getBalance().subtract(amount));
        toAccount.setBalance(toAccount.getBalance().add(amount));
        repository.save(fromAccount);
        repository.save(toAccount);
    }
}
