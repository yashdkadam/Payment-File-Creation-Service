package com.example.payment_file_service.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentRuleDto {

    private Long ruleId;
    private String expression;
    private String action;
    private String paymentType;
}