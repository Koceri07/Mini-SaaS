package com.weatherjobrecommender.minisaas.mapper;

import com.weatherjobrecommender.minisaas.entity.BusinessEntity;
import com.weatherjobrecommender.minisaas.model.request.BusinessRequest;
import com.weatherjobrecommender.minisaas.model.response.BusinessResponse;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface BusinessMapper {

    BusinessMapper INSTANCE = Mappers.getMapper(BusinessMapper.class);

    BusinessEntity toEntity(BusinessRequest businessRequest);

    BusinessRequest toRequest(BusinessEntity entity);

    BusinessResponse toResponse(BusinessEntity E);

}
