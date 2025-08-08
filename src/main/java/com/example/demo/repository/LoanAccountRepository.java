package com.example.demo.repository;

import com.example.demo.entity.LoanAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LoanAccountRepository extends JpaRepository<LoanAccount, String> {
    List<LoanAccount> findByCustomerId(Integer customerId);
}
