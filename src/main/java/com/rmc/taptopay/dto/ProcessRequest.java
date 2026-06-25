package com.rmc.taptopay.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ProcessRequest {

    private String transactionId;
    private double amount;
    private boolean invokeService2;

    public ProcessRequest() {}

    public ProcessRequest(String transactionId, double amount, boolean invokeService2) {
        this.transactionId = transactionId;
        this.amount = amount;
        this.invokeService2 = invokeService2;
    }

    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    @JsonProperty("invokeService2")
    public boolean isInvokeService2() { return invokeService2; }
    public void setInvokeService2(boolean invokeService2) { this.invokeService2 = invokeService2; }
}
