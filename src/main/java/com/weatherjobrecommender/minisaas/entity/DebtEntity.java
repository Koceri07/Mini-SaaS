package com.weatherjobrecommender.minisaas.entity;

import com.weatherjobrecommender.minisaas.model.enums.Status;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "debts")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DebtEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private CustomerEntity customerEntity;

    private BigDecimal amount;

    private LocalDate dueDate;

    @Enumerated(value = EnumType.STRING)
    private Status status;

    private String description;

    @CreationTimestamp
    private LocalDateTime createAt;

}
