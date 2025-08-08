package com.example.demo.repository;

import com.example.demo.entity.LoanDocs;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LoanDocsRepository extends JpaRepository<LoanDocs, Integer> {
    List<LoanDocs> findByApplicationId(Integer applicationId);
}
