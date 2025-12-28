package com.wisevra.response;

import java.io.Serializable;

import lombok.Data;

@Data
public class PaymentResponse implements Serializable{
    private String id;
    private Double value;
    // Adicione outros campos conforme resposta da API Asaas
}
