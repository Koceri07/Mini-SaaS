package com.weatherjobrecommender.minisaas.model.request;

import com.weatherjobrecommender.minisaas.entity.DebtEntity;
import com.weatherjobrecommender.minisaas.model.enums.Method;
import jakarta.annotation.Nullable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import jdk.jfr.DataAmount;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreatePaymentRequest {

    private Long id;

    private DebtRequest debtRequest;

    @Nullable
    private BigDecimal amount;

    @Nullable
    private LocalDateTime paymentDate;

    private Method method;

    @CreationTimestamp
    private LocalDateTime createAt;

}
