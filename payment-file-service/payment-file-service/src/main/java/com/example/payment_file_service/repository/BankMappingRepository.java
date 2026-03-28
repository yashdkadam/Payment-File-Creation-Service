package com.example.payment_file_service.repository;

import com.example.payment_file_service.entity.BankMapping;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;

@Repository
public interface BankMappingRepository extends JpaRepository<BankMapping, Long> {

    @Transactional
    @Modifying
    void deleteByBankId(Long bankId);
}