package com.weatherjobrecommender.minisaas.mapper;

import com.weatherjobrecommender.minisaas.entity.PaymentEntity;
import com.weatherjobrecommender.minisaas.model.request.CreatePaymentRequest;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface PaymentMapper {

    PaymentMapper INSTANCE = Mappers.getMapper(PaymentMapper.class);

    PaymentEntity toEntity(CreatePaymentRequest request);
}
