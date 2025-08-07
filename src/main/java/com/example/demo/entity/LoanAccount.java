package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "loan_account")
public class LoanAccount {

    @Id
    private String loanId;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    private String productName;

    private Double totalAmount;
    private Double repaymentAmount;
    private Double interestRate;

    private LocalDate loanDate;
    private LocalDate maturityDate;

    @Enumerated(EnumType.STRING)
    private LoanStatus status;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public enum LoanStatus {
        ACTIVE, PAID_OFF, DEFAULT
    }
}
