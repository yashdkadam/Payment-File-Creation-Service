package com.example.payment_file_service.service;

import com.example.payment_file_service.dto.MTPaymentDto;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

public interface IMTPaymentService {
    void createMTPayment(MTPaymentDto mtPaymentDto);

    List<MTPaymentDto> fetchMTPayments();

    List<MTPaymentDto> fetchMTPaymentsByStatus();

    MTPaymentDto fetchMTPayment(Long id);

    boolean updateMTPayment(MTPaymentDto mtPaymentDto);
}
