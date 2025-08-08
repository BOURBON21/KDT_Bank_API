package com.example.demo.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CustomerDTO {
    private Integer id;
    private String name;
    private String email;
    private String phone;
    private String residentNumber;
    private String address;
    private String status;

}

