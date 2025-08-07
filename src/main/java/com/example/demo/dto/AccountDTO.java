package com.example.demo.dto;

import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountDTO {
    private int accountNumber;
    private int customerId;
    private String productName;
    private Double amount;
    private LocalDate openingDate;
    private LocalDate closingDate;
    private String status;
    private String productType;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
