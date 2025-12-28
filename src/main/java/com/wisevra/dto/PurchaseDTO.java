package com.wisevra.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class PurchaseDTO {
    private Long id;
    private String userId;
    private String courseId;
    private Double amount;
    private LocalDateTime purchaseDate;
}
