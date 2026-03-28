package com.example.file_creation_service.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MTPaymentDto {

    private Long id;

    // ================================
    // COMMON HEADER FIELDS
    // ================================

    private String messageType;

    private String senderBic;
    private String receiverBic;

    private String transactionReference;
    private String relatedReference;

    // ================================
    // VALUE & AMOUNT
    // ================================

    private LocalDate valueDate;
    private String currency;
    private BigDecimal amount;

    // ================================
    // ORDERING / SENDER DETAILS
    // ================================

    private String orderingCustomerName;
    private String orderingCustomerAddress;
    private String orderingCustomerAccount;

    private String orderingInstitution;

    // ================================
    // BENEFICIARY DETAILS
    // ================================

    private String beneficiaryCustomerName;
    private String beneficiaryCustomerAccount;
    private String beneficiaryCustomerAddress;

    private String beneficiaryInstitution;

    // ================================
    // INTERMEDIARY / CORRESPONDENT
    // ================================

    private String intermediaryInstitution;
    private String accountWithInstitution;

    // ================================
    // REMITTANCE / DETAILS
    // ================================

    private String remittanceInformation;

    private String detailsOfCharges;

    private String senderCharges;
    private String receiverCharges;

    // ================================
    // MT202 / INTERBANK SPECIFIC
    // ================================

    private String senderToReceiverInfo;

    private String orderingInstitutionBic;
    private String beneficiaryInstitutionBic;

    // ================================
    // MT202 COV ADDITIONAL
    // ================================

    private String underlyingCustomerName;
    private String underlyingCustomerAccount;
    private String underlyingRemittanceInfo;

    // ================================
    // METADATA
    // ================================

    private LocalDate createdDate;
    private String status;
}