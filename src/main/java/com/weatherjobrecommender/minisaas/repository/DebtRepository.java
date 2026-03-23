package com.weatherjobrecommender.minisaas.repository;

import com.weatherjobrecommender.minisaas.entity.DebtEntity;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DebtRepository extends JpaRepository<DebtEntity, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<DebtEntity> findByIdAndCustomerEntity_BusinessEntity_Id(Long id, Long customerEntityBusinessEntityId);

    @Query("""
        SELECT d FROM DebtEntity d
         WHERE d.status = 'OVERDUE'
         AND d.customerEntity.businessEntity.id = :businessId
    """)
    List<DebtEntity> findOverdueDebts(LocalDate today, Long businessId);

}
