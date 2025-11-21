package com.example.bank_account_service.controller;


import com.example.bank_account_service.entity.BankAccount;
import com.example.bank_account_service.service.BankAccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
@Slf4j
public class BankAccountController {

    private final BankAccountService accountService;

    @PostMapping
    public ResponseEntity<BankAccount> createAccount(@Valid @RequestBody BankAccount account) {
        log.info("REST request to create account");
        BankAccount created = accountService.createAccount(account);

        return ResponseEntity
                .created(URI.create("/api/accounts/" + created.getId()))
                .body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BankAccount> getAccount(@PathVariable Long id) {
        log.info("REST request to get account {}", id);
        BankAccount account = accountService.getAccountById(id);
        return ResponseEntity.ok(account);
    }

    @GetMapping
    public ResponseEntity<List<BankAccount>> getAllAccounts() {
        log.info("REST request to get all accounts");
        return ResponseEntity.ok(accountService.getAllAccounts());
    }

    @PutMapping("/{id}")
    public ResponseEntity<BankAccount> updateAccount(
            @PathVariable Long id,
            @Valid @RequestBody BankAccount account
    ) {
        log.info("REST request to update account {}", id);
        BankAccount updated = accountService.updateAccount(id, account);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAccount(@PathVariable Long id) {
        log.info("REST request to delete account {}", id);
        accountService.deleteAccount(id);
        return ResponseEntity.noContent().build();
    }
}
