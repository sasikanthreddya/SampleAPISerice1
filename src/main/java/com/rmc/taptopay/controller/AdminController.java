package com.rmc.taptopay.controller;

import com.rmc.taptopay.service.PaymentGatewayClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final PaymentGatewayClient paymentGatewayClient;

    public AdminController(PaymentGatewayClient paymentGatewayClient) {
        this.paymentGatewayClient = paymentGatewayClient;
    }

    @PostMapping("/service2-url")
    public ResponseEntity<Map<String, String>> setPaymentGatewayUrl(@RequestParam String url) {
        paymentGatewayClient.setPaymentGatewayBaseUrl(url);
        return ResponseEntity.ok(Map.of("paymentGatewayBaseUrl", url));
    }

    @GetMapping("/service2-url")
    public ResponseEntity<Map<String, String>> getPaymentGatewayUrl() {
        return ResponseEntity.ok(Map.of("paymentGatewayBaseUrl", paymentGatewayClient.getPaymentGatewayBaseUrl()));
    }
}
