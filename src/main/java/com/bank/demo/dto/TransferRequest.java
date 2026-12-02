package com.bank.demo.dto;

import java.math.BigDecimal;

public class TransferRequest {

    private Long fromAccountNumber;
    private Long toAccountNumber;
    private BigDecimal amount;

    public TransferRequest() {
    }
    
    public TransferRequest(Long fromAccountNumber, Long toAccountNumber, BigDecimal amount) {
        this.fromAccountNumber = fromAccountNumber;
        this.toAccountNumber = toAccountNumber;
        this.amount = amount;
    }

    public Long getFromAccountNumber() {
        return fromAccountNumber;
    }
    public void setFromAccountNumber(Long fromAccountNumber) {
        this.fromAccountNumber = fromAccountNumber;
    }
    public Long getToAccountNumber() {
        return toAccountNumber;
    }
    public void setToAccountNumber(Long toAccountNumber) {
        this.toAccountNumber = toAccountNumber;
    }
    public BigDecimal getAmount() {
        return amount;
    }
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
