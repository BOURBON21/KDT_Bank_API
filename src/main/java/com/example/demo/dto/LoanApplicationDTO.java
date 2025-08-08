package com.example.demo.dto;

import lombok.*;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoanApplicationDTO {
    private Integer applicationId;
    private Integer customerId;
    private String productName;
    private Double requestedAmount;
    private String status;
    private LocalDateTime applicationDate;
    private LocalDateTime approvalDate;
    private Integer approvedBy;
    private String rejectionReason;
}
