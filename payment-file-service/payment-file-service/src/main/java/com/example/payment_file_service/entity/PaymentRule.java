package com.example.payment_file_service.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "PaymentRules")
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class PaymentRule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ruleId;
    private String expression;
    private String action;
    private String paymentType;
}
