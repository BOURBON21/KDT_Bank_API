package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "loan_application")
public class LoanApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int applicationId;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    private String productName;
    private Double requestedAmount;

    @Enumerated(EnumType.STRING)
    private ApplicationStatus status;

    private LocalDateTime applicationDate;
    private LocalDateTime approvalDate;

    @ManyToOne
    @JoinColumn(name = "approved_by")
    private BankEmployee approvedBy;

    private String rejectionReason;

    public enum ApplicationStatus {
        PENDING, APPROVED, REJECTED, CANCELLED
    }
}
