package com.example.demo.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductDTO {
    private Integer productId;
    private String productName;
    private String productDetail;
    private String category;
    private String productCategory;
    private Double maxRate;
    private Double minRate;
    private Double limitMoney;
    private String status;
}
