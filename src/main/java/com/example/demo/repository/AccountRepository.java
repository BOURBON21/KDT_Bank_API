package com.example.demo.repository;

import com.example.demo.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AccountRepository extends JpaRepository<Account, Integer> {
    // customer.id 로 탐색
    List<Account> findByCustomer_Id(Integer customerId);
}
