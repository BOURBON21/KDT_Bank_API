package com.example.demo.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TransferDTO {
    private Integer fromAccount;
    private Integer toAccount;
    private Double amount;
}
