package com.example.payment_file_service.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BankMappingDto {

    private Long bankId;
    private String bankName;
    private String fileFormat;
}