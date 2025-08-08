package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "loan_application")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "application_id")
    private Integer applicationId;

    @Column(name = "customer_id")
    private Integer customerId;

    @Column(name = "product_name")
    private String productName;

    @Column(name = "requested_amount")
    private BigDecimal requestedAmount;

    @Enumerated(EnumType.STRING)
    private Status status;

    @Column(name = "application_date", updatable = false)
    private LocalDateTime applicationDate;

    @Column(name = "approval_date")
    private LocalDateTime approvalDate;

    @Column(name = "approved_by")
    private Integer approvedBy;

    @Column(name = "rejection_reason")
    private String rejectionReason;

    public enum Status {
        PENDING, APPROVED, REJECTED, CANCELLED
    }
}
