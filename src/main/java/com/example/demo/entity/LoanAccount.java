package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "loan_account")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanAccount {

    @Id
    @Column(name = "loan_id")
    private String loanId;

    @Column(name = "customer_id")
    private Integer customerId;

    @Column(name = "product_name")
    private String productName;

    @Column(name = "total_amount")
    private BigDecimal totalAmount;

    @Column(name = "repayment_amount")
    private BigDecimal repaymentAmount;

    @Column(name = "interest_rate")
    private BigDecimal interestRate;

    @Column(name = "loan_date")
    private LocalDate loanDate;

    @Column(name = "maturity_date")
    private LocalDate maturityDate;

    @Enumerated(EnumType.STRING)
    private Status status;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public enum Status {
        ACTIVE, PAID_OFF, DEFAULT
    }
}
