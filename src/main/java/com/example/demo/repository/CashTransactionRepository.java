package com.example.demo.repository;

import com.example.demo.entity.CashTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CashTransactionRepository extends JpaRepository<CashTransaction, Integer> {
    List<CashTransaction> findByAccount_AccountNumber(Integer accountNumber);
}
