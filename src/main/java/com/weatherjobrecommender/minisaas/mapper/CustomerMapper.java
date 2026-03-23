package com.weatherjobrecommender.minisaas.mapper;

import com.weatherjobrecommender.minisaas.entity.CustomerEntity;
import com.weatherjobrecommender.minisaas.model.request.CustomerRequest;
import com.weatherjobrecommender.minisaas.model.response.CustomerResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CustomerMapper {

    CustomerMapper INSTANCE = Mappers.getMapper(CustomerMapper.class);

    @Mapping(target = "id", ignore = true)
    CustomerEntity toEntity(CustomerRequest request);

    CustomerResponse toResponse(CustomerEntity entity);

}
