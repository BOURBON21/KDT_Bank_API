package com.example.demo.dto;

import lombok.*;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CashTransactionDTO {
    private Integer transactionId;
    private Integer accountNumber;
    private String transactionType; // "입금", "출금", "이체"
    private Double amount;
    private Double balanceAfterTransaction;
    private String note;
    private LocalDateTime transactionDate;
}
