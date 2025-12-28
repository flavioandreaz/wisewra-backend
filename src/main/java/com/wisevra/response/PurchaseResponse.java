package com.wisevra.response;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class PurchaseResponse implements Serializable{
    private Long id;
    private String userId;
    private String courseId;
    private Double amount;
    private LocalDateTime purchaseDate;
    // outros campos conforme necessário
}
