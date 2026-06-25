package com.rmc.taptopay.service;

import com.rmc.taptopay.dto.PaymentGatewayResponse;
import com.rmc.taptopay.dto.ProcessRequest;
import com.rmc.taptopay.dto.ProcessResponse;
import com.rmc.taptopay.repository.ProcessRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProcessService {

    private final ProcessRepository processRepository;
    private final PaymentGatewayClient paymentGatewayClient;

    public ProcessService(ProcessRepository processRepository, PaymentGatewayClient paymentGatewayClient) {
        this.processRepository = processRepository;
        this.paymentGatewayClient = paymentGatewayClient;
    }

    public ProcessResponse process(ProcessRequest request) {
        ProcessResponse response = new ProcessResponse();
        response.setTransactionId(request.getTransactionId());
        response.setAmount(request.getAmount());

        if (request.isInvokeService2()) {
            PaymentGatewayResponse pgResponse = paymentGatewayClient.callPayment(
                    request.getTransactionId(), request.getAmount());

            response.setService2Called(true);
            response.setService2Response(pgResponse);
            response.setStatus("SUCCESS");
            response.setMessage("Processed by TapToPayService after calling PaymentGatewayService");
        } else {
            response.setService2Called(false);
            response.setStatus("SUCCESS");
            response.setMessage("Processed by TapToPayService without calling PaymentGatewayService");
        }

        processRepository.save(request.getTransactionId(), response);
        return response;
    }

    public Optional<ProcessResponse> getByTransactionId(String transactionId) {
        return processRepository.findByTransactionId(transactionId);
    }
}
