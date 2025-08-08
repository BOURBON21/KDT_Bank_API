package com.example.demo.service;

import com.example.demo.dto.*;
import com.example.demo.entity.*;
import com.example.demo.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class BankService {

    private final CustomerRepository customerRepository;
    private final AccountRepository accountRepository;
    private final CashTransactionRepository cashTransactionRepository;
    private final ProductRepository productRepository;            // 사용은 적지만 남겨둠
    private final BankEmployeeRepository bankEmployeeRepository;  // 향후 직원 API용(현재 미사용)

    /* ===========================
       고객(Customer)
       =========================== */

    public CustomerDTO createCustomer(CustomerDTO dto) {
        // CustomerDTO에 password가 없으므로 임시 비밀번호 세팅(DDL이 NOT NULL)
        Customer entity = Customer.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .password("changeme") // TODO: 실제에선 별도 요청 DTO에서 받거나 생성 로직 필요
                .phone(dto.getPhone())
                .residentNumber(dto.getResidentNumber())
                .address(dto.getAddress())
                .status(parseCustomerStatus(dto.getStatus()))
                .build();
        Customer saved = customerRepository.save(entity);
        return toCustomerDTO(saved);
    }

    @Transactional(readOnly = true)
    public List<CustomerDTO> getAllCustomers() {
        return customerRepository.findAll().stream()
                .map(this::toCustomerDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public CustomerDTO getCustomer(int id) {
        Customer c = customerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("고객 없음: id=" + id));
        return toCustomerDTO(c);
    }

    public CustomerDTO updateCustomer(int id, CustomerDTO dto) {
        Customer c = customerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("고객 없음: id=" + id));
        c.setName(dto.getName());
        c.setEmail(dto.getEmail());
        c.setPhone(dto.getPhone());
        c.setResidentNumber(dto.getResidentNumber());
        c.setAddress(dto.getAddress());
        c.setStatus(parseCustomerStatus(dto.getStatus()));
        // 비밀번호는 DTO에 없으므로 변경 안 함
        return toCustomerDTO(c);
    }

    public void deleteCustomer(int id) {
        customerRepository.deleteById(id);
    }

    /* ===========================
       계좌(Account)
       =========================== */

    @Transactional(readOnly = true)
    public List<AccountDTO> getAccountsByCustomerId(int customerId) {
        return accountRepository.findByCustomer_Id(customerId)
                .stream()
                .map(this::toAccountDTO)
                .collect(Collectors.toList());
    }

    public AccountDTO createAccount(AccountDTO dto) {
        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new IllegalArgumentException("고객 없음: id=" + dto.getCustomerId()));

        Account entity = Account.builder()
                .customer(customer)
                .productName(dto.getProductName())
                .amount(toBig(dto.getAmount()))
                .openingDate(Optional.ofNullable(dto.getOpeningDate()).orElse(LocalDate.now()))
                .closingDate(dto.getClosingDate())
                .status(parseAccountStatus(dto.getStatus()))
                .productType(dto.getProductType())
                .build();

        Account saved = accountRepository.save(entity);
        return toAccountDTO(saved);
    }

    /* ===========================
       현금 입출금/거래내역/이체
       =========================== */

    public String deposit(CashTransactionDTO dto) {
        Account account = accountRepository.findById(dto.getAccountNumber())
                .orElseThrow(() -> new IllegalArgumentException("계좌 없음: " + dto.getAccountNumber()));

        BigDecimal newBalance = account.getAmount().add(toBig(dto.getAmount()));
        account.setAmount(newBalance);

        CashTransaction tx = CashTransaction.builder()
                .account(account)
                .transactionType(CashTransaction.TransactionType.입금)
                .amount(toBig(dto.getAmount()))
                .balanceAfterTransaction(newBalance)
                .note(dto.getNote())
                .build();
        cashTransactionRepository.save(tx);

        return "Deposit completed";
    }

    public String withdraw(CashTransactionDTO dto) {
        Account account = accountRepository.findById(dto.getAccountNumber())
                .orElseThrow(() -> new IllegalArgumentException("계좌 없음: " + dto.getAccountNumber()));

        BigDecimal amount = toBig(dto.getAmount());
        if (account.getAmount().compareTo(amount) < 0) {
            throw new IllegalStateException("잔액 부족");
        }
        BigDecimal newBalance = account.getAmount().subtract(amount);
        account.setAmount(newBalance);

        CashTransaction tx = CashTransaction.builder()
                .account(account)
                .transactionType(CashTransaction.TransactionType.출금)
                .amount(amount)
                .balanceAfterTransaction(newBalance)
                .note(dto.getNote())
                .build();
        cashTransactionRepository.save(tx);

        return "Withdrawal completed";
    }

    public String transfer(TransferDTO dto) {
        if (dto.getFromAccount().equals(dto.getToAccount())) {
            throw new IllegalArgumentException("동일 계좌로는 이체 불가");
        }

        Account from = accountRepository.findById(dto.getFromAccount())
                .orElseThrow(() -> new IllegalArgumentException("출금 계좌 없음: " + dto.getFromAccount()));
        Account to = accountRepository.findById(dto.getToAccount())
                .orElseThrow(() -> new IllegalArgumentException("입금 계좌 없음: " + dto.getToAccount()));

        BigDecimal amount = toBig(dto.getAmount());
        if (from.getAmount().compareTo(amount) < 0) {
            throw new IllegalStateException("출금 계좌 잔액 부족");
        }

        // 출금
        from.setAmount(from.getAmount().subtract(amount));
        CashTransaction withdrawal = CashTransaction.builder()
                .account(from)
                .transactionType(CashTransaction.TransactionType.이체)
                .amount(amount.negate()) // 출금은 음수로 기록하고 싶다면(선택)
                .balanceAfterTransaction(from.getAmount())
                .note("계좌이체 출금 → " + dto.getToAccount())
                .build();
        cashTransactionRepository.save(withdrawal);

        // 입금
        to.setAmount(to.getAmount().add(amount));
        CashTransaction deposit = CashTransaction.builder()
                .account(to)
                .transactionType(CashTransaction.TransactionType.이체)
                .amount(amount)
                .balanceAfterTransaction(to.getAmount())
                .note("계좌이체 입금 ← " + dto.getFromAccount())
                .build();
        cashTransactionRepository.save(deposit);

        return "Transfer completed";
    }

    @Transactional(readOnly = true)
    public List<CashTransactionDTO> getTransactions(int accountNumber) {
        return cashTransactionRepository.findByAccount_AccountNumber(accountNumber)
                .stream()
                .map(this::toTxDTO)
                .collect(Collectors.toList());
    }

    private CustomerDTO toCustomerDTO(Customer c) {
        return CustomerDTO.builder()
                .id(c.getId())
                .name(c.getName())
                .email(c.getEmail())
                .phone(c.getPhone())
                .residentNumber(c.getResidentNumber())
                .address(c.getAddress())
                .status(c.getStatus() != null ? c.getStatus().name() : null)
                .build();
    }

    private AccountDTO toAccountDTO(Account a) {
        return AccountDTO.builder()
                .accountNumber(a.getAccountNumber())
                .customerId(a.getCustomer() != null ? a.getCustomer().getId() : null)
                .productName(a.getProductName())
                .amount(toDouble(a.getAmount()))
                .openingDate(a.getOpeningDate())
                .closingDate(a.getClosingDate())
                .status(a.getStatus() != null ? a.getStatus().name() : null)
                .productType(a.getProductType())
                .build();
    }

    private CashTransactionDTO toTxDTO(CashTransaction t) {
        return CashTransactionDTO.builder()
                .transactionId(t.getTransactionId())
                .accountNumber(t.getAccount() != null ? t.getAccount().getAccountNumber() : null)
                .transactionType(t.getTransactionType() != null ? t.getTransactionType().name() : null)
                .amount(toDouble(t.getAmount()))
                .balanceAfterTransaction(toDouble(t.getBalanceAfterTransaction()))
                .note(t.getNote())
                .transactionDate(t.getTransactionDate())
                .build();
    }

    private Customer.CustomerStatus parseCustomerStatus(String s) {
        if (s == null || s.isBlank()) return Customer.CustomerStatus.ACTIVE;
        // DTO는 "ACTIVE/INACTIVE/SUSPENDED"로 온다고 가정
        return Customer.CustomerStatus.valueOf(s.toUpperCase(Locale.ROOT));
    }

    private Account.AccountStatus parseAccountStatus(String s) {
        if (s == null || s.isBlank()) return Account.AccountStatus.ACTIVE;
        return Account.AccountStatus.valueOf(s.toUpperCase(Locale.ROOT));
    }

    private BigDecimal toBig(Double d) {
        return d == null ? BigDecimal.ZERO : BigDecimal.valueOf(d);
    }

    private Double toDouble(BigDecimal b) {
        return b == null ? 0.0 : b.doubleValue();
    }
}
