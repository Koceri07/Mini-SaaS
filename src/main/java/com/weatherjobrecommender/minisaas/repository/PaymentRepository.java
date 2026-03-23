package com.weatherjobrecommender.minisaas.repository;

import com.weatherjobrecommender.minisaas.entity.PaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface PaymentRepository extends JpaRepository<PaymentEntity, Long> {

    @Query("SELECT COALESCE(SUM(p.amount), 0) FROM PaymentEntity p WHERE p.debtEntity.id = :debtId")
    BigDecimal sumByDebtId(Long debtId);

    @Query("""
 SELECT COALESCE(SUM(p.amount), 0)
 FROM PaymentEntity p
 WHERE p.debtEntity.customerEntity.businessEntity.id = :businessId
 AND p.paymentDate BETWEEN :from AND :to
""")
    BigDecimal sumByDate(
            LocalDateTime from,
            LocalDateTime to,
            Long businessId
    );

}
