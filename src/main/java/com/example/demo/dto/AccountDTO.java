package com.example.demo.dto;

import lombok.*;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AccountDTO {
    private Integer accountNumber;
    private Integer customerId;
    private String productName;
    private Double amount;
    private LocalDate openingDate;
    private LocalDate closingDate;
    private String status;
    private String productType;
}
