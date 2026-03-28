package com.example.file_creation_service.controller;

import com.example.file_creation_service.dto.MTPaymentDto;
import com.example.file_creation_service.service.impl.MTPaymentImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/file-generator")
public class FileCreationServiceController {

        private final MTPaymentImpl fileService;

        public FileCreationServiceController(MTPaymentImpl fileService) {
            this.fileService = fileService;
        }

        @PostMapping
        public ResponseEntity<String> generateFile(@RequestBody MTPaymentDto dto) {

            String result = fileService.generateFile(dto);

            return ResponseEntity.ok(result);
        }

}
