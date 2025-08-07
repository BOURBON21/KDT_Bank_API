package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "loan_docs")
public class LoanDocs {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int docId;

    @ManyToOne
    @JoinColumn(name = "application_id")
    private LoanApplication application;

    private String filePath;
    private String fileName;
    private String fileType;
    private LocalDateTime uploadDate;
}
