package com.weatherjobrecommender.minisaas.mapper;

import com.weatherjobrecommender.minisaas.entity.DebtEntity;
import com.weatherjobrecommender.minisaas.model.request.DebtRequest;
import com.weatherjobrecommender.minisaas.model.response.DebtResponse;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DebtMapper {

    DebtMapper INSTANCE = Mappers.getMapper(DebtMapper.class);

    DebtEntity toEntity(DebtRequest request);

    DebtResponse toResponse(DebtEntity entity);

}
