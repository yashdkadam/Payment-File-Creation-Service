package com.example.payment_file_service.repository;

import com.example.payment_file_service.entity.MTPayment;
import com.example.payment_file_service.entity.User;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MTPaymentRepository extends JpaRepository<MTPayment, Long> {

    @Transactional
    @Modifying
    void deleteById(Long id);

    List<MTPayment> findByStatus(String status);
}
