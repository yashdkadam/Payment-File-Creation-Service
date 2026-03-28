package com.example.payment_file_service;

import com.example.payment_file_service.repository.MTPaymentRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class PaymentFileServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(PaymentFileServiceApplication.class, args);
	}

}
