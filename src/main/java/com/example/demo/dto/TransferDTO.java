package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransferDTO {
    private int fromAccountId;  // 송금하는 계좌 ID
    private int toAccountId;    // 받는 계좌 ID
    private int amount;         // 이체 금액
}
