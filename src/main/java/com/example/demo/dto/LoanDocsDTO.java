package com.example.demo.dto;

import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanDocsDTO {
    private int docId;
    private int applicationId;
    private String filePath;
    private String fileName;
    private String fileType;
    private LocalDateTime uploadDate;
}
