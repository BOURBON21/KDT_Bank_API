package com.example.demo.controller;

import com.example.demo.dto.*;
import com.example.demo.entity.*;
import com.example.demo.service.BankService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class BankController {

    private final BankService bankService;

    // ===== CUSTOMER =====
    @PostMapping("/customers")
    public ResponseEntity<Customer> createCustomer(@RequestBody CustomerDTO dto) {
        return ResponseEntity.ok(bankService.createCustomer(dto));
    }

    @GetMapping("/customers")
    public ResponseEntity<List<Customer>> getAllCustomers() {
        return ResponseEntity.ok(bankService.getAllCustomers());
    }

    @GetMapping("/customers/{id}")
    public ResponseEntity<Customer> getCustomer(@PathVariable int id) {
        return ResponseEntity.ok(bankService.getCustomer(id));
    }

    @PutMapping("/customers/{id}")
    public ResponseEntity<Customer> updateCustomer(@PathVariable int id, @RequestBody CustomerDTO dto) {
        return ResponseEntity.ok(bankService.updateCustomer(id, dto));
    }

    @DeleteMapping("/customers/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable int id) {
        bankService.deleteCustomer(id);
        return ResponseEntity.noContent().build();
    }

    // ===== ACCOUNT =====
    @GetMapping("/customers/{id}/accounts")
    public ResponseEntity<List<Account>> getAccountsByCustomer(@PathVariable int id) {
        return ResponseEntity.ok(bankService.getAccountsByCustomerId(id));
    }

    @PostMapping("/accounts/transfer")
    public ResponseEntity<String> transfer(@RequestBody TransferDTO dto) {
        bankService.transfer(dto);
        return ResponseEntity.ok("Transfer completed");
    }

    @PostMapping("/accounts/deposit")
    public ResponseEntity<String> deposit(@RequestBody CashTransactionDTO dto) {
        bankService.deposit(dto);
        return ResponseEntity.ok("Deposit completed");
    }

    @PostMapping("/accounts/withdraw")
    public ResponseEntity<String> withdraw(@RequestBody CashTransactionDTO dto) {
        bankService.withdraw(dto);
        return ResponseEntity.ok("Withdrawal completed");
    }

    @GetMapping("/accounts/{accountNumber}/transactions")
    public ResponseEntity<List<CashTransaction>> getTransactions(@PathVariable int accountNumber) {
        return ResponseEntity.ok(bankService.getTransactions(accountNumber));
    }

    // ===== PRODUCT =====
    @PostMapping("/products")
    public ResponseEntity<Product> createProduct(@RequestBody ProductDTO dto) {
        return ResponseEntity.ok(bankService.createProduct(dto));
    }

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(bankService.getAllProducts());
    }

    // ===== LOAN =====
    @PostMapping("/loan-applications")
    public ResponseEntity<LoanApplication> applyLoan(@RequestBody LoanApplicationDTO dto) {
        return ResponseEntity.ok(bankService.applyLoan(dto));
    }

    @GetMapping("/loan-applications/{customerId}")
    public ResponseEntity<List<LoanApplication>> getLoanApplications(@PathVariable int customerId) {
        return ResponseEntity.ok(bankService.getLoanApplications(customerId));
    }

    @GetMapping("/loan-docs/{applicationId}")
    public ResponseEntity<List<LoanDocs>> getLoanDocs(@PathVariable int applicationId) {
        return ResponseEntity.ok(bankService.getLoanDocs(applicationId));
    }

    // ===== AGREEMENT =====
    @PostMapping("/agreements")
    public ResponseEntity<Agreement> createAgreement(@RequestBody AgreementDTO dto) {
        return ResponseEntity.ok(bankService.createAgreement(dto));
    }

    @GetMapping("/agreements/{customerId}")
    public ResponseEntity<List<Agreement>> getAgreements(@PathVariable int customerId) {
        return ResponseEntity.ok(bankService.getAgreements(customerId));
    }
}
