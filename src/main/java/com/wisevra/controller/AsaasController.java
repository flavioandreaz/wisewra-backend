package com.wisevra.controller;

import com.wisevra.dto.AsaasCustomerRequest;
import com.wisevra.response.AsaasCustomerResponse;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.ResponseEntity;
import reactor.core.publisher.Mono;
import com.wisevra.service.AsaasService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Slf4j
@RestController
@RequestMapping("/api/v1/asaas")
public class AsaasController {

    private final AsaasService asaasService;

   

    @PostMapping("/customers")
    public Mono<ResponseEntity<AsaasCustomerResponse>> createCustomer(@RequestBody AsaasCustomerRequest request) {
        return asaasService.createCustomer(request)
            .map(ResponseEntity::ok);
    }

    @GetMapping("/ping")
    public Mono<String> pingAsaas() {
        return asaasService.getAsaasStatus();
    }
}
