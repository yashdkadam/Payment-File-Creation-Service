package com.example.file_creation_service.service;

import com.example.file_creation_service.dto.MTPaymentDto;

public interface IMTPaymentService {
    public String generateFile(MTPaymentDto dto);
}
