package com.rmc.taptopay.repository;

import com.rmc.taptopay.dto.ProcessResponse;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class ProcessRepository {

    private final Map<String, ProcessResponse> store = new ConcurrentHashMap<>();

    public void save(String transactionId, ProcessResponse response) {
        store.put(transactionId, response);
    }

    public Optional<ProcessResponse> findByTransactionId(String transactionId) {
        return Optional.ofNullable(store.get(transactionId));
    }
}
