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
@Table(name = "agreement")
public class Agreement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int agreementId;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    private String productName;
    private LocalDate agreementDate;
    private LocalDate expirationDate;

    @Enumerated(EnumType.STRING)
    private AgreementStatus status;

    private String note;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public enum AgreementStatus {
        ACTIVE, INACTIVE, EXPIRED
    }
}
