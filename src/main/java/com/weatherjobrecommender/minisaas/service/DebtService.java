package com.weatherjobrecommender.minisaas.service;

import com.weatherjobrecommender.minisaas.entity.CustomerEntity;
import com.weatherjobrecommender.minisaas.mapper.DebtMapper;
import com.weatherjobrecommender.minisaas.model.enums.Status;
import com.weatherjobrecommender.minisaas.model.exception.BusinessException;
import com.weatherjobrecommender.minisaas.model.exception.NotFoundException;
import com.weatherjobrecommender.minisaas.model.request.DebtRequest;
import com.weatherjobrecommender.minisaas.model.response.ApiResponse;
import com.weatherjobrecommender.minisaas.repository.CustomerRepository;
import com.weatherjobrecommender.minisaas.repository.DebtRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
@Slf4j
@RequiredArgsConstructor
public class DebtService {

    private final DebtRepository debtRepository;
    private final CustomerRepository customerRepository;

    public ApiResponse create(DebtRequest request){
        log.info("Action.create.start for id {}",request.getId());

        if (request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("Amount must be positive");
        }

        var customer = customerRepository.findByFullNameAndPhone(request.getCustomerRequest().getFullName(),
                request.getCustomerRequest().getPhone())
                .orElseThrow(() -> new NotFoundException("Full Name or Phone Is Not Found"));


        var debtEntity = DebtMapper.INSTANCE.toEntity(request);


        debtEntity.setCustomerEntity(customer);

        debtEntity.setStatus(Status.OPEN);


        debtRepository.save(debtEntity);
        ApiResponse apiResponse = new ApiResponse(debtEntity);
        log.info("Action.create.end for id {}",request.getId());
        return apiResponse;
    }
    @Cacheable(value = "debts", key = "#id")
    public ApiResponse getById(Long id){
        log.info("Action.getById.start {}", id);
        var entity = debtRepository.findById(id)
                        .orElseThrow(() -> new NotFoundException("Id Not Found"));
        var response = DebtMapper.INSTANCE.toResponse(entity);
        ApiResponse apiResponse = new ApiResponse(response);
        log.info("Action.getById.end {}", id);
        return apiResponse;
    }

    public ApiResponse getAll(){
        log.info("Action.getAll.start");
        var response = debtRepository.findAll().stream()
                        .map(DebtMapper.INSTANCE::toResponse)
                                .toList();
        ApiResponse apiResponse = new ApiResponse(response);
        log.info("Action.getAll.end");
        return apiResponse;
    }

    public ApiResponse softDeleteById(Long id){
        log.info("Action.softDeleteById.start for id {}", id);
        var entity = debtRepository.findById(id)
                        .orElseThrow(() -> new NotFoundException("Id Not Found"));
        entity.setStatus(Status.CLOSE);
        debtRepository.save(entity);
        ApiResponse apiResponse = new ApiResponse("Ok");
        log.info("Action.softDeleteById.end for id {}", id);
        return apiResponse;
    }

    public ApiResponse hardDeleteById(Long id){
        log.info("Action.hardDeleteById.start for id {}", id);
        debtRepository.deleteById(id);
        ApiResponse apiResponse = new ApiResponse("Ok");
        log.info("Action.hardDeleteById.end for id {}", id);
        return apiResponse;
    }

    public ApiResponse getOverdueDebts(Long businessId){
        log.info("Action.getOverdueDebts.start for businessId {}", businessId);
        var overdueDebts = debtRepository.findOverdueDebts(LocalDate.now(), businessId);

        ApiResponse apiResponse = new ApiResponse(overdueDebts);
        log.info("Action.getOverdueDebts.end for businessId {}", businessId);
        return apiResponse;
    }

}
