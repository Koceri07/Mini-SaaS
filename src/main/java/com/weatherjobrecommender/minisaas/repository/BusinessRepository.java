package com.weatherjobrecommender.minisaas.repository;

import com.weatherjobrecommender.minisaas.entity.BusinessEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BusinessRepository extends JpaRepository<BusinessEntity, Long> {

    Optional<BusinessEntity> findByName(String name);

}
