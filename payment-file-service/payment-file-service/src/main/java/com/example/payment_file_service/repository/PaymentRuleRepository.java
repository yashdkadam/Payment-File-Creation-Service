package com.example.payment_file_service.repository;

import com.example.payment_file_service.entity.PaymentRule;
import com.example.payment_file_service.entity.User;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PaymentRuleRepository extends JpaRepository<PaymentRule, Long> {

    @Transactional
    @Modifying
    void deleteByRuleId(Long ruleId);
}
