package com.example.demo.dto;

import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductDTO {
    private int productId;
    private String productName;
    private String productDetail;
    private String category;
    private String productCategory;
    private Double maxRate;
    private Double minRate;
    private Double limitmoney;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
