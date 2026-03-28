package com.example.payment_file_service.service.impl;

import com.example.payment_file_service.dto.MTPaymentDto;
import com.example.payment_file_service.entity.MTPayment;
import com.example.payment_file_service.mapper.MTPaymentMapper;
import com.example.payment_file_service.repository.MTPaymentRepository;
import com.example.payment_file_service.service.impl.MTPaymentImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class PaymentProcessorServiceImpl {

    private final MTPaymentRepository repository;
    private final MTPaymentImpl mtPaymentService;

    private final HttpClient client = HttpClient.newHttpClient();

    // ✅ FIX: Support LocalDate
    private final ObjectMapper mapper = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

    // ✅ Configurable file path
    @Value("${file.output.path}")
    private String outputDir;

    public PaymentProcessorServiceImpl(MTPaymentRepository repository,
                                       MTPaymentImpl mtPaymentService) {
        this.repository = repository;
        this.mtPaymentService = mtPaymentService;
    }

    // ================================
    // FILE SAVE METHOD
    // ================================
    public void saveFile(String content, Long id) {

        try {
            // Ensure directory exists
            Path dirPath = Paths.get(outputDir);
            if (!Files.exists(dirPath)) {
                Files.createDirectories(dirPath);
            }

            // Generate filename with milliseconds
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS");
            String timestamp = LocalDateTime.now().format(formatter);

            String fileName = "MT_" + id + "_" + timestamp + ".txt";

            Path filePath = dirPath.resolve(fileName);

            Files.writeString(filePath, content);

            System.out.println("File saved at: " + filePath.toAbsolutePath());

        } catch (IOException e) {
            System.err.println("Error creating file: " + e.getMessage());
        }
    }

    // ================================
    // SCHEDULER
    // ================================
    @Scheduled(fixedDelay = 10000)
    public void processPayments() {

        try {
            // STEP 1: FETCH FROM DB
            List<MTPayment> payments = repository.findByStatus("N");

            if (payments.isEmpty()) {
                System.out.println("No payments found");
                return;
            }

            // STEP 2: PROCESS EACH PAYMENT
            for (MTPayment payment : payments) {

                Long id = payment.getId();

                // Convert Entity → DTO
                MTPaymentDto dto = MTPaymentMapper.toDto(payment);

                // STEP 3: MARK AS PROCESSING (P)
                dto.setStatus("P");
                mtPaymentService.updateMTPayment(dto);

                try {
                    // STEP 4: CALL FILE GENERATOR
                    String paymentJson = mapper.writeValueAsString(dto);

                    HttpRequest postRequest = HttpRequest.newBuilder()
                            .uri(URI.create("http://localhost:8082/api/file-generator"))
                            .header("Content-Type", "application/json")
                            .POST(HttpRequest.BodyPublishers.ofString(paymentJson))
                            .build();

                    HttpResponse<String> postResponse =
                            client.send(postRequest, HttpResponse.BodyHandlers.ofString());

                    // STEP 5: HANDLE RESPONSE
                    if (postResponse.statusCode() == 200) {

                        // ✅ Save file locally
                        saveFile(postResponse.body(), id);

                        dto.setStatus("C");
                    } else {
                        dto.setStatus("F");
                    }

                } catch (Exception ex) {
                    ex.printStackTrace();
                    dto.setStatus("F");
                }

                // STEP 6: UPDATE FINAL STATUS
                mtPaymentService.updateMTPayment(dto);

                System.out.println("Processed ID: " + id);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}