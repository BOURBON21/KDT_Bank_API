package com.example.demo.repository;

import com.example.demo.entity.LoanDocs;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanDocsRepository extends JpaRepository<LoanDocs, Integer> {
}
