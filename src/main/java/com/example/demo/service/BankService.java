package com.example.demo.service;

import com.example.demo.dto.*;
import com.example.demo.entity.*;
import com.example.demo.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BankService {

    private final CustomerRepository customerRepository;
    private final BankEmployeeRepository bankEmployeeRepository;
    private final ProductRepository productRepository;
    private final AccountRepository accountRepository;
    private final LoanAccountRepository loanAccountRepository;
    private final CashTransactionRepository cashTransactionRepository;
    private final AgreementRepository agreementRepository;
    private final LoanApplicationRepository loanApplicationRepository;
    private final LoanDocsRepository loanDocsRepository;

    // 1. 고객 상세 조회
    public Customer getCustomer(int id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    // 2. 고객 정보 수정
    public Customer updateCustomer(int id, CustomerDTO dto) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        customer.setName(dto.getName());
        customer.setEmail(dto.getEmail());
        customer.setPassword(dto.getPassword());
        customer.setPhone(dto.getPhone());
        customer.setAddress(dto.getAddress());
        customer.setStatus(dto.getStatus());

        return customerRepository.save(customer);
    }

    // 3. 송금
    public void transfer(int fromAccountId, int toAccountId, double amount) {
        Account from = accountRepository.findById(fromAccountId)
                .orElseThrow(() -> new RuntimeException("보내는 계좌 없음"));
        Account to = accountRepository.findById(toAccountId)
                .orElseThrow(() -> new RuntimeException("받는 계좌 없음"));

        if (from.getBalance() < amount) {
            throw new RuntimeException("잔액 부족");
        }

        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);

        accountRepository.save(from);
        accountRepository.save(to);

        // 트랜잭션 기록
        CashTransaction withdrawal = CashTransaction.builder()
                .account(from)
                .amount(amount)
                .transactionType(TransactionType.TRANSFER)
                .build();

        CashTransaction deposit = CashTransaction.builder()
                .account(to)
                .amount(amount)
                .transactionType(TransactionType.DEPOSIT)
                .build();

        cashTransactionRepository.save(withdrawal);
        cashTransactionRepository.save(deposit);
    }

    // 4. 입금
    public void deposit(CashTransactionDTO dto) {
        Account account = accountRepository.findById(dto.getAccountId())
                .orElseThrow(() -> new RuntimeException("계좌 없음"));

        account.setBalance(account.getBalance() + dto.getAmount());
        accountRepository.save(account);

        CashTransaction tx = CashTransaction.builder()
                .account(account)
                .amount(dto.getAmount())
                .transactionType(TransactionType.DEPOSIT)
                .build();

        cashTransactionRepository.save(tx);
    }

    // 5. 출금
    public void withdraw(CashTransactionDTO dto) {
        Account account = accountRepository.findById(dto.getAccountId())
                .orElseThrow(() -> new RuntimeException("계좌 없음"));

        if (account.getBalance() < dto.getAmount()) {
            throw new RuntimeException("잔액 부족");
        }

        account.setBalance(account.getBalance() - dto.getAmount());
        accountRepository.save(account);

        CashTransaction tx = CashTransaction.builder()
                .account(account)
                .amount(dto.getAmount())
                .transactionType(TransactionType.WITHDRAW)
                .build();

        cashTransactionRepository.save(tx);
    }

    // 6. 거래 내역 조회
    public List<CashTransaction> getTransactions(int accountNumber) {
        Account account = accountRepository.findById(accountNumber)
                .orElseThrow(() -> new RuntimeException("계좌 없음"));

        return cashTransactionRepository.findByAccount(account);
    }

    // 7. 상품 생성
    public Product createProduct(ProductDTO dto) {
        Product product = Product.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .interestRate(dto.getInterestRate())
                .status(dto.getStatus())
                .build();

        return productRepository.save(product);
    }

    // 8. 전체 상품 조회
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // 9. 대출 신청
    public LoanApplication applyLoan(LoanApplicationDTO dto) {
        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new RuntimeException("고객 없음"));

        Product product = productRepository.findById(dto.getProductId())
                .orElseThrow(() -> new RuntimeException("상품 없음"));

        LoanApplication app = LoanApplication.builder()
                .customer(customer)
                .product(product)
                .amount(dto.getAmount())
                .term(dto.getTerm())
                .status(dto.getStatus())
                .build();

        return loanApplicationRepository.save(app);
    }

    // 10. 대출 신청 전체 조회
    public List<LoanApplication> getLoanApplications(int customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("고객 없음"));

        return loanApplicationRepository.findByCustomer(customer);
    }

    // 11. 대출 문서 조회
    public List<LoanDocs> getLoanDocs(int applicationId) {
        LoanApplication app = loanApplicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("대출 신청 없음"));

        return loanDocsRepository.findByLoanApplication(app);
    }

    // 12. 약정 생성
    public Agreement createAgreement(AgreementDTO dto) {
        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new RuntimeException("고객 없음"));

        Product product = productRepository.findById(dto.getProductId())
                .orElseThrow(() -> new RuntimeException("상품 없음"));

        Agreement agreement = Agreement.builder()
                .customer(customer)
                .product(product)
                .content(dto.getContent())
                .build();

        return agreementRepository.save(agreement);
    }

    // 13. 고객 약정 전체 조회
    public List<Agreement> getAgreements(int customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("고객 없음"));

        return agreementRepository.findByCustomer(customer);
    }
}