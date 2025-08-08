package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BankEmployeeDTO {

    private Integer employeeId;      // 직원 ID (조회 시 사용)
    private String name;             // 직원 이름
    private String email;            // 이메일
    private String password;         // 비밀번호 (등록/수정 시 필요)
    private String department;       // 부서
    private String role;             // MANAGER, STAFF, ADMIN
    private String phone;            // 전화번호
    private String status;           // ACTIVE, INACTIVE
    private LocalDateTime createdAt; // 생성일 (조회 전용)
    private LocalDateTime updatedAt; // 수정일 (조회 전용)
}
