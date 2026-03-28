    package com.example.payment_file_service.entity;

    import jakarta.persistence.*;
    import lombok.*;

    import java.math.BigDecimal;
    import java.time.LocalDate;

    @Entity
    @Table(name = "mt_payment")
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public class MTPayment {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        // ================================
        // COMMON HEADER FIELDS
        // ================================

        private String messageType; // MT103 / MT202 / MT202COV

        private String senderBic;   // :52A:
        private String receiverBic; // :57A:

        private String transactionReference; // :20:
        private String relatedReference;     // :21: (optional)

        // ================================
        // VALUE & AMOUNT
        // ================================

        private LocalDate valueDate;   // :32A:
        private String currency;       // :32A:
        private BigDecimal amount;     // :32A:

        // ================================
        // ORDERING / SENDER DETAILS
        // ================================

        private String orderingCustomerName;      // :50K:
        private String orderingCustomerAddress;
        private String orderingCustomerAccount;

        private String orderingInstitution;      // :52A: (MT202)

        // ================================
        // BENEFICIARY DETAILS
        // ================================

        private String beneficiaryCustomerName;  // :59:
        private String beneficiaryCustomerAccount;
        private String beneficiaryCustomerAddress;

        private String beneficiaryInstitution;  // :57A:

        // ================================
        // INTERMEDIARY / CORRESPONDENT
        // ================================

        private String intermediaryInstitution; // :56A:
        private String accountWithInstitution;  // :57A:

        // ================================
        // REMITTANCE / DETAILS
        // ================================

        @Column(length = 2000)
        private String remittanceInformation; // :70:

        private String detailsOfCharges; // :71A: (OUR/SHA/BEN)

        private String senderCharges;    // :71F:
        private String receiverCharges;  // :71G:

        // ================================
        // MT202 / INTERBANK SPECIFIC
        // ================================

        private String senderToReceiverInfo; // :72:

        private String orderingInstitutionBic; // For MT202
        private String beneficiaryInstitutionBic;

        // ================================
        // MT202 COV ADDITIONAL (COVER)
        // ================================

        private String underlyingCustomerName;   // cover payment
        private String underlyingCustomerAccount;
        private String underlyingRemittanceInfo;

        // ================================
        // METADATA
        // ================================

        private LocalDate createdDate;
        private String status; // CREATED / PROCESSED / FAILED
    }
