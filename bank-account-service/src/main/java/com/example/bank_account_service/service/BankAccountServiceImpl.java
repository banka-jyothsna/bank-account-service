package com.example.bank_account_service.service;


import com.example.bank_account_service.entity.BankAccount;
import com.example.bank_account_service.exception.MinBalanceViolationException;
import com.example.bank_account_service.exception.ResourceNotFoundException;
import com.example.bank_account_service.repository.BankAccountRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class BankAccountServiceImpl implements BankAccountService {

    private final BankAccountRepository accountRepository;

    private static final BigDecimal MIN_BALANCE = BigDecimal.valueOf(1000.00);

    @Override
    public BankAccount createAccount(BankAccount account) {

        log.info("Creating new account: {}", account.getAccountNumber());

        if (accountRepository.existsByAccountNumber(account.getAccountNumber())) {
            throw new IllegalArgumentException("Account number already exists");
        }

        if (account.getBalance().compareTo(MIN_BALANCE) < 0) {
            throw new MinBalanceViolationException(
                    "Initial balance must be at least " + MIN_BALANCE
            );
        }

        return accountRepository.save(account);
    }

    @Override
    public BankAccount getAccountById(Long id) {
        log.info("Fetching account with id {}", id);
        return accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id: " + id));
    }

    @Override
    public List<BankAccount> getAllAccounts() {
        log.info("Fetching all accounts");
        return accountRepository.findAll();
    }

    @Override
    public BankAccount updateAccount(Long id, BankAccount updated) {
        log.info("Updating account with id {}", id);

        BankAccount existing = getAccountById(id);

        existing.setHolderName(updated.getHolderName());

        if (updated.getBalance().compareTo(MIN_BALANCE) < 0) {
            throw new MinBalanceViolationException("Balance cannot be less than " + MIN_BALANCE);
        }
        existing.setBalance(updated.getBalance());

        existing.setActive(updated.isActive());

        return accountRepository.save(existing);
    }

    @Override
    public void deleteAccount(Long id) {
        log.info("Deleting account with id {}", id);
        BankAccount existing = getAccountById(id);
        accountRepository.delete(existing);
    }
}
