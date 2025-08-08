package com.example.demo.dto;

import lombok.*;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoanDocsDTO {
    private Integer docId;
    private Integer applicationId;
    private String filePath;
    private String fileName;
    private String fileType;
    private LocalDateTime uploadDate;
}
