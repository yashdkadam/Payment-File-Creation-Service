package com.example.payment_file_service.mapper;

import com.example.payment_file_service.dto.PaymentRuleDto;
import com.example.payment_file_service.entity.PaymentRule;

public class PaymentRuleMapper {

    // ================================
    // ENTITY -> DTO
    // ================================
    public static PaymentRuleDto toDto(PaymentRule entity) {
        if (entity == null) {
            return null;
        }

        return PaymentRuleDto.builder()
                .ruleId(entity.getRuleId())
                .expression(entity.getExpression())
                .action(entity.getAction())
                .paymentType(entity.getPaymentType())
                .build();
    }

    // ================================
    // DTO -> ENTITY
    // ================================
    public static PaymentRule toEntity(PaymentRuleDto dto) {
        if (dto == null) {
            return null;
        }

        PaymentRule entity = new PaymentRule();
        entity.setRuleId(dto.getRuleId());
        entity.setExpression(dto.getExpression());
        entity.setAction(dto.getAction());
        entity.setPaymentType(dto.getPaymentType());

        return entity;
    }

    // ================================
    // UPDATE EXISTING ENTITY
    // ================================
    public static void updateEntity(PaymentRule entity, PaymentRuleDto dto) {
        if (entity == null || dto == null) {
            return;
        }

        entity.setExpression(dto.getExpression());
        entity.setAction(dto.getAction());
        entity.setPaymentType(dto.getPaymentType());
    }
}