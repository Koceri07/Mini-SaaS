package com.weatherjobrecommender.minisaas.mapper;

import com.weatherjobrecommender.minisaas.entity.UserEntity;
import com.weatherjobrecommender.minisaas.model.request.UserRequest;
import com.weatherjobrecommender.minisaas.model.response.UserResponse;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UserMapper {

    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    UserEntity toEntity(UserRequest request);

    UserResponse toResponse(UserEntity entity);

}
