package com.example.payment_file_service.mapper;

import com.example.payment_file_service.dto.MTPaymentDto;
import com.example.payment_file_service.entity.MTPayment;

public class MTPaymentMapper {

    // ================================
    // ENTITY -> DTO
    // ================================
    public static MTPaymentDto toDto(MTPayment entity) {
        if (entity == null) {
            return null;
        }

        return MTPaymentDto.builder()
                .id(entity.getId())

                // Header
                .messageType(entity.getMessageType())
                .senderBic(entity.getSenderBic())
                .receiverBic(entity.getReceiverBic())
                .transactionReference(entity.getTransactionReference())
                .relatedReference(entity.getRelatedReference())

                // Value & Amount
                .valueDate(entity.getValueDate())
                .currency(entity.getCurrency())
                .amount(entity.getAmount())

                // Ordering
                .orderingCustomerName(entity.getOrderingCustomerName())
                .orderingCustomerAddress(entity.getOrderingCustomerAddress())
                .orderingCustomerAccount(entity.getOrderingCustomerAccount())
                .orderingInstitution(entity.getOrderingInstitution())

                // Beneficiary
                .beneficiaryCustomerName(entity.getBeneficiaryCustomerName())
                .beneficiaryCustomerAccount(entity.getBeneficiaryCustomerAccount())
                .beneficiaryCustomerAddress(entity.getBeneficiaryCustomerAddress())
                .beneficiaryInstitution(entity.getBeneficiaryInstitution())

                // Intermediary
                .intermediaryInstitution(entity.getIntermediaryInstitution())
                .accountWithInstitution(entity.getAccountWithInstitution())

                // Remittance
                .remittanceInformation(entity.getRemittanceInformation())
                .detailsOfCharges(entity.getDetailsOfCharges())
                .senderCharges(entity.getSenderCharges())
                .receiverCharges(entity.getReceiverCharges())

                // MT202 specific
                .senderToReceiverInfo(entity.getSenderToReceiverInfo())
                .orderingInstitutionBic(entity.getOrderingInstitutionBic())
                .beneficiaryInstitutionBic(entity.getBeneficiaryInstitutionBic())

                // MT202 COV
                .underlyingCustomerName(entity.getUnderlyingCustomerName())
                .underlyingCustomerAccount(entity.getUnderlyingCustomerAccount())
                .underlyingRemittanceInfo(entity.getUnderlyingRemittanceInfo())

                // Metadata
                .createdDate(entity.getCreatedDate())
                .status(entity.getStatus())

                .build();
    }

    // ================================
    // DTO -> ENTITY
    // ================================
    public static MTPayment toEntity(MTPaymentDto dto) {
        if (dto == null) {
            return null;
        }

        MTPayment entity = new MTPayment();

        entity.setId(dto.getId());

        // Header
        entity.setMessageType(dto.getMessageType());
        entity.setSenderBic(dto.getSenderBic());
        entity.setReceiverBic(dto.getReceiverBic());
        entity.setTransactionReference(dto.getTransactionReference());
        entity.setRelatedReference(dto.getRelatedReference());

        // Value & Amount
        entity.setValueDate(dto.getValueDate());
        entity.setCurrency(dto.getCurrency());
        entity.setAmount(dto.getAmount());

        // Ordering
        entity.setOrderingCustomerName(dto.getOrderingCustomerName());
        entity.setOrderingCustomerAddress(dto.getOrderingCustomerAddress());
        entity.setOrderingCustomerAccount(dto.getOrderingCustomerAccount());
        entity.setOrderingInstitution(dto.getOrderingInstitution());

        // Beneficiary
        entity.setBeneficiaryCustomerName(dto.getBeneficiaryCustomerName());
        entity.setBeneficiaryCustomerAccount(dto.getBeneficiaryCustomerAccount());
        entity.setBeneficiaryCustomerAddress(dto.getBeneficiaryCustomerAddress());
        entity.setBeneficiaryInstitution(dto.getBeneficiaryInstitution());

        // Intermediary
        entity.setIntermediaryInstitution(dto.getIntermediaryInstitution());
        entity.setAccountWithInstitution(dto.getAccountWithInstitution());

        // Remittance
        entity.setRemittanceInformation(dto.getRemittanceInformation());
        entity.setDetailsOfCharges(dto.getDetailsOfCharges());
        entity.setSenderCharges(dto.getSenderCharges());
        entity.setReceiverCharges(dto.getReceiverCharges());

        // MT202 specific
        entity.setSenderToReceiverInfo(dto.getSenderToReceiverInfo());
        entity.setOrderingInstitutionBic(dto.getOrderingInstitutionBic());
        entity.setBeneficiaryInstitutionBic(dto.getBeneficiaryInstitutionBic());

        // MT202 COV
        entity.setUnderlyingCustomerName(dto.getUnderlyingCustomerName());
        entity.setUnderlyingCustomerAccount(dto.getUnderlyingCustomerAccount());
        entity.setUnderlyingRemittanceInfo(dto.getUnderlyingRemittanceInfo());

        // Metadata
        entity.setCreatedDate(dto.getCreatedDate());
        entity.setStatus(dto.getStatus());

        return entity;
    }
}