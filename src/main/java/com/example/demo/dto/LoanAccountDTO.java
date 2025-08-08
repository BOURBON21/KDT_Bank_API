package com.example.demo.dto;

import lombok.*;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoanAccountDTO {
    private String loanId;
    private Integer customerId;
    private String productName;
    private Double totalAmount;
    private Double repaymentAmount;
    private Double interestRate;
    private LocalDate loanDate;
    private LocalDate maturityDate;
    private String status;
}
