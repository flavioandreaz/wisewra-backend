package com.wisevra.controller;
import com.wisevra.dto.PixPaymentRequest;
import com.wisevra.service.AsaasService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/payments")
public class PaymentController {

    private final AsaasService asaasService;

    @PostMapping("/pix")
    public ResponseEntity<?> createPixPayment(@RequestBody PixPaymentRequest request) { 
        var response = asaasService.createPixPayment(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/pixQrCode/{invoiceId}")
    public ResponseEntity<?> getPixQrCode(@PathVariable String invoiceId) {
        var qrCode = asaasService.getPixQrCode(invoiceId);
        return ResponseEntity.ok(qrCode);
    }

    @GetMapping("/status/{invoiceId}")
    public ResponseEntity<?> getPaymentStatus(@PathVariable String invoiceId) {
        var status = asaasService.getPaymentStatus(invoiceId);
        return ResponseEntity.ok(status);
    }
}
