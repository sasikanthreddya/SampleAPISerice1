package com.rmc.taptopay.dto;

public class ProcessResponse {

    private String transactionId;
    private String status;
    private String message;
    private boolean service2Called;
    private double amount;
    private PaymentGatewayResponse service2Response;

    public ProcessResponse() {}

    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public boolean isService2Called() { return service2Called; }
    public void setService2Called(boolean service2Called) { this.service2Called = service2Called; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public PaymentGatewayResponse getService2Response() { return service2Response; }
    public void setService2Response(PaymentGatewayResponse service2Response) { this.service2Response = service2Response; }
}
