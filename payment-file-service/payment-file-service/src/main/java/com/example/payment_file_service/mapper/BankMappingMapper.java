package com.example.payment_file_service.mapper;

import com.example.payment_file_service.dto.BankMappingDto;
import com.example.payment_file_service.entity.BankMapping;

public class BankMappingMapper {

    // Convert Entity -> DTO
    public static BankMappingDto toDto(BankMapping entity) {
        if (entity == null) {
            return null;
        }

        return BankMappingDto.builder()
                .bankId(entity.getBankId())
                .bankName(entity.getBankName())
                .fileFormat(entity.getFileFormat())
                .build();
    }

    // Convert DTO -> Entity
    public static BankMapping toEntity(BankMappingDto dto) {
        if (dto == null) {
            return null;
        }

        BankMapping entity = new BankMapping();
        entity.setBankId(dto.getBankId());
        entity.setBankName(dto.getBankName());
        entity.setFileFormat(dto.getFileFormat());

        return entity;
    }
}