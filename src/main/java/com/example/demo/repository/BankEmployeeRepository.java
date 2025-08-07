package com.example.demo.repository;

import com.example.demo.entity.BankEmployee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankEmployeeRepository extends JpaRepository<BankEmployee, Integer> {
}
