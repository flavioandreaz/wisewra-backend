package com.wisevra.dto;


import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AsaasCustomerRequest {
    private String name;
    private String email;
    private String cpfCnpj;
    private String postalCode;
    private String addressNumber;
}
