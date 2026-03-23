package com.weatherjobrecommender.minisaas.service;

import com.weatherjobrecommender.minisaas.mapper.UserMapper;
import com.weatherjobrecommender.minisaas.model.exception.NotFoundException;
import com.weatherjobrecommender.minisaas.model.request.UserRequest;
import com.weatherjobrecommender.minisaas.model.response.ApiResponse;
import com.weatherjobrecommender.minisaas.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public ApiResponse create(UserRequest request){
        log.info("Action.create.start for id {}", request.getId());
        var entity = UserMapper.INSTANCE.toEntity(request);
        userRepository.save(entity);
        ApiResponse apiResponse = new ApiResponse(entity);
        log.info("Action.create.end for id {}", request.getId());
        return apiResponse;
    }

    @Cacheable(value = "users", key = "#id")
    public ApiResponse getById(Long id){
        log.info("Action.getById.start for id {}",id);
        var entity = userRepository.findById(id)
                        .orElseThrow(() -> new NotFoundException("Id Not Found"));
        var response = UserMapper.INSTANCE.toResponse(entity);
        ApiResponse apiResponse = new ApiResponse(response);
        log.info("Action.getById.end for id {}",id);
        return apiResponse;
    }

    public ApiResponse getAll(){
        log.info("Action.getAll.start");
        var response = userRepository.findAll()
                        .stream()
                                .map(UserMapper.INSTANCE::toResponse)
                                        .toList();
        ApiResponse apiResponse = new ApiResponse(response);
        log.info("Action.getAll.end");
        return apiResponse;
    }

    public ApiResponse softDeleteById(Long id){
        log.info("Action.softDeleteById.start for id {}", id);
        var entity = userRepository.findById(id)
                        .orElseThrow(() -> new NotFoundException("Id Not Found"));
        entity.setActive(false);
        userRepository.save(entity);
        ApiResponse apiResponse = new ApiResponse("Ok");
        log.info("Action.softDeleteById.end for id {}", id);
        return apiResponse;
    }

    public ApiResponse hardDeleteById(Long id){
        log.info("Action.hardDeleteById.start for id {}", id);
        userRepository.deleteById(id);
        ApiResponse apiResponse = new ApiResponse("Ok");
        log.info("Action.hardDeleteById.end for id {}", id);
        return apiResponse;
    }

}
