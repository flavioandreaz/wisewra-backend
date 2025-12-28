package com.wisevra.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PixPaymentRequest {
    private String customer;
    private Double value;
    private String description;
    private String dueDate;
    private String billingType;
    private String externalReference; //courseId
    // Adicione outros campos conforme necessário para o pagamento PIX
}
