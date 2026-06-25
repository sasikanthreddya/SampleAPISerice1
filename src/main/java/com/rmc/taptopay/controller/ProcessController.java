package com.rmc.taptopay.controller;

import com.rmc.taptopay.dto.ProcessRequest;
import com.rmc.taptopay.dto.ProcessResponse;
import com.rmc.taptopay.service.ProcessService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/taptopay")
public class ProcessController {

    private final ProcessService processService;

    public ProcessController(ProcessService processService) {
        this.processService = processService;
    }

    @PostMapping("/process")
    public ResponseEntity<ProcessResponse> processTransaction(@RequestBody ProcessRequest request) {
        ProcessResponse response = processService.process(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/process/{transactionId}")
    public ResponseEntity<ProcessResponse> getTransaction(@PathVariable String transactionId) {
        return processService.getByTransactionId(transactionId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
