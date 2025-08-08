package com.example.demo.dto;

import lombok.*;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AgreementDTO {
    private Integer agreementId;
    private Integer customerId;
    private String productName;
    private LocalDate agreementDate;
    private LocalDate expirationDate;
    private String status;
    private String note;
}
