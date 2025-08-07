package com.example.demo.dto;

import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanApplicationDTO {
    private int applicationId;
    private int customerId;
    private String productName;
    private Double requestedAmount;
    private String status;
    private LocalDateTime applicationDate;
    private LocalDateTime approvalDate;
    private Integer approvedBy;
    private String rejectionReason;
}
