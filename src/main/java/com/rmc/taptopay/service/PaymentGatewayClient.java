package com.rmc.taptopay.service;

import com.rmc.taptopay.dto.PaymentGatewayResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Component
public class PaymentGatewayClient {

    private final RestTemplate restTemplate;

    @Value("${paymentgateway.base-url}")
    private volatile String paymentGatewayBaseUrl;

    public PaymentGatewayClient() {
        this.restTemplate = new RestTemplate();
    }

    public void setPaymentGatewayBaseUrl(String url) {
        this.paymentGatewayBaseUrl = url;
    }

    public String getPaymentGatewayBaseUrl() {
        return paymentGatewayBaseUrl;
    }

    public PaymentGatewayResponse callPayment(String transactionId, double amount) {
        String url = paymentGatewayBaseUrl + "/api/paymentgateway/payment";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("transactionId", transactionId);
        requestBody.put("amount", amount);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<PaymentGatewayResponse> response =
                restTemplate.postForEntity(url, entity, PaymentGatewayResponse.class);

        return response.getBody();
    }
}
