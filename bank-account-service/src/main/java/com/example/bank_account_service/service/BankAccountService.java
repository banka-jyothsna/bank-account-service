package com.example.bank_account_service.service;



import com.example.bank_account_service.entity.BankAccount;

import java.util.List;

public interface BankAccountService {

    BankAccount createAccount(BankAccount account);

    BankAccount getAccountById(Long id);

    List<BankAccount> getAllAccounts();

    BankAccount updateAccount(Long id, BankAccount updated);

    void deleteAccount(Long id);
}
