package com.example.demo.repository;

import com.example.demo.entity.Agreement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AgreementRepository extends JpaRepository<Agreement, Integer> {
    List<Agreement> findByCustomerId(Integer customerId);
}
