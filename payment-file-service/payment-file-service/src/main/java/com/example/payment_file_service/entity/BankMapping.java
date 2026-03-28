package com.example.payment_file_service.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "BankMapping")
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class BankMapping {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long bankId;
    private String bankName;
    private String fileFormat;
}
