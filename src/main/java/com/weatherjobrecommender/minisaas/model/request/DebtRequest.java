package com.weatherjobrecommender.minisaas.model.request;

import com.weatherjobrecommender.minisaas.entity.CustomerEntity;
import com.weatherjobrecommender.minisaas.model.enums.Status;
import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DebtRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private CustomerRequest customerRequest;

    @Nullable
    private BigDecimal amount;

    @Nullable
    private LocalDate dueDate;

    private Status status;

    @Nullable
    @Size(min = 3, max = 64)
    private String description;


}
