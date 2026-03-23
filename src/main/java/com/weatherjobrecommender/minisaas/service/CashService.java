package com.weatherjobrecommender.minisaas.service;

import com.weatherjobrecommender.minisaas.model.exception.BusinessException;
import com.weatherjobrecommender.minisaas.model.response.ApiResponse;
import com.weatherjobrecommender.minisaas.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@Slf4j
@RequiredArgsConstructor
public class CashService {

    private final PaymentRepository paymentRepository;

    public ApiResponse todayCash(Long businessId){
        log.info("Action.todayCash.start for business id {}", businessId);
        var todayCash = paymentRepository.sumByDate(
                LocalDate.now().atStartOfDay(),
                LocalDate.now().atTime(23,59),
                businessId
        );

        ApiResponse apiResponse = new ApiResponse(todayCash);

        log.info("Action.todayCash.end for business id {}", businessId);
        return apiResponse;
    }

    public ApiResponse cashBetween(LocalDate from, LocalDate to, Long businessId){
        log.info("Action.cashBetween.start for businessId {}", businessId);
        if (from.isAfter(to)) {
            throw new BusinessException("Invalid date range");
        }

        var cash = paymentRepository.sumByDate(
                from.atStartOfDay(),
                to.atTime(23,59),
                businessId
        );

        ApiResponse apiResponse = new ApiResponse(cash);
        log.info("Action.cashBetween.end for businessId {}", businessId);
        return apiResponse;
    }

}
