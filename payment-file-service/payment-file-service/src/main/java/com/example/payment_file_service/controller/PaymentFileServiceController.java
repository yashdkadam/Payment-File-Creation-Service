package com.example.payment_file_service.controller;

import com.example.payment_file_service.dto.MTPaymentDto;
import com.example.payment_file_service.dto.ResponseDto;
import com.example.payment_file_service.service.IMTPaymentService;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/mt-payment", produces = MediaType.APPLICATION_JSON_VALUE)
public class PaymentFileServiceController {

    private final IMTPaymentService service;

    public PaymentFileServiceController(IMTPaymentService service) {
        this.service = service;
    }

    // ================================
    // CREATE
    // ================================
    @PostMapping
    public ResponseEntity<ResponseDto> create(@RequestBody MTPaymentDto dto) {
        service.createMTPayment(dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ResponseDto("201", "MT Payment created successfully"));
    }

    // ================================
    // FETCH ALL / FILTER BY STATUS
    // ================================
    @GetMapping
    public ResponseEntity<ResponseDto> fetchAll(
            @RequestParam(required = false) String status
    ) {
        List<MTPaymentDto> payments;

        if (status != null) {
            payments = service.fetchMTPaymentsByStatus();
        } else {
            payments = service.fetchMTPayments();
        }

        return ResponseEntity.ok(
                new ResponseDto("MT Payments fetched successfully", payments)
        );
    }

    // ================================
    // FETCH BY ID
    // ================================
    @GetMapping("/{id}")
    public ResponseEntity<ResponseDto> fetchById(@PathVariable Long id) {
        MTPaymentDto payment = service.fetchMTPayment(id);

        return ResponseEntity.ok(
                new ResponseDto("MT Payment fetched successfully", payment)
        );
    }

    // ================================
    // UPDATE
    // ================================
    @PatchMapping("/{id}")
    public ResponseEntity<ResponseDto> update(
            @PathVariable Long id,
            @RequestBody MTPaymentDto dto
    ) {
        dto.setId(id); // ensure path id is used
        boolean isUpdated = service.updateMTPayment(dto);

        if (isUpdated) {
            return ResponseEntity.ok(
                    new ResponseDto("200", "MT Payment updated successfully")
            );
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ResponseDto("400", "Update failed"));
        }
    }
}