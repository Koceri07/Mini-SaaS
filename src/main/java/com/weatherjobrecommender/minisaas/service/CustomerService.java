package com.weatherjobrecommender.minisaas.service;

import com.weatherjobrecommender.minisaas.mapper.BusinessMapper;
import com.weatherjobrecommender.minisaas.mapper.CustomerMapper;
import com.weatherjobrecommender.minisaas.model.exception.NotFoundException;
import com.weatherjobrecommender.minisaas.model.request.CustomerRequest;
import com.weatherjobrecommender.minisaas.model.response.ApiResponse;
import com.weatherjobrecommender.minisaas.repository.BusinessRepository;
import com.weatherjobrecommender.minisaas.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final BusinessRepository businessRepository;

    public ApiResponse create(CustomerRequest request){
        log.info("Action.create.start for businessEntity {}", request.getId());
        var entity = CustomerMapper.INSTANCE.toEntity(request);

        var businessEntity = businessRepository.findByName(request
                .getBusinessRequest().getName())
                        .orElseThrow(() -> new NotFoundException("Name Not Found"));

        entity.setBusinessEntity(businessEntity);


        customerRepository.save(entity);
        ApiResponse apiResponse = new ApiResponse(entity);
        log.info("Action.create.end for businessEntity {}", request.getId());
        return apiResponse;
    }

    @Cacheable(value = "customers", key = "#id")
    public ApiResponse getById(Long id){
        log.info("Action.getById.start for id {}", id);
        var entity = customerRepository.findById(id)
                        .orElseThrow(() -> new NotFoundException("Id Not Found"));
        var response = CustomerMapper.INSTANCE.toResponse(entity);
        ApiResponse apiResponse = new ApiResponse(response);
        log.info("Action.getById.end for id {}", id);
        return apiResponse;
    }

    public ApiResponse getAll(){
        log.info("Action.getAll.start");
        var response = customerRepository.findAll().stream()
                        .map(CustomerMapper.INSTANCE::toResponse)
                                .toList();
        ApiResponse apiResponse = new ApiResponse(response);
        log.info("Action.getAll.end");
        return apiResponse;
    }

    public ApiResponse softDeleteById(Long id){
        log.info("Action.softDeleteById.start for id {}", id);
        var entity = customerRepository.findById(id)
                        .orElseThrow(() -> new NotFoundException("IdNot Found"));
        entity.setActive(false);
        customerRepository.save(entity);
        ApiResponse apiResponse = new ApiResponse("Ok");
        log.info("Action.softDeleteById.end for id {}", id);
        return apiResponse;
    }

    public ApiResponse hardDeleteById(Long id){
        log.info("Action.hardDeleteById.start for id {}", id);
        customerRepository.deleteById(id);
        ApiResponse apiResponse = new ApiResponse("Ok");
        log.info("Action.hardDeleteById.end for id {}", id);
        return apiResponse;
    }



}
