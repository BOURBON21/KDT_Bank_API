package com.example.demo.controller;

import com.example.demo.dto.*;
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

    /* 고객  */
    // 전체 고객 조회
    @GetMapping("/customers")
    public ResponseEntity<List<CustomerDTO>> getAllCustomers() {
        return ResponseEntity.ok(bankService.getAllCustomers());
    }

    // 특정 고객 상세 조회
    @GetMapping("/customers/{id}")
    public ResponseEntity<CustomerDTO> getCustomer(@PathVariable int id) {
        return ResponseEntity.ok(bankService.getCustomer(id));
    }

    // 신규 고객 등록
    @PostMapping("/customers")
    public ResponseEntity<CustomerDTO> createCustomer(@RequestBody CustomerDTO dto) {
        return ResponseEntity.ok(bankService.createCustomer(dto));
    }

    // 고객 정보 수정
    @PutMapping("/customers/{id}")
    public ResponseEntity<CustomerDTO> updateCustomer(@PathVariable int id,
                                                      @RequestBody CustomerDTO dto) {
        return ResponseEntity.ok(bankService.updateCustomer(id, dto));
    }

    // 특정 고객의 계좌 목록 조회
    @GetMapping("/customers/{id}/accounts")
    public ResponseEntity<List<AccountDTO>> getAccountsByCustomer(@PathVariable int id) {
        return ResponseEntity.ok(bankService.getAccountsByCustomerId(id));
    }

    /* 계좌  */

    // 신규 계좌 개설 (dto.customerId 로 고객 지정)
    @PostMapping("/accounts")
    public ResponseEntity<AccountDTO> createAccount(@RequestBody AccountDTO dto) {
        return ResponseEntity.ok(bankService.createAccount(dto));
    }

    // 특정 계좌의 거래 내역 조회
    @GetMapping("/accounts/{accountNumber}/transactions")
    public ResponseEntity<List<CashTransactionDTO>> getTransactions(@PathVariable int accountNumber) {
        return ResponseEntity.ok(bankService.getTransactions(accountNumber));
    }

    /*  현금 입출금 / 이체  */

    // 입금
    @PostMapping("/accounts/deposit")
    public ResponseEntity<String> deposit(@RequestBody CashTransactionDTO dto) {
        return ResponseEntity.ok(bankService.deposit(dto));
    }

    // 출금
    @PostMapping("/accounts/withdraw")
    public ResponseEntity<String> withdraw(@RequestBody CashTransactionDTO dto) {
        return ResponseEntity.ok(bankService.withdraw(dto));
    }

    // 계좌 이체
    @PostMapping("/accounts/transfer")
    public ResponseEntity<String> transfer(@RequestBody TransferDTO dto) {
        return ResponseEntity.ok(bankService.transfer(dto));
    }
}
