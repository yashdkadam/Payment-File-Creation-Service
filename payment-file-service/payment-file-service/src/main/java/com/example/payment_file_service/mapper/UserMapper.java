package com.example.payment_file_service.mapper;

import com.example.payment_file_service.dto.UserDto;
import com.example.payment_file_service.entity.User;

public class UserMapper {

    // ================================
    // ENTITY -> DTO
    // ================================
    public static UserDto toDto(User entity) {
        if (entity == null) {
            return null;
        }

        return UserDto.builder()
                .userId(entity.getUserId())
                .passwordHash(entity.getPasswordHash())
                .build();
    }

    // ================================
    // DTO -> ENTITY
    // ================================
    public static User toEntity(UserDto dto) {
        if (dto == null) {
            return null;
        }

        User entity = new User();
        entity.setUserId(dto.getUserId());
        entity.setPasswordHash(dto.getPasswordHash());
        return entity;
    }

    // ================================
    // UPDATE EXISTING ENTITY
    // ================================
    public static void updateEntity(User entity, UserDto dto) {
        if (entity == null || dto == null) {
            return;
        }

        entity.setPasswordHash(dto.getPasswordHash());
    }
}