
package com.wisevra.service;

import com.wisevra.dto.AsaasCustomerRequest;
import com.wisevra.response.AsaasCustomerResponse;
import com.wisevra.dto.PixPaymentRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;


@Service
@RequiredArgsConstructor
public class AsaasService {

    private final WebClient webClient;

    @Value("${asaas.token}")
    private String asaasToken;

    public Mono<AsaasCustomerResponse> createCustomer(AsaasCustomerRequest request) {
        return webClient.post()
            .uri("/customers")
            .header("access_token", asaasToken)
            .bodyValue(request)
            .retrieve()
            .bodyToMono(AsaasCustomerResponse.class);
    }

   public Mono<Object> createPixPayment(PixPaymentRequest request) {
        System.out.println("[AsaasService] Enviando payload para Asaas: " + request);
        return webClient.post()
            .uri("/payments")
            .header("access_token", asaasToken)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(request)
            .retrieve()
            .onStatus(
                status -> status.is4xxClientError() || status.is5xxServerError(),
                clientResponse -> clientResponse.bodyToMono(String.class).flatMap(body -> {
                    System.err.println("[AsaasService] Corpo do erro do Asaas: " + body);
                    return Mono.error(new RuntimeException(body));
                })
            )
            .bodyToMono(Object.class)
            .doOnError(error -> {
                System.err.println("[AsaasService] Erro ao criar pagamento PIX: " + error.getMessage());
            });
    }

    public Mono<String> getAsaasStatus() {
        return webClient.get()
            .uri("/customers?limit=1") // endpoint seguro para teste
            .header("access_token", asaasToken)
            .retrieve()
            .bodyToMono(String.class)
            .doOnNext(body -> System.out.println("[AsaasService] Conectividade OK: " + body))
            .doOnError(error -> System.err.println("[AsaasService] Erro de conectividade: " + error.getMessage()));
    }

    public Mono<String> getPixQrCode(String invoiceId) {
        System.out.println("[AsaasService] Buscando QR Code PIX para invoiceId: " + invoiceId);
        return webClient.get()
            .uri("/payments/{id}/pixQrCode", invoiceId)
            .header("access_token", asaasToken)
            .retrieve()
            .bodyToMono(String.class)
            .doOnNext(body -> System.out.println("[AsaasService] QR Code PIX retornado: " + body))
            .doOnError(error -> System.err.println("[AsaasService] Erro ao buscar QR Code PIX: " + error.getMessage()));
    }

    public Mono<String> getPaymentStatus(String invoiceId) {
        System.out.println("[AsaasService] Buscando status do pagamento para invoiceId: " + invoiceId);
        return webClient.get()
            .uri("/payments/{id}", invoiceId)
            .header("access_token", asaasToken)
            .retrieve()
            .bodyToMono(String.class)
            .doOnNext(body -> System.out.println("[AsaasService] Status do pagamento retornado: " + body))
            .doOnError(error -> System.err.println("[AsaasService] Erro ao buscar status do pagamento: " + error.getMessage()));
    }
}
