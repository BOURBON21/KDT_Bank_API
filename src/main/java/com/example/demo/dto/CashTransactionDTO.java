package com.example.demo.dto;

import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CashTransactionDTO {
    private int transactionId;
    private int accountNumber;
    private String transactionType;
    private Double amount;
    private Double balanceAfterTransaction;
    private String note;
    private LocalDateTime transactionDate;
}
