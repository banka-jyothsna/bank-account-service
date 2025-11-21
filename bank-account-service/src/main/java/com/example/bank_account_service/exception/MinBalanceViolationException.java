package com.example.bank_account_service.exception;

public class MinBalanceViolationException extends RuntimeException{

    public MinBalanceViolationException(String message) {
        super(message);
    }
}
