package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "bank_employee")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BankEmployee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "employee_id")
    private Integer employeeId;

    private String name;

    private String email;

    private String password;

    private String department;

    @Enumerated(EnumType.STRING)
    private Role role;

    private String phone;

    @Enumerated(EnumType.STRING)
    private Status status;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public enum Role {
        MANAGER, STAFF, ADMIN
    }

    public enum Status {
        ACTIVE, INACTIVE
    }
}
