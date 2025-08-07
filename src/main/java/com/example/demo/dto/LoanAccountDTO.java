package com.example.demo.dto;

import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanAccountDTO {
    private String loanId;
    private int customerId;
    private String productName;
    private Double totalAmount;
    private Double repaymentAmount;
    private Double interestRate;
    private LocalDate loanDate;
    private LocalDate maturityDate;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
