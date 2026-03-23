package com.weatherjobrecommender.minisaas.repository;

import com.weatherjobrecommender.minisaas.entity.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<CustomerEntity, Long> {

    Optional<CustomerEntity> findByFullNameAndPhone(String fullName, String phone);
}
